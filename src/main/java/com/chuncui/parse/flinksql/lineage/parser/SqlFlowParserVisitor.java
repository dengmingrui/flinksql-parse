package com.chuncui.parse.flinksql.lineage.parser;// Generated from SqlFlowParser.g4 by ANTLR 4.10.1



import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link SqlFlowParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface SqlFlowParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(SqlFlowParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#singleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingleStatement(SqlFlowParser.SingleStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#sqlStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSqlStatement(SqlFlowParser.SqlStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#emptyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatement(SqlFlowParser.EmptyStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#ddlStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDdlStatement(SqlFlowParser.DdlStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dmlStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDmlStatement(SqlFlowParser.DmlStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#describeStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescribeStatement(SqlFlowParser.DescribeStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#explainStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplainStatement(SqlFlowParser.ExplainStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#explainDetails}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplainDetails(SqlFlowParser.ExplainDetailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#explainDetail}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplainDetail(SqlFlowParser.ExplainDetailContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#useStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseStatement(SqlFlowParser.UseStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#useModuleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseModuleStatement(SqlFlowParser.UseModuleStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#showStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShowStatement(SqlFlowParser.ShowStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#loadStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoadStatement(SqlFlowParser.LoadStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#unloadStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnloadStatement(SqlFlowParser.UnloadStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#setStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetStatement(SqlFlowParser.SetStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#resetStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResetStatement(SqlFlowParser.ResetStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#jarStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJarStatement(SqlFlowParser.JarStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dtAddStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDtAddStatement(SqlFlowParser.DtAddStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dtFilePath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDtFilePath(SqlFlowParser.DtFilePathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createTable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateTable(SqlFlowParser.CreateTableContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#simpleCreateTable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleCreateTable(SqlFlowParser.SimpleCreateTableContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createTableAsSelect}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateTableAsSelect(SqlFlowParser.CreateTableAsSelectContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnOptionDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnOptionDefinition(SqlFlowParser.ColumnOptionDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#physicalColumnDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPhysicalColumnDefinition(SqlFlowParser.PhysicalColumnDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnNameCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnNameCreate(SqlFlowParser.ColumnNameCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnName(SqlFlowParser.ColumnNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnNamePath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnNamePath(SqlFlowParser.ColumnNamePathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnNameList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnNameList(SqlFlowParser.ColumnNameListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnType(SqlFlowParser.ColumnTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#lengthOneDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLengthOneDimension(SqlFlowParser.LengthOneDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#lengthTwoOptionalDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLengthTwoOptionalDimension(SqlFlowParser.LengthTwoOptionalDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#lengthTwoStringDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLengthTwoStringDimension(SqlFlowParser.LengthTwoStringDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#lengthOneTypeDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLengthOneTypeDimension(SqlFlowParser.LengthOneTypeDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#mapTypeDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMapTypeDimension(SqlFlowParser.MapTypeDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#rowTypeDimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRowTypeDimension(SqlFlowParser.RowTypeDimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnConstraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnConstraint(SqlFlowParser.ColumnConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#metadataColumnDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMetadataColumnDefinition(SqlFlowParser.MetadataColumnDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#metadataKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMetadataKey(SqlFlowParser.MetadataKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#computedColumnDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComputedColumnDefinition(SqlFlowParser.ComputedColumnDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#computedColumnExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComputedColumnExpression(SqlFlowParser.ComputedColumnExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#watermarkDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWatermarkDefinition(SqlFlowParser.WatermarkDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tableConstraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableConstraint(SqlFlowParser.TableConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#constraintName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraintName(SqlFlowParser.ConstraintNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#selfDefinitionClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfDefinitionClause(SqlFlowParser.SelfDefinitionClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#partitionDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPartitionDefinition(SqlFlowParser.PartitionDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#transformList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransformList(SqlFlowParser.TransformListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identityTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentityTransform(SqlFlowParser.IdentityTransformContext ctx);
	/**
	 * Visit a parse tree produced by the {@code applyTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitApplyTransform(SqlFlowParser.ApplyTransformContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#transformArgument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransformArgument(SqlFlowParser.TransformArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#likeDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLikeDefinition(SqlFlowParser.LikeDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#likeOption}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLikeOption(SqlFlowParser.LikeOptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createCatalog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateCatalog(SqlFlowParser.CreateCatalogContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createDatabase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateDatabase(SqlFlowParser.CreateDatabaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createView}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateView(SqlFlowParser.CreateViewContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#createFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreateFunction(SqlFlowParser.CreateFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#usingClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUsingClause(SqlFlowParser.UsingClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#jarFileName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJarFileName(SqlFlowParser.JarFileNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#alterTable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlterTable(SqlFlowParser.AlterTableContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#renameDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRenameDefinition(SqlFlowParser.RenameDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#setKeyValueDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetKeyValueDefinition(SqlFlowParser.SetKeyValueDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#addConstraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddConstraint(SqlFlowParser.AddConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropConstraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropConstraint(SqlFlowParser.DropConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#addUnique}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddUnique(SqlFlowParser.AddUniqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#notForced}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotForced(SqlFlowParser.NotForcedContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#alterView}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlterView(SqlFlowParser.AlterViewContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#alterDatabase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlterDatabase(SqlFlowParser.AlterDatabaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#alterFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlterFunction(SqlFlowParser.AlterFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropCatalog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropCatalog(SqlFlowParser.DropCatalogContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropTable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropTable(SqlFlowParser.DropTableContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropDatabase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropDatabase(SqlFlowParser.DropDatabaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropView}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropView(SqlFlowParser.DropViewContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dropFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDropFunction(SqlFlowParser.DropFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#insertStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertStatement(SqlFlowParser.InsertStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#insertSimpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertSimpleStatement(SqlFlowParser.InsertSimpleStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#insertPartitionDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertPartitionDefinition(SqlFlowParser.InsertPartitionDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#valuesDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValuesDefinition(SqlFlowParser.ValuesDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#valuesRowDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValuesRowDefinition(SqlFlowParser.ValuesRowDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#insertMulStatementCompatibility}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertMulStatementCompatibility(SqlFlowParser.InsertMulStatementCompatibilityContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#insertMulStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertMulStatement(SqlFlowParser.InsertMulStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#queryStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQueryStatement(SqlFlowParser.QueryStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#valuesClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValuesClause(SqlFlowParser.ValuesClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#withClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithClause(SqlFlowParser.WithClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#withItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithItem(SqlFlowParser.WithItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#withItemName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithItemName(SqlFlowParser.WithItemNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#selectStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectStatement(SqlFlowParser.SelectStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#selectClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectClause(SqlFlowParser.SelectClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#projectItemDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProjectItemDefinition(SqlFlowParser.ProjectItemDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#overWindowItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOverWindowItem(SqlFlowParser.OverWindowItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#fromClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFromClause(SqlFlowParser.FromClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tableExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableExpression(SqlFlowParser.TableExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tableReference}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableReference(SqlFlowParser.TableReferenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePrimary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePrimary(SqlFlowParser.TablePrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#systemTimePeriod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSystemTimePeriod(SqlFlowParser.SystemTimePeriodContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dateTimeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDateTimeExpression(SqlFlowParser.DateTimeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#inlineDataValueClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInlineDataValueClause(SqlFlowParser.InlineDataValueClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowTVFClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowTVFClause(SqlFlowParser.WindowTVFClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowTVFExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowTVFExpression(SqlFlowParser.WindowTVFExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowTVFName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowTVFName(SqlFlowParser.WindowTVFNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowTVFParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowTVFParam(SqlFlowParser.WindowTVFParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timeIntervalParamName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeIntervalParamName(SqlFlowParser.TimeIntervalParamNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#columnDescriptor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnDescriptor(SqlFlowParser.ColumnDescriptorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#joinCondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJoinCondition(SqlFlowParser.JoinConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#whereClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhereClause(SqlFlowParser.WhereClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupByClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupByClause(SqlFlowParser.GroupByClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupItemDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupItemDefinition(SqlFlowParser.GroupItemDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupingSets}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupingSets(SqlFlowParser.GroupingSetsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupingSetsNotationName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupingSetsNotationName(SqlFlowParser.GroupingSetsNotationNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupWindowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupWindowFunction(SqlFlowParser.GroupWindowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#groupWindowFunctionName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupWindowFunctionName(SqlFlowParser.GroupWindowFunctionNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timeAttrColumn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeAttrColumn(SqlFlowParser.TimeAttrColumnContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#havingClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHavingClause(SqlFlowParser.HavingClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowClause(SqlFlowParser.WindowClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#namedWindow}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedWindow(SqlFlowParser.NamedWindowContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowSpec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowSpec(SqlFlowParser.WindowSpecContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#matchRecognizeClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMatchRecognizeClause(SqlFlowParser.MatchRecognizeClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#orderByClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrderByClause(SqlFlowParser.OrderByClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#orderItemDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrderItemDefinition(SqlFlowParser.OrderItemDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#limitClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLimitClause(SqlFlowParser.LimitClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#partitionByClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPartitionByClause(SqlFlowParser.PartitionByClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#quantifiers}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuantifiers(SqlFlowParser.QuantifiersContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#measuresClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMeasuresClause(SqlFlowParser.MeasuresClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#patternDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternDefinition(SqlFlowParser.PatternDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#patternVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternVariable(SqlFlowParser.PatternVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#outputMode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutputMode(SqlFlowParser.OutputModeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#afterMatchStrategy}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterMatchStrategy(SqlFlowParser.AfterMatchStrategyContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#patternVariablesDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternVariablesDefinition(SqlFlowParser.PatternVariablesDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#windowFrame}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWindowFrame(SqlFlowParser.WindowFrameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#frameBound}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFrameBound(SqlFlowParser.FrameBoundContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#withinClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithinClause(SqlFlowParser.WithinClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(SqlFlowParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalNot}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalNot(SqlFlowParser.LogicalNotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code predicated}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPredicated(SqlFlowParser.PredicatedContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exists}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExists(SqlFlowParser.ExistsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalNested}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalNested(SqlFlowParser.LogicalNestedContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalBinary}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalBinary(SqlFlowParser.LogicalBinaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#predicate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPredicate(SqlFlowParser.PredicateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#likePredicate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLikePredicate(SqlFlowParser.LikePredicateContext ctx);
	/**
	 * Visit a parse tree produced by the {@code valueExpressionDefault}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueExpressionDefault(SqlFlowParser.ValueExpressionDefaultContext ctx);
	/**
	 * Visit a parse tree produced by the {@code comparison}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(SqlFlowParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arithmeticBinary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmeticBinary(SqlFlowParser.ArithmeticBinaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arithmeticUnary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmeticUnary(SqlFlowParser.ArithmeticUnaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionCallExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallExpression(SqlFlowParser.FunctionCallExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code dereference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDereference(SqlFlowParser.DereferenceContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleCase(SqlFlowParser.SimpleCaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code columnReference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnReference(SqlFlowParser.ColumnReferenceContext ctx);
	/**
	 * Visit a parse tree produced by the {@code last}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLast(SqlFlowParser.LastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code star}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStar(SqlFlowParser.StarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code subscript}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubscript(SqlFlowParser.SubscriptContext ctx);
	/**
	 * Visit a parse tree produced by the {@code subqueryExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubqueryExpression(SqlFlowParser.SubqueryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cast}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCast(SqlFlowParser.CastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constantDefault}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstantDefault(SqlFlowParser.ConstantDefaultContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenthesizedExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenthesizedExpression(SqlFlowParser.ParenthesizedExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionCall}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(SqlFlowParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code searchedCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSearchedCase(SqlFlowParser.SearchedCaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code position}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosition(SqlFlowParser.PositionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code first}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFirst(SqlFlowParser.FirstContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionNameCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionNameCreate(SqlFlowParser.FunctionNameCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionName(SqlFlowParser.FunctionNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionNameAndParams}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionNameAndParams(SqlFlowParser.FunctionNameAndParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionNameWithParams}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionNameWithParams(SqlFlowParser.FunctionNameWithParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#functionParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionParam(SqlFlowParser.FunctionParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#dereferenceDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDereferenceDefinition(SqlFlowParser.DereferenceDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#correlationName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCorrelationName(SqlFlowParser.CorrelationNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#qualifiedName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifiedName(SqlFlowParser.QualifiedNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timeIntervalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeIntervalExpression(SqlFlowParser.TimeIntervalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#errorCapturingMultiUnitsInterval}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitErrorCapturingMultiUnitsInterval(SqlFlowParser.ErrorCapturingMultiUnitsIntervalContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#multiUnitsInterval}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiUnitsInterval(SqlFlowParser.MultiUnitsIntervalContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#errorCapturingUnitToUnitInterval}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitErrorCapturingUnitToUnitInterval(SqlFlowParser.ErrorCapturingUnitToUnitIntervalContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#unitToUnitInterval}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnitToUnitInterval(SqlFlowParser.UnitToUnitIntervalContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#intervalValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntervalValue(SqlFlowParser.IntervalValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tableAlias}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableAlias(SqlFlowParser.TableAliasContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#errorCapturingIdentifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitErrorCapturingIdentifier(SqlFlowParser.ErrorCapturingIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code errorIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitErrorIdent(SqlFlowParser.ErrorIdentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code realIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRealIdent(SqlFlowParser.RealIdentContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#identifierList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierList(SqlFlowParser.IdentifierListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#identifierSeq}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierSeq(SqlFlowParser.IdentifierSeqContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unquotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnquotedIdentifierAlternative(SqlFlowParser.UnquotedIdentifierAlternativeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code quotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuotedIdentifierAlternative(SqlFlowParser.QuotedIdentifierAlternativeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nonReservedKeywordsAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNonReservedKeywordsAlternative(SqlFlowParser.NonReservedKeywordsAlternativeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#unquotedIdentifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnquotedIdentifier(SqlFlowParser.UnquotedIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#quotedIdentifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuotedIdentifier(SqlFlowParser.QuotedIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#whenClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenClause(SqlFlowParser.WhenClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#catalogPath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatalogPath(SqlFlowParser.CatalogPathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#catalogPathCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatalogPathCreate(SqlFlowParser.CatalogPathCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#databasePath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDatabasePath(SqlFlowParser.DatabasePathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#databasePathCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDatabasePathCreate(SqlFlowParser.DatabasePathCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePathCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePathCreate(SqlFlowParser.TablePathCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePath(SqlFlowParser.TablePathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#viewPath}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitViewPath(SqlFlowParser.ViewPathContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#viewPathCreate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitViewPathCreate(SqlFlowParser.ViewPathCreateContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#uid}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUid(SqlFlowParser.UidContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#withOption}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithOption(SqlFlowParser.WithOptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#ifNotExists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfNotExists(SqlFlowParser.IfNotExistsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#ifExists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfExists(SqlFlowParser.IfExistsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePropertyList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePropertyList(SqlFlowParser.TablePropertyListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tableProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableProperty(SqlFlowParser.TablePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePropertyKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePropertyKey(SqlFlowParser.TablePropertyKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#tablePropertyValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTablePropertyValue(SqlFlowParser.TablePropertyValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#logicalOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOperator(SqlFlowParser.LogicalOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#comparisonOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonOperator(SqlFlowParser.ComparisonOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#bitOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitOperator(SqlFlowParser.BitOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#mathOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMathOperator(SqlFlowParser.MathOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#unaryOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryOperator(SqlFlowParser.UnaryOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#constant}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstant(SqlFlowParser.ConstantContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timePointLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimePointLiteral(SqlFlowParser.TimePointLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#stringLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteral(SqlFlowParser.StringLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#decimalLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecimalLiteral(SqlFlowParser.DecimalLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#booleanLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanLiteral(SqlFlowParser.BooleanLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#setQuantifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetQuantifier(SqlFlowParser.SetQuantifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timePointUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimePointUnit(SqlFlowParser.TimePointUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#timeIntervalUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeIntervalUnit(SqlFlowParser.TimeIntervalUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncParam}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedKeywordsUsedAsFuncParam(SqlFlowParser.ReservedKeywordsUsedAsFuncParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#reservedKeywordsNoParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedKeywordsNoParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsNoParamsUsedAsFuncNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#reservedKeywordsFollowParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedKeywordsFollowParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsFollowParamsUsedAsFuncNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedKeywordsUsedAsFuncName(SqlFlowParser.ReservedKeywordsUsedAsFuncNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlFlowParser#nonReservedKeywords}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNonReservedKeywords(SqlFlowParser.NonReservedKeywordsContext ctx);
}