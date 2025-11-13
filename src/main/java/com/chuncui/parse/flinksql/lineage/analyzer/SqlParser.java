package com.chuncui.parse.flinksql.lineage.analyzer;

import com.chuncui.parse.flinksql.lineage.model.LineageResult;
import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import com.chuncui.parse.flinksql.lineage.parser.SqlFlowLexer;
import com.chuncui.parse.flinksql.lineage.parser.SqlFlowParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.List;

public class SqlParser {
    private static class StrictErrorListener extends BaseErrorListener {
        private int errorCount = 0;

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                int line, int charPositionInLine, String msg, RecognitionException e) {
            errorCount++;
            System.err.println("语法错误: 行 " + line + ":" + charPositionInLine + " " + msg);
        }

        public boolean hasErrors() {
            return errorCount > 0;
        }
    }
    private final TableLineageManager globalLineageManager = new TableLineageManager();
    private final String defaultCatalog;
    private final String defaultDatabase;
    private final SchemaManager schemaManager;

    public SchemaManager getSchemaManager() {
        return schemaManager;
    }

    public SqlParser(String defaultCatalog, String defaultDatabase) {
        this.defaultCatalog = defaultCatalog;
        this.defaultDatabase = defaultDatabase;
        this.schemaManager = new SchemaManager(defaultCatalog, defaultDatabase);
    }
    public SqlParser() {
        // 提供默认值
        this("default_catalog", "default_database");
    }


    public void registerTableSchema(String tableName, List<TableLineage.ColumnInfo> columns) {
        // 可以在访问者创建后调用，或者通过其他机制传递

        schemaManager.registerTableSchema(tableName, columns);

    }

    public LineageResult parse(String sql) {
        try {
                        
            ANTLRInputStream input = new ANTLRInputStream(sql);
            SqlFlowLexer lexer = new SqlFlowLexer(input);

            StrictErrorListener errorListener = new StrictErrorListener();

            lexer.removeErrorListeners();
            lexer.addErrorListener(errorListener);

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            SqlFlowParser parser = new SqlFlowParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(errorListener);
            ParseTree tree = parser.program();
            if (errorListener.hasErrors()) {
                                return LineageResult.error("SQL syntax error");
            }
            
            // 创建访问者
            TableLineageVisitor visitor = new TableLineageVisitor(
                    sql, globalLineageManager, defaultCatalog, defaultDatabase,schemaManager);

                                                 // 需要添加这个方法

                        visitor.visit(tree);
            
            TableLineage lineage = visitor.getCurrentLineage();

            // 修改成功判断逻辑：只要解析树构建成功就认为是成功的
            // 即使没有提取到表血缘，查询语句本身也是有效的
            if (lineage != null) {
                List<TableLineage> lineages = new ArrayList<>();
                lineages.add(lineage);
                visitor.resetCurrentLineage();
                return LineageResult.success(lineages);
            } else {
                // 对于纯查询语句，可能没有表血缘，但解析本身是成功的
                                return LineageResult.success(new ArrayList<>());
            }

        } catch (Exception e) {
            System.err.println("解析异常: " + e.getMessage());
            e.printStackTrace();
            return LineageResult.error("Parse error: " + e.getMessage());
        }
    }

    public TableLineageManager getLineageManager() {
        return globalLineageManager;
    }

}