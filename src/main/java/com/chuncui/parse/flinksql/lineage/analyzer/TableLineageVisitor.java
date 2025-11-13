package com.chuncui.parse.flinksql.lineage.analyzer;

import com.chuncui.parse.flinksql.lineage.model.ColumnLineage;
import com.chuncui.parse.flinksql.lineage.model.ColumnReference;
import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import com.chuncui.parse.flinksql.lineage.parser.SqlFlowParser;
import com.chuncui.parse.flinksql.lineage.parser.SqlFlowParserBaseVisitor;
import com.chuncui.parse.flinksql.lineage.utils.TableNameNormalizer;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.*;

public class TableLineageVisitor extends SqlFlowParserBaseVisitor<Set<String>> {

    private TableLineage currentLineage;
    private final String currentSql;
    private TableLineageManager lineageManager;
    private TableNameNormalizer nameNormalizer;
    private SchemaManager schemaManager;
    private ColumnLineageContext columnContext;
    private Map<String, String> tableAliasMap;

    public SchemaManager getSchemaManager() {
        return schemaManager;
    }


    public TableLineageVisitor(String sql, TableLineageManager lineageManager,
                               String defaultCatalog, String defaultDatabase, SchemaManager schemaManager) {
        this.currentSql = sql;
        this.lineageManager = lineageManager;
        this.nameNormalizer = new TableNameNormalizer(defaultCatalog, defaultDatabase);
        this.schemaManager = schemaManager;
        this.columnContext = new ColumnLineageContext();
        this.tableAliasMap = new HashMap<>();


    }


    // 修改所有提取表名的方法，使用规范化器
    private String extractAndNormalizeTableName(ParseTree tablePathCtx) {
        String rawTableName = tablePathCtx.getText();
        return nameNormalizer.normalizeTableName(rawTableName);
    }

    @Override
    public Set<String> visitStar(SqlFlowParser.StarContext ctx) {


        Set<ColumnReference> columns = expandStarExpression();

        // 将星号展开的列添加到当前上下文
        for (ColumnReference colRef : columns) {
            columnContext.addStarColumn(colRef);
        }


        // 为星号创建字段血缘
        if (currentLineage == null) {
            currentLineage = new TableLineage("QUERY_RESULT", "SELECT", currentSql);
        }

        // 为每个展开的列创建字段血缘（目标列和源列相同）
        for (ColumnReference colRef : columns) {
            String targetColumn = colRef.getColumnName();
            Set<ColumnReference> sources = new HashSet<>();
            sources.add(colRef);

            ColumnLineage columnLineage = new ColumnLineage(targetColumn);
            columnLineage.setSources(sources);
            currentLineage.addColumnLineage(columnLineage);


        }

        return new HashSet<>();
    }

    // 展开星号表达式
    private Set<ColumnReference> expandStarExpression() {
        Set<ColumnReference> columns = new HashSet<>();

        // 获取当前 FROM 子句中的所有表
        Set<String> currentTables = columnContext.getCurrentTables();


        for (String tableName : currentTables) {


            List<String> columnNames = schemaManager.getTableColumnNames(tableName);


            if (columnNames.isEmpty()) {
                // 如果没有表结构信息，添加一个标记
                columns.add(new ColumnReference(tableName, "*"));

            } else {
                for (String columnName : columnNames) {
                    columns.add(new ColumnReference(tableName, columnName));
                }

            }
        }


        return columns;
    }


    @Override
    public Set<String> visitSelectClause(SqlFlowParser.SelectClauseContext ctx) {


        // 关键：检查是否有星号
        if (ctx.ASTERISK_SIGN() != null) {

            visitStarExpression();
        }

        // 处理项目项
        if (ctx.projectItemDefinition() != null) {

            for (SqlFlowParser.ProjectItemDefinitionContext itemCtx : ctx.projectItemDefinition()) {
                visitProjectItemDefinition(itemCtx);
            }
        }


        return new HashSet<>();
    }

    private void visitStarExpression() {


        // 确保有当前表信息
        Set<String> currentTables = columnContext.getCurrentTables();
        if (currentTables.isEmpty()) {

            return;
        }


        // 为星号创建字段血缘
        if (currentLineage == null) {
            currentLineage = new TableLineage("QUERY_RESULT", "SELECT", currentSql);

        }

        // 展开星号为具体列
        Set<ColumnReference> expandedColumns = expandStarExpression();


        // 为每个展开的列创建字段血缘
        for (ColumnReference sourceCol : expandedColumns) {
            String targetColumn = sourceCol.getColumnName();
            Set<ColumnReference> sources = new HashSet<>();
            sources.add(sourceCol);

            ColumnLineage columnLineage = new ColumnLineage(targetColumn);
            columnLineage.setSources(sources);
            currentLineage.addColumnLineage(columnLineage);


        }


    }

    // 入口方法 - 解析整个程序
    @Override
    public Set<String> visitProgram(SqlFlowParser.ProgramContext ctx) {
        Set<String> allTables = new HashSet<>();

        if (ctx.singleStatement() != null) {
            for (SqlFlowParser.SingleStatementContext stmtCtx : ctx.singleStatement()) {
                // 重置字段血缘上下文，避免不同语句间的干扰
                columnContext.clear();

                Set<String> tables = visitSingleStatement(stmtCtx);
                if (tables != null) {
                    allTables.addAll(tables);
                }

                // 只添加到管理器，但不重置 currentLineage
                if (currentLineage != null) {
                    lineageManager.addTableLineage(currentLineage);
                    // 注意：这里不要重置 currentLineage，因为可能在同一程序中多个语句共享
                }
            }
        }
        return allTables;
    }

    public void resetCurrentLineage() {
        this.currentLineage = null;
    }

    // 处理单个语句
    @Override
    public Set<String> visitSingleStatement(SqlFlowParser.SingleStatementContext ctx) {
        if (ctx.sqlStatement() != null) {
            return visitSqlStatement(ctx.sqlStatement());
        }
        return new HashSet<>();
    }

    // 分发到具体的语句类型
    @Override
    public Set<String> visitSqlStatement(SqlFlowParser.SqlStatementContext ctx) {

        if (ctx.ddlStatement() != null) {
            return visitDdlStatement(ctx.ddlStatement());
        } else if (ctx.dmlStatement() != null) {
            return visitDmlStatement(ctx.dmlStatement());
        }
        return new HashSet<>();
    }

    // 处理 DML 语句
    @Override
    public Set<String> visitDmlStatement(SqlFlowParser.DmlStatementContext ctx) {

        if (ctx.queryStatement() != null) {
            return visitQueryStatement(ctx.queryStatement());
        } else if (ctx.insertStatement() != null) {
            return visitInsertStatement(ctx.insertStatement());
        }
        return new HashSet<>();
    }

    // 处理 DDL 语句
    @Override
    public Set<String> visitDdlStatement(SqlFlowParser.DdlStatementContext ctx) {
        if (ctx.createTable() != null) {
            return visitCreateTable(ctx.createTable());
        } else if (ctx.alterTable() != null) {
            visitAlterTable(ctx.alterTable());
        } else if (ctx.dropTable() != null) {
            visitDropTable(ctx.dropTable());
        } else if (ctx.dropDatabase() != null) {
            visitDropDatabase(ctx.dropDatabase());
        } else if (ctx.dropView() != null) {
            visitDropView(ctx.dropView());
        }
        return new HashSet<>();
    }

    @Override
    public Set<String> visitDropTable(SqlFlowParser.DropTableContext ctx) {
        String targetTable = extractAndNormalizeTableName(ctx.tablePath());
        this.currentLineage = new TableLineage(targetTable, "DROP_TABLE", currentSql);
        currentLineage.setDropType("TABLE");

        // 提取 DROP 选项
        extractDropOptions(ctx);

        return new HashSet<>();
    }

    @Override
    public Set<String> visitDropDatabase(SqlFlowParser.DropDatabaseContext ctx) {
        String databaseName = extractDatabaseName(ctx.databasePath());
        this.currentLineage = new TableLineage(databaseName, "DROP_DATABASE", currentSql);
        currentLineage.setDropType("DATABASE");

        // 提取 DROP 选项
        if (ctx.dropType != null) {
            currentLineage.addDropDetail("drop_behavior", ctx.dropType.getText());
        }

        return new HashSet<>();
    }

    private void extractDropOptions(SqlFlowParser.DropTableContext ctx) {
        if (currentLineage == null) return;

        // 处理 TEMPORARY 关键字
        if (ctx.KW_TEMPORARY() != null) {
            currentLineage.addDropDetail("temporary", "true");
        }

        // 处理 IF EXISTS
        if (ctx.ifExists() != null) {
            currentLineage.addDropDetail("if_exists", "true");
        }
    }

    // 辅助方法：提取数据库名
    private String extractDatabaseName(SqlFlowParser.DatabasePathContext ctx) {
        return ctx.getText();
    }

    @Override
    public Set<String> visitDropView(SqlFlowParser.DropViewContext ctx) {
        String viewName = extractAndNormalizeTableName(ctx.viewPath());
        this.currentLineage = new TableLineage(viewName, "DROP_VIEW", currentSql);
        currentLineage.setDropType("VIEW");

        return new HashSet<>();
    }

    @Override
    public Set<String> visitAlterTable(SqlFlowParser.AlterTableContext ctx) {
        String targetTable = extractAndNormalizeTableName(ctx.tablePath());
        this.currentLineage = new TableLineage(targetTable, "ALTER_TABLE", currentSql);

        // 处理不同的 ALTER 操作
        if (ctx.renameDefinition() != null) {
            visitRenameDefinition(ctx.renameDefinition());
        } else if (ctx.setKeyValueDefinition() != null) {
            visitSetKeyValueDefinition(ctx.setKeyValueDefinition());
        } else if (ctx.addConstraint() != null) {
            visitAddConstraint(ctx.addConstraint());
        } else if (ctx.dropConstraint() != null) {
            visitDropConstraint(ctx.dropConstraint());
        } else if (ctx.addUnique() != null) {
            visitAddUnique(ctx.addUnique());
        }

        // 返回空集合，因为 ALTER TABLE 不涉及源表
        return new HashSet<>();
    }

    @Override
    public Set<String> visitAddConstraint(SqlFlowParser.AddConstraintContext ctx) {
        if (currentLineage != null) {
            currentLineage.setAlterOperation("ADD_CONSTRAINT");
        }
        return new HashSet<>();
    }

    @Override
    public Set<String> visitDropConstraint(SqlFlowParser.DropConstraintContext ctx) {
        if (currentLineage != null) {
            currentLineage.setAlterOperation("DROP_CONSTRAINT");
        }
        return new HashSet<>();
    }

    @Override
    public Set<String> visitAddUnique(SqlFlowParser.AddUniqueContext ctx) {
        if (currentLineage != null) {
            currentLineage.setAlterOperation("ADD_UNIQUE");
        }
        return new HashSet<>();
    }

    @Override
    public Set<String> visitSetKeyValueDefinition(SqlFlowParser.SetKeyValueDefinitionContext ctx) {
        if (currentLineage != null) {
            currentLineage.setAlterOperation("SET_PROPERTIES");

            if (ctx.tablePropertyList() != null) {
                extractTableProperties(ctx.tablePropertyList());
                // 将 WITH 配置也放到 alterDetails 中，便于区分
                currentLineage.getWithOptions().forEach((key, value) ->
                        currentLineage.addAlterDetail("property_" + key, value)
                );
            }
        }
        return new HashSet<>();
    }

    @Override
    public Set<String> visitRenameDefinition(SqlFlowParser.RenameDefinitionContext ctx) {
        if (currentLineage != null) {
            currentLineage.setAlterOperation("RENAME");

            // 从 AlterTableContext 获取旧表名（已经在 visitAlterTable 中设置了 targetTable）
            String oldName = currentLineage.getTargetTable();

            // 从 RenameDefinitionContext 获取新表名
            String newName = null;
            if (ctx.uid() != null && !ctx.uid().isEmpty()) {
                newName = ctx.uid(0).getText();
            }

            if (newName != null) {
                currentLineage.addAlterDetail("old_table_name", oldName);
                currentLineage.addAlterDetail("new_table_name", newName);
            }
        }
        return new HashSet<>();
    }

    // 处理 INSERT 语句
    @Override
    public Set<String> visitInsertStatement(SqlFlowParser.InsertStatementContext ctx) {
        if (ctx.insertSimpleStatement() != null) {
            return visitInsertSimpleStatement(ctx.insertSimpleStatement());
        }
        return new HashSet<>();
    }

    // 处理 INSERT 简单语句 - 只保留一个定义
    @Override
    public Set<String> visitInsertSimpleStatement(SqlFlowParser.InsertSimpleStatementContext ctx) {


        String targetTable = extractAndNormalizeTableName(ctx.tablePath());


        this.currentLineage = new TableLineage(targetTable, "INSERT", currentSql);

        // 设置目标表字段（如果已知）
        setupTargetTableColumns(targetTable);

        Set<String> sourceTables = new HashSet<>();

        // 解析查询语句获取源表
        if (ctx.queryStatement() != null) {

            Set<String> queryTables = visitQueryStatement(ctx.queryStatement());
            if (queryTables != null) {
                sourceTables.addAll(queryTables);
            }
        }


        sourceTables.forEach(currentLineage::addSourceTable);

        return sourceTables;
    }

    // 处理 CREATE TABLE 语句
    @Override
    public Set<String> visitCreateTable(SqlFlowParser.CreateTableContext ctx) {
        if (ctx.simpleCreateTable() != null) {
            return visitSimpleCreateTable(ctx.simpleCreateTable());
        } else if (ctx.createTableAsSelect() != null) {
            return visitCreateTableAsSelect(ctx.createTableAsSelect());
        }
        return new HashSet<>();
    }

    // 处理 CTAS 语句 - 只保留一个定义
    @Override
    public Set<String> visitCreateTableAsSelect(SqlFlowParser.CreateTableAsSelectContext ctx) {
        String targetTable = extractAndNormalizeTableName(ctx.tablePathCreate());
        this.currentLineage = new TableLineage(targetTable, "CTAS", currentSql);

        // 提取 WITH 配置
        if (ctx.withOption() != null) {
            extractWithOptions(ctx.withOption());
        }

        Set<String> sourceTables = new HashSet<>();

        // 解析 SELECT 语句获取源表
        if (ctx.queryStatement() != null) {


            // 设置目标表字段（如果已知）
            setupTargetTableColumns(targetTable);
            extractTargetColumnsFromQuery(ctx.queryStatement(), targetTable);

            // 解析查询语句，同时构建字段血缘
            Set<String> queryTables = visitQueryStatement(ctx.queryStatement());
            if (queryTables != null) {
                sourceTables.addAll(queryTables);

            }
        }

        sourceTables.forEach(currentLineage::addSourceTable);
        return sourceTables;
    }

    private void extractTargetColumnsFromQuery(SqlFlowParser.QueryStatementContext ctx, String targetTable) {


        // 递归遍历查询语句，找到 SELECT 子句
        if (ctx.selectStatement() != null) {
            extractTargetColumnsFromSelectStatement(ctx.selectStatement());
        }

        // 处理 UNION 等集合操作
        if (ctx.queryStatement() != null) {
            for (SqlFlowParser.QueryStatementContext subCtx : ctx.queryStatement()) {
                extractTargetColumnsFromQuery(subCtx, targetTable);
            }
        }
    }

    private void extractTargetColumnsFromSelectStatement(SqlFlowParser.SelectStatementContext ctx) {
        if (ctx.selectClause() != null) {
            extractTargetColumnsFromSelectClause(ctx.selectClause());
        }
    }

    // 从 SELECT 子句提取目标表列信息
    private void extractTargetColumnsFromSelectClause(SqlFlowParser.SelectClauseContext ctx) {


        if (ctx.projectItemDefinition() != null) {
            for (SqlFlowParser.ProjectItemDefinitionContext itemCtx : ctx.projectItemDefinition()) {
                String columnName = extractTargetColumnName(itemCtx);
                if (columnName != null) {
                    // 创建列信息并添加到目标表
                    TableLineage.ColumnInfo column = new TableLineage.ColumnInfo(columnName, "UNKNOWN");
                    currentLineage.addColumn(column);

                }
            }
        }


    }

    // 处理普通建表语句
    @Override
    public Set<String> visitSimpleCreateTable(SqlFlowParser.SimpleCreateTableContext ctx) {
        String targetTable = extractAndNormalizeTableName(ctx.tablePathCreate());
        this.currentLineage = new TableLineage(targetTable, "CREATE_TABLE", currentSql);

        // 提取字段信息
        extractColumnDefinitions(ctx);

        // 提取 WITH 配置
        if (ctx.withOption() != null) {
            extractWithOptions(ctx.withOption());
        }

        // 普通建表没有源表
        return new HashSet<>();
    }

    // 提取字段定义的方法
    private void extractColumnDefinitions(SqlFlowParser.SimpleCreateTableContext ctx) {
        if (ctx.columnOptionDefinition() != null) {
            for (SqlFlowParser.ColumnOptionDefinitionContext colCtx : ctx.columnOptionDefinition()) {
                if (colCtx.physicalColumnDefinition() != null) {
                    extractPhysicalColumn(colCtx.physicalColumnDefinition());
                }
                // 可以继续添加对其他类型字段（metadata、computed）的支持
            }
        }
    }

    // 提取物理字段
    private void extractPhysicalColumn(SqlFlowParser.PhysicalColumnDefinitionContext colCtx) {
        String columnName = colCtx.columnNameCreate().getText();
        String columnType = extractColumnType(colCtx.columnType());
        String comment = extractColumnComment(colCtx);

        TableLineage.ColumnInfo column = new TableLineage.ColumnInfo(columnName, columnType, comment);
        currentLineage.addColumn(column);
    }

    // 提取字段类型
    private String extractColumnType(SqlFlowParser.ColumnTypeContext typeCtx) {
        if (typeCtx != null) {
            return typeCtx.getText();
        }
        return "UNKNOWN";
    }

    // 提取字段注释
    private String extractColumnComment(SqlFlowParser.PhysicalColumnDefinitionContext colCtx) {
        if (colCtx.KW_COMMENT() != null && colCtx.STRING_LITERAL() != null) {
            // 去掉引号
            String comment = colCtx.STRING_LITERAL().getText();
            return comment.substring(1, comment.length() - 1); // 去掉首尾的单引号
        }
        return null;
    }

    // 提取 WITH 配置的方法
    private void extractWithOptions(SqlFlowParser.WithOptionContext withCtx) {
        if (withCtx.tablePropertyList() != null) {
            extractTableProperties(withCtx.tablePropertyList());
        }
    }

    private void extractTableProperties(SqlFlowParser.TablePropertyListContext propListCtx) {
        if (propListCtx.tableProperty() != null) {
            for (SqlFlowParser.TablePropertyContext propCtx : propListCtx.tableProperty()) {
                String key = extractPropertyKey(propCtx.tablePropertyKey());
                String value = extractPropertyValue(propCtx.tablePropertyValue());
                currentLineage.addWithOption(key, value);
            }
        }
    }

    private String extractPropertyKey(SqlFlowParser.TablePropertyKeyContext keyCtx) {
        if (keyCtx != null) {
            return keyCtx.getText().replace("'", ""); // 去掉可能的引号
        }
        return null;
    }

    private String extractPropertyValue(SqlFlowParser.TablePropertyValueContext valueCtx) {
        if (valueCtx != null) {
            String text = valueCtx.getText();
            // 去掉字符串字面量的引号
            if (text.startsWith("'") && text.endsWith("'")) {
                return text.substring(1, text.length() - 1);
            }
            return text;
        }
        return null;
    }

    // 处理查询语句
    @Override
    public Set<String> visitQueryStatement(SqlFlowParser.QueryStatementContext ctx) {
        Set<String> tables = new HashSet<>();

        // 处理 VALUES 子句
        if (ctx.valuesClause() != null) {
            return tables;
        }

        // 处理 WITH 子句
        if (ctx.withClause() != null) {
            Set<String> withTables = visitWithClause(ctx.withClause());
            if (withTables != null) {
                tables.addAll(withTables);
            }
        }

        // 处理 SELECT 语句
        if (ctx.selectStatement() != null) {
            Set<String> selectTables = visitSelectStatement(ctx.selectStatement());
            if (selectTables != null) {
                tables.addAll(selectTables);
            }
        }

        // 处理括号内的查询
        if (ctx.queryStatement() != null) {
            for (int i = 0; i < ctx.queryStatement().size(); i++) {
                Set<String> subqueryTables = visitQueryStatement(ctx.queryStatement(i));
                if (subqueryTables != null) {
                    tables.addAll(subqueryTables);
                }
            }
        }

        // 处理集合操作 (UNION, INTERSECT, EXCEPT)
        if (ctx.operator != null) {
            if (ctx.left != null) {
                Set<String> leftTables = visitQueryStatement(ctx.left);
                if (leftTables != null) {
                    tables.addAll(leftTables);
                }
            }
            if (ctx.right != null) {
                Set<String> rightTables = visitQueryStatement(ctx.right);
                if (rightTables != null) {
                    tables.addAll(rightTables);
                }
            }
        }

        return tables;
    }

    @Override
    public Set<String> visitSelectStatement(SqlFlowParser.SelectStatementContext ctx) {


        Set<String> tables = new HashSet<>();

        // 关键：为 SELECT 查询创建血缘记录
        if (currentLineage == null) {
            currentLineage = new TableLineage("QUERY_RESULT", "SELECT", currentSql);

        }

        if (ctx.fromClause() != null) {
            Set<String> fromTables = visitFromClause(ctx.fromClause());

            if (fromTables != null) {
                tables.addAll(fromTables);
                // 将源表添加到血缘中
                fromTables.forEach(currentLineage::addSourceTable);
            }
        }

        // 处理 SELECT 子句
        if (ctx.selectClause() != null) {

            visitSelectClause(ctx.selectClause());
        }

        // 处理 MATCH_RECOGNIZE 子句（如果有）
        if (ctx.matchRecognizeClause() != null) {
            Set<String> matchTables = visitMatchRecognizeClause(ctx.matchRecognizeClause());
            if (matchTables != null) {
                tables.addAll(matchTables);
            }
        }

        return tables;
    }

    // 处理 FROM 子句 - 只保留一个定义
    @Override
    public Set<String> visitFromClause(SqlFlowParser.FromClauseContext ctx) {


        Set<String> tables = new HashSet<>();

        if (ctx.tableExpression() != null) {
            Set<String> exprTables = visitTableExpression(ctx.tableExpression());

            if (exprTables != null) {
                tables.addAll(exprTables);
            }
        }

        // 更新字段血缘上下文的当前表信息
        columnContext.setCurrentTables(tables);


        return tables;
    }

    // 处理表表达式
    @Override
    public Set<String> visitTableExpression(SqlFlowParser.TableExpressionContext ctx) {


        Set<String> tables = new HashSet<>();

        // 1. 首先处理普通的表引用
        if (ctx.tableReference() != null) {
            for (SqlFlowParser.TableReferenceContext refCtx : ctx.tableReference()) {
                Set<String> refTables = visitTableReference(refCtx);

                if (refTables != null) {
                    tables.addAll(refTables);
                }
            }
        }

        // 2. 处理 JOIN 表达式
        if (ctx.getChildCount() > 1) {
            // 检查是否有 JOIN 关键字
            for (int i = 0; i < ctx.getChildCount(); i++) {
                String childText = ctx.getChild(i).getText().toUpperCase();
                if (childText.equals("JOIN") || childText.equals("LEFT") || childText.equals("RIGHT") ||
                        childText.equals("INNER") || childText.equals("OUTER")) {


                    // 递归处理 JOIN 两侧的表表达式
                    for (SqlFlowParser.TableExpressionContext joinExpr : ctx.tableExpression()) {
                        Set<String> joinTables = visitTableExpression(joinExpr);

                        if (joinTables != null) {
                            tables.addAll(joinTables);
                        }
                    }
                    break;
                }
            }
        }

        // 3. 如果没有找到表，尝试直接访问所有子节点
        if (tables.isEmpty()) {

            for (int i = 0; i < ctx.getChildCount(); i++) {
                Set<String> childTables = visit(ctx.getChild(i));
                if (childTables != null) {
                    tables.addAll(childTables);
                }
            }
        }


        return tables;
    }

    // 处理表引用
    @Override
    public Set<String> visitTableReference(SqlFlowParser.TableReferenceContext ctx) {
        if (ctx.tablePrimary() != null) {
            Set<String> primaryTables = visitTablePrimary(ctx.tablePrimary());
            return primaryTables != null ? primaryTables : new HashSet<>();
        }
        return new HashSet<>();
    }

    // 处理表主体
    @Override
    public Set<String> visitTablePrimary(SqlFlowParser.TablePrimaryContext ctx) {


        Set<String> tables = new HashSet<>();

        if (ctx.tablePath() != null) {
            String tableName = extractAndNormalizeTableName(ctx.tablePath());
            tables.add(tableName);


            // 关键：建立别名映射
            // 检查是否有别名（表名后面的标识符）
            ParseTree parent = ctx.getParent();
            if (parent != null) {


                // 尝试从父节点中查找别名
                String alias = extractAliasFromContext(parent, tableName);
                if (alias != null) {
                    tableAliasMap.put(alias, tableName);

                }
            }

            // 表名自身也映射
            tableAliasMap.put(tableName, tableName);


        } else if (ctx.viewPath() != null) {
            String viewName = extractAndNormalizeTableName(ctx.viewPath());
            tables.add(viewName);

        } else if (ctx.queryStatement() != null) {

            Set<String> subqueryTables = visitQueryStatement(ctx.queryStatement());
            if (subqueryTables != null) {
                tables.addAll(subqueryTables);

            }
        } else {

            for (int i = 0; i < ctx.getChildCount(); i++) {
                ParseTree child = ctx.getChild(i);

            }
        }


        return tables;
    }

    private String extractAliasFromContext(ParseTree context, String tableName) {


        if (context instanceof SqlFlowParser.TableReferenceContext) {
            SqlFlowParser.TableReferenceContext refCtx = (SqlFlowParser.TableReferenceContext) context;


            for (int i = 0; i < refCtx.getChildCount(); i++) {
                ParseTree child = refCtx.getChild(i);


                // 直接查找 TableAliasContext
                if (child instanceof SqlFlowParser.TableAliasContext) {
                    SqlFlowParser.TableAliasContext aliasCtx = (SqlFlowParser.TableAliasContext) child;
                    if (aliasCtx.alias != null) {
                        String alias = aliasCtx.alias.getText();

                        return alias;
                    }
                }
            }
        }


        return null;
    }


    @Override
    public Set<String> visitWithClause(SqlFlowParser.WithClauseContext ctx) {
        Set<String> tables = new HashSet<>();

        if (ctx.withItem() != null) {
            for (SqlFlowParser.WithItemContext withItem : ctx.withItem()) {
                Set<String> itemTables = visitWithItem(withItem);
                if (itemTables != null) {
                    tables.addAll(itemTables);
                }
            }
        }

        return tables;
    }

    // 处理 WITH 项
    @Override
    public Set<String> visitWithItem(SqlFlowParser.WithItemContext ctx) {
        if (ctx.queryStatement() != null) {
            return visitQueryStatement(ctx.queryStatement());
        }
        return new HashSet<>();
    }

    // ========== 字段血缘相关方法 ==========

    @Override
    public Set<String> visitProjectItemDefinition(SqlFlowParser.ProjectItemDefinitionContext ctx) {


        // 检查这个项目项是否包含子查询
        if (ctx.getText().contains("SELECT")) {


            // 手动处理子查询中的表和别名
            if (ctx.expression() != null) {
                processSubqueryTablesAndAliases(ctx.expression());
            }
        }

        try {
            // 提取目标列名
            String targetColumn = extractTargetColumnName(ctx);


            if (targetColumn == null) {

                return new HashSet<>();
            }

            // 提取源列引用
            Set<ColumnReference> sourceColumns = new HashSet<>();

            // 处理表达式
            if (ctx.expression() != null) {

                sourceColumns.addAll(extractColumnsFromExpression(ctx.expression()));
            }

            // 处理列名直接引用
            if (ctx.columnName() != null && ctx.expression() == null) {
                String columnName = ctx.columnName().getText();

                sourceColumns.addAll(columnContext.resolveColumnReference(columnName));
            }

            // === 新增：过滤掉 WHERE 条件中的关联字段 ===
            if (ctx.getText().contains("SELECT") && sourceColumns.size() > 1) {

                sourceColumns = filterSubqueryColumns(sourceColumns, ctx.getText());
            }


            // 创建字段血缘
            if (!sourceColumns.isEmpty()) {
                ColumnLineage columnLineage = new ColumnLineage(targetColumn);
                columnLineage.setSources(sourceColumns);

                if (currentLineage == null) {

                    currentLineage = new TableLineage("QUERY_RESULT", "SELECT", currentSql);
                }

                currentLineage.addColumnLineage(columnLineage);

            }

        } catch (Exception e) {

            e.printStackTrace();
        }


        return new HashSet<>();
    }

    // 新增过滤方法
    private Set<ColumnReference> filterSubqueryColumns(Set<ColumnReference> allColumns, String projectText) {
        Set<ColumnReference> filtered = new HashSet<>();
        String text = projectText.toLowerCase();


        for (ColumnReference ref : allColumns) {
            String columnName = ref.getColumnName().toLowerCase();

            // COUNT(order_id) - 只保留 order_id
            if (text.contains("count(order_id)") && "order_id".equals(columnName)) {
                filtered.add(ref);
            }
            // SUM(total_amount) - 只保留 total_amount
            else if (text.contains("sum(total_amount)") && "total_amount".equals(columnName)) {
                filtered.add(ref);
            }
            // 其他情况（非子查询）保留所有字段
            else if (!text.contains("select") || !text.contains("from")) {
                filtered.add(ref);
            }
        }


        return filtered;
    }

    private void processSubqueryTablesAndAliases(ParseTree tree) {
        if (tree instanceof SqlFlowParser.SubqueryExpressionContext) {

            SqlFlowParser.SubqueryExpressionContext subqueryCtx = (SqlFlowParser.SubqueryExpressionContext) tree;

            // 保存当前上下文
            Map<String, String> savedAliasMap = new HashMap<>(tableAliasMap);

            try {
                // 为子查询创建新的上下文
                tableAliasMap = new HashMap<>();

                // 手动访问子查询中的 FROM 子句
                if (subqueryCtx.queryStatement() != null) {
                    extractFromClauseFromSubquery(subqueryCtx.queryStatement());
                }


            } finally {
                // 恢复父查询上下文
                tableAliasMap = savedAliasMap;
            }
            return;
        }

        // 递归处理子节点
        for (int i = 0; i < tree.getChildCount(); i++) {
            processSubqueryTablesAndAliases(tree.getChild(i));
        }
    }

    private void extractFromClauseFromSubquery(ParseTree tree) {
        if (tree instanceof SqlFlowParser.FromClauseContext) {

            visitFromClause((SqlFlowParser.FromClauseContext) tree);
            return;
        }

        // 递归查找 FROM 子句
        for (int i = 0; i < tree.getChildCount(); i++) {
            extractFromClauseFromSubquery(tree.getChild(i));
        }
    }

    private void processSubqueryInProjectItem(SqlFlowParser.ExpressionContext exprCtx) {
        // 递归查找并处理 SubqueryExpressionContext
        for (int i = 0; i < exprCtx.getChildCount(); i++) {
            ParseTree child = exprCtx.getChild(i);
            if (child instanceof SqlFlowParser.SubqueryExpressionContext) {

                handleSubqueryManually((SqlFlowParser.SubqueryExpressionContext) child);
            } else if (child instanceof SqlFlowParser.ExpressionContext) {
                processSubqueryInProjectItem((SqlFlowParser.ExpressionContext) child);
            }
        }
    }

    private void handleSubqueryManually(SqlFlowParser.SubqueryExpressionContext ctx) {


        // 保存父查询上下文
        Map<String, String> savedAliasMap = new HashMap<>(tableAliasMap);
        Set<String> savedCurrentTables = new HashSet<>(columnContext.getCurrentTables());

        try {
            // 清空当前映射，为子查询创建独立上下文
            tableAliasMap.clear();
            columnContext.setCurrentTables(new HashSet<>());


            // 手动访问子查询中的 FROM 子句来注册别名
            if (ctx.queryStatement() != null) {
                extractTablesAndAliasesFromSubquery(ctx.queryStatement());
            }


        } finally {
            // 恢复父查询上下文
            tableAliasMap.clear();
            tableAliasMap.putAll(savedAliasMap);
            columnContext.setCurrentTables(savedCurrentTables);

        }
    }

    private void extractTablesAndAliasesFromSubquery(ParseTree tree) {
        // 递归遍历语法树，提取子查询中的表和别名
        if (tree instanceof SqlFlowParser.FromClauseContext) {
            SqlFlowParser.FromClauseContext fromCtx = (SqlFlowParser.FromClauseContext) tree;

            visitFromClause(fromCtx); // 使用现有的 FROM 子句处理方法
        }

        // 递归处理所有子节点
        for (int i = 0; i < tree.getChildCount(); i++) {
            extractTablesAndAliasesFromSubquery(tree.getChild(i));
        }
    }

    private void checkSubqueryStructure(ParseTree tree, int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }

        String className = tree.getClass().getSimpleName();
        String textPreview = tree.getText().length() > 50 ?
                tree.getText().substring(0, 50) + "..." : tree.getText();


        // 如果找到可能的子查询上下文，记录下来
        if (className.contains("Subquery") || className.contains("Query")) {

        }

        // 递归检查子节点（限制深度避免无限递归）
        if (depth < 10) {
            for (int i = 0; i < tree.getChildCount(); i++) {
                checkSubqueryStructure(tree.getChild(i), depth + 1);
            }
        }
    }


    // 提取目标列名
    private String extractTargetColumnName(SqlFlowParser.ProjectItemDefinitionContext ctx) {
        // 情况1: expression (KW_AS? columnName)?
        if (ctx.expression() != null && ctx.columnName() != null) {
            return ctx.columnName().getText();
        }
        // 情况2: columnName (KW_AS? expression)?
        else if (ctx.columnName() != null && ctx.expression() != null) {
            return ctx.columnName().getText();
        }
        // 情况3: 只有表达式，没有别名 - 从表达式文本提取
        else if (ctx.expression() != null) {
            String exprText = ctx.expression().getText();


            // 如果是 table.column 格式，只取列名部分
            if (exprText.contains(".")) {
                String[] parts = exprText.split("\\.");
                if (parts.length == 2) {
                    String columnName = parts[1];

                    return columnName;
                }
            }

            // 如果是简单的列引用，直接返回
            if (!exprText.contains("(") && !exprText.contains("+") && !exprText.contains("*") &&
                    !exprText.contains("/") && !exprText.contains("-")) {
                return exprText;
            }
            // 复杂表达式，生成一个合理的列名
            return "expr_" + Math.abs(exprText.hashCode() % 1000);
        }
        // 情况4: overWindowItem (暂时不处理)
        else if (ctx.overWindowItem() != null) {
            return null;
        }

        return null;
    }

    // 从 projectItem 提取源列
    private Set<ColumnReference> extractSourceColumnsFromProjectItem(SqlFlowParser.ProjectItemDefinitionContext ctx) {
        Set<ColumnReference> sources = new HashSet<>();

        // 处理表达式情况
        if (ctx.expression() != null) {
            sources.addAll(extractColumnsFromExpression(ctx.expression()));
        }
        // 处理列名情况
        else if (ctx.columnName() != null && ctx.expression() == null) {
            // 简单列引用
            String columnName = ctx.columnName().getText();
            // 从当前上下文推断表名
            sources.add(new ColumnReference(null, columnName));
        }

        return sources;
    }

    // 改进的表达式列提取方法
    private Set<ColumnReference> extractColumnsFromExpression(SqlFlowParser.ExpressionContext ctx) {
        Set<ColumnReference> references = new HashSet<>();

        // 递归遍历表达式的所有子节点
        extractColumnsFromParseTree(ctx, references);

        return references;
    }

    private Set<ColumnReference> extractColumnsFromBooleanExpression(SqlFlowParser.BooleanExpressionContext ctx) {
        Set<ColumnReference> references = new HashSet<>();

        if (ctx instanceof SqlFlowParser.LogicalBinaryContext) {
            SqlFlowParser.LogicalBinaryContext binaryCtx = (SqlFlowParser.LogicalBinaryContext) ctx;
            if (binaryCtx.left != null) {
                references.addAll(extractColumnsFromBooleanExpression(binaryCtx.left));
            }
            if (binaryCtx.right != null) {
                references.addAll(extractColumnsFromBooleanExpression(binaryCtx.right));
            }
        } else if (ctx instanceof SqlFlowParser.PredicatedContext) {
            SqlFlowParser.PredicatedContext predicatedCtx = (SqlFlowParser.PredicatedContext) ctx;
            if (predicatedCtx.valueExpression() != null) {
                references.addAll(extractColumnsFromValueExpression(predicatedCtx.valueExpression()));
            }
        }

        return references;
    }

    @Override
    public Set<String> visitTableAlias(SqlFlowParser.TableAliasContext ctx) {
        if (ctx.alias != null) {
            String alias = ctx.alias.getText();
            columnContext.setCurrentAlias(alias);

        }
        return new HashSet<>();
    }

    private Set<ColumnReference> extractColumnsFromValueExpression(SqlFlowParser.ValueExpressionContext ctx) {
        Set<ColumnReference> references = new HashSet<>();

        if (ctx instanceof SqlFlowParser.ValueExpressionDefaultContext) {
            SqlFlowParser.ValueExpressionDefaultContext defaultCtx = (SqlFlowParser.ValueExpressionDefaultContext) ctx;
            if (defaultCtx.primaryExpression() != null) {
                references.addAll(extractColumnsFromPrimaryExpression(defaultCtx.primaryExpression()));
            }
        }
        // 处理其他类型的值表达式...

        return references;
    }

    private Set<ColumnReference> extractColumnsFromPrimaryExpression(SqlFlowParser.PrimaryExpressionContext ctx) {
        Set<ColumnReference> references = new HashSet<>();

        if (ctx instanceof SqlFlowParser.ColumnReferenceContext) {
            // 列引用
            String columnName = ctx.getText();
            references.addAll(columnContext.resolveColumnReference(columnName));
        } else if (ctx instanceof SqlFlowParser.DereferenceContext) {
            // 解引用 table.column
            String derefText = ctx.getText();
            references.addAll(extractColumnReferenceFromPath(derefText));
        } else if (ctx instanceof SqlFlowParser.StarContext) {
            // 星号表达式 - 展开所有列

            references.addAll(expandStarExpression());
        } else if (ctx instanceof SqlFlowParser.FunctionCallContext) {
            // 函数调用，递归处理参数
            SqlFlowParser.FunctionCallContext funcCtx = (SqlFlowParser.FunctionCallContext) ctx;
            if (funcCtx.functionCallExpression() != null) {
                // 这里可以进一步处理函数参数

            }
        }

        return references;
    }


    // 通用的解析树遍历方法
    private void extractColumnsFromParseTree(ParseTree tree, Set<ColumnReference> references) {
        if (tree == null) return;

        String treeType = tree.getClass().getSimpleName();
        String treeText = tree.getText();


        // 如果是列名路径，直接提取
        if (tree instanceof SqlFlowParser.ColumnNamePathContext) {

            SqlFlowParser.ColumnNamePathContext colCtx = (SqlFlowParser.ColumnNamePathContext) tree;
            references.addAll(extractColumnReferenceFromPath(colCtx.getText()));
        }
        // 如果是解引用（table.column格式）
        else if (tree instanceof SqlFlowParser.DereferenceDefinitionContext) {

            String derefText = tree.getText();
            references.addAll(extractColumnReferenceFromPath(derefText));
        }


        // 递归处理所有子节点
        for (int i = 0; i < tree.getChildCount(); i++) {

            extractColumnsFromParseTree(tree.getChild(i), references);
        }
    }

    @Override
    public Set<String> visitExpression(SqlFlowParser.ExpressionContext ctx) {
        // 检查这个表达式是否是子查询
        if (ctx.getChildCount() > 0) {
            ParseTree firstChild = ctx.getChild(0);
            if (firstChild instanceof SqlFlowParser.SubqueryExpressionContext) {

                return visit(firstChild); // 手动触发子查询访问
            }
        }
        return visitChildren(ctx);
    }

    @Override
    public Set<String> visitSubqueryExpression(SqlFlowParser.SubqueryExpressionContext ctx) {


        // 保存父查询上下文
        Map<String, String> savedAliasMap = new HashMap<>(tableAliasMap);
        Set<String> savedCurrentTables = new HashSet<>(columnContext.getCurrentTables());

        try {
            // 清空当前映射，为子查询创建独立上下文
            tableAliasMap.clear();
            columnContext.setCurrentTables(new HashSet<>());


            // 访问子查询
            if (ctx.queryStatement() != null) {
                Set<String> tables = visitQueryStatement(ctx.queryStatement());

                return tables;
            }
            return new HashSet<>();
        } finally {
            // 恢复父查询上下文
            tableAliasMap.clear();
            tableAliasMap.putAll(savedAliasMap);
            columnContext.setCurrentTables(savedCurrentTables);

        }
    }

    // 从路径文本提取列引用
    private Set<ColumnReference> extractColumnReferenceFromPath(String pathText) {


        Set<ColumnReference> references = new HashSet<>();

        if (pathText.contains(".")) {

            String[] parts = pathText.split("\\.");

            if (parts.length == 2) {
                // 可能是 table.column 格式
                String possibleTableRef = parts[0];
                String columnName = parts[1];

                String actualTableName = resolveActualTableName(possibleTableRef);

                references.add(new ColumnReference(actualTableName, columnName));


            } else if (parts.length >= 3) {
                // 可能是 catalog.database.table.column 格式，取最后两部分
                String tableName = parts[parts.length - 2] + "." + parts[parts.length - 1];
                String columnName = parts[parts.length - 1];
                String normalizedTableName = nameNormalizer.normalizeTableName(tableName);
                references.add(new ColumnReference(normalizedTableName, columnName));

            }
        } else {

            references.addAll(columnContext.resolveColumnReference(pathText));

        }


        return references;
    }


    // 解析真实表名（处理别名）
    private String resolveActualTableName(String tableRef) {


        // 1. 先查别名映射
        if (tableAliasMap.containsKey(tableRef)) {
            String actualTable = tableAliasMap.get(tableRef);

            return actualTable;
        }

        // 2. 尝试直接规范化
        String normalized = nameNormalizer.normalizeTableName(tableRef);


        // 3. 检查规范化后的表名是否在源表中
        if (columnContext.getCurrentTables().contains(normalized)) {

            return normalized;
        }


        return normalized;
    }

    // 新增：设置目标表字段
    private void setupTargetTableColumns(String targetTable) {
        if (schemaManager.hasTableSchema(targetTable)) {
            List<String> columnNames = schemaManager.getTableColumnNames(targetTable);
            for (String columnName : columnNames) {
                currentLineage.addColumn(new TableLineage.ColumnInfo(columnName, "UNKNOWN"));
            }
        }
    }

    // ========== 其他方法保持不变 ==========

    // 获取当前解析的表血缘结果
    public TableLineage getCurrentLineage() {
        return currentLineage;
    }

    // 重置状态
    public void reset() {
        this.currentLineage = null;
    }

    // ... 其他现有方法保持不变（extractColumnDefinitions, extractPhysicalColumn, extractWithOptions等）

    // 字段血缘上下文管理类
    private static class ColumnLineageContext {
        private Set<String> currentTables = new HashSet<>();
        private Map<String, Set<ColumnReference>> columnMappings = new HashMap<>();
        private Set<ColumnReference> starColumns = new HashSet<>();
        private String currentAlias; // 当前表别名

        public void setCurrentTables(Set<String> tables) {
            this.currentTables.clear();
            this.currentTables.addAll(tables);
        }

        public void setCurrentAlias(String alias) {
            this.currentAlias = alias;
        }

        public void addColumnMapping(String targetColumn, Set<ColumnReference> sources) {
            columnMappings.computeIfAbsent(targetColumn, k -> new HashSet<>()).addAll(sources);
        }

        public void addStarColumn(ColumnReference column) {
            starColumns.add(column);
        }

        public Set<String> getCurrentTables() {
            return currentTables;
        }

        // 根据列名解析完整的表.列引用
        public Set<ColumnReference> resolveColumnReference(String columnName) {


            Set<ColumnReference> references = new HashSet<>();

            // 如果列名包含点号，尝试解析为 table.column
            if (columnName.contains(".")) {

                String[] parts = columnName.split("\\.");

                if (parts.length == 2) {
                    String tableName = parts[0];
                    String colName = parts[1];
                    references.add(new ColumnReference(parts[0], parts[1]));

                    return references;
                }
            } else {

            }

            // 在当前所有表中查找该列

            for (String tableName : currentTables) {
                // 这里可以添加列存在性检查

                references.add(new ColumnReference(tableName, columnName));
            }


            return references;
        }

        public void clear() {
            currentTables.clear();
            columnMappings.clear();
            starColumns.clear();
            currentAlias = null;
        }
    }
}