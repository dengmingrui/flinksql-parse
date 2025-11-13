package com.chuncui.parse.flinksql.lineage.parser;// Generated from SqlFlowParser.g4 by ANTLR 4.10.1



import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SqlFlowParser}.
 */
public interface SqlFlowParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(SqlFlowParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(SqlFlowParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#singleStatement}.
	 * @param ctx the parse tree
	 */
	void enterSingleStatement(SqlFlowParser.SingleStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#singleStatement}.
	 * @param ctx the parse tree
	 */
	void exitSingleStatement(SqlFlowParser.SingleStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#sqlStatement}.
	 * @param ctx the parse tree
	 */
	void enterSqlStatement(SqlFlowParser.SqlStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#sqlStatement}.
	 * @param ctx the parse tree
	 */
	void exitSqlStatement(SqlFlowParser.SqlStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(SqlFlowParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(SqlFlowParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#ddlStatement}.
	 * @param ctx the parse tree
	 */
	void enterDdlStatement(SqlFlowParser.DdlStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#ddlStatement}.
	 * @param ctx the parse tree
	 */
	void exitDdlStatement(SqlFlowParser.DdlStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dmlStatement}.
	 * @param ctx the parse tree
	 */
	void enterDmlStatement(SqlFlowParser.DmlStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dmlStatement}.
	 * @param ctx the parse tree
	 */
	void exitDmlStatement(SqlFlowParser.DmlStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#describeStatement}.
	 * @param ctx the parse tree
	 */
	void enterDescribeStatement(SqlFlowParser.DescribeStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#describeStatement}.
	 * @param ctx the parse tree
	 */
	void exitDescribeStatement(SqlFlowParser.DescribeStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#explainStatement}.
	 * @param ctx the parse tree
	 */
	void enterExplainStatement(SqlFlowParser.ExplainStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#explainStatement}.
	 * @param ctx the parse tree
	 */
	void exitExplainStatement(SqlFlowParser.ExplainStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#explainDetails}.
	 * @param ctx the parse tree
	 */
	void enterExplainDetails(SqlFlowParser.ExplainDetailsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#explainDetails}.
	 * @param ctx the parse tree
	 */
	void exitExplainDetails(SqlFlowParser.ExplainDetailsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#explainDetail}.
	 * @param ctx the parse tree
	 */
	void enterExplainDetail(SqlFlowParser.ExplainDetailContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#explainDetail}.
	 * @param ctx the parse tree
	 */
	void exitExplainDetail(SqlFlowParser.ExplainDetailContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#useStatement}.
	 * @param ctx the parse tree
	 */
	void enterUseStatement(SqlFlowParser.UseStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#useStatement}.
	 * @param ctx the parse tree
	 */
	void exitUseStatement(SqlFlowParser.UseStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#useModuleStatement}.
	 * @param ctx the parse tree
	 */
	void enterUseModuleStatement(SqlFlowParser.UseModuleStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#useModuleStatement}.
	 * @param ctx the parse tree
	 */
	void exitUseModuleStatement(SqlFlowParser.UseModuleStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#showStatement}.
	 * @param ctx the parse tree
	 */
	void enterShowStatement(SqlFlowParser.ShowStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#showStatement}.
	 * @param ctx the parse tree
	 */
	void exitShowStatement(SqlFlowParser.ShowStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#loadStatement}.
	 * @param ctx the parse tree
	 */
	void enterLoadStatement(SqlFlowParser.LoadStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#loadStatement}.
	 * @param ctx the parse tree
	 */
	void exitLoadStatement(SqlFlowParser.LoadStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#unloadStatement}.
	 * @param ctx the parse tree
	 */
	void enterUnloadStatement(SqlFlowParser.UnloadStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#unloadStatement}.
	 * @param ctx the parse tree
	 */
	void exitUnloadStatement(SqlFlowParser.UnloadStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#setStatement}.
	 * @param ctx the parse tree
	 */
	void enterSetStatement(SqlFlowParser.SetStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#setStatement}.
	 * @param ctx the parse tree
	 */
	void exitSetStatement(SqlFlowParser.SetStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#resetStatement}.
	 * @param ctx the parse tree
	 */
	void enterResetStatement(SqlFlowParser.ResetStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#resetStatement}.
	 * @param ctx the parse tree
	 */
	void exitResetStatement(SqlFlowParser.ResetStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#jarStatement}.
	 * @param ctx the parse tree
	 */
	void enterJarStatement(SqlFlowParser.JarStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#jarStatement}.
	 * @param ctx the parse tree
	 */
	void exitJarStatement(SqlFlowParser.JarStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dtAddStatement}.
	 * @param ctx the parse tree
	 */
	void enterDtAddStatement(SqlFlowParser.DtAddStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dtAddStatement}.
	 * @param ctx the parse tree
	 */
	void exitDtAddStatement(SqlFlowParser.DtAddStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dtFilePath}.
	 * @param ctx the parse tree
	 */
	void enterDtFilePath(SqlFlowParser.DtFilePathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dtFilePath}.
	 * @param ctx the parse tree
	 */
	void exitDtFilePath(SqlFlowParser.DtFilePathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createTable}.
	 * @param ctx the parse tree
	 */
	void enterCreateTable(SqlFlowParser.CreateTableContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createTable}.
	 * @param ctx the parse tree
	 */
	void exitCreateTable(SqlFlowParser.CreateTableContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#simpleCreateTable}.
	 * @param ctx the parse tree
	 */
	void enterSimpleCreateTable(SqlFlowParser.SimpleCreateTableContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#simpleCreateTable}.
	 * @param ctx the parse tree
	 */
	void exitSimpleCreateTable(SqlFlowParser.SimpleCreateTableContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createTableAsSelect}.
	 * @param ctx the parse tree
	 */
	void enterCreateTableAsSelect(SqlFlowParser.CreateTableAsSelectContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createTableAsSelect}.
	 * @param ctx the parse tree
	 */
	void exitCreateTableAsSelect(SqlFlowParser.CreateTableAsSelectContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnOptionDefinition}.
	 * @param ctx the parse tree
	 */
	void enterColumnOptionDefinition(SqlFlowParser.ColumnOptionDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnOptionDefinition}.
	 * @param ctx the parse tree
	 */
	void exitColumnOptionDefinition(SqlFlowParser.ColumnOptionDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#physicalColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPhysicalColumnDefinition(SqlFlowParser.PhysicalColumnDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#physicalColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPhysicalColumnDefinition(SqlFlowParser.PhysicalColumnDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnNameCreate}.
	 * @param ctx the parse tree
	 */
	void enterColumnNameCreate(SqlFlowParser.ColumnNameCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnNameCreate}.
	 * @param ctx the parse tree
	 */
	void exitColumnNameCreate(SqlFlowParser.ColumnNameCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnName}.
	 * @param ctx the parse tree
	 */
	void enterColumnName(SqlFlowParser.ColumnNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnName}.
	 * @param ctx the parse tree
	 */
	void exitColumnName(SqlFlowParser.ColumnNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnNamePath}.
	 * @param ctx the parse tree
	 */
	void enterColumnNamePath(SqlFlowParser.ColumnNamePathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnNamePath}.
	 * @param ctx the parse tree
	 */
	void exitColumnNamePath(SqlFlowParser.ColumnNamePathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnNameList}.
	 * @param ctx the parse tree
	 */
	void enterColumnNameList(SqlFlowParser.ColumnNameListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnNameList}.
	 * @param ctx the parse tree
	 */
	void exitColumnNameList(SqlFlowParser.ColumnNameListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnType}.
	 * @param ctx the parse tree
	 */
	void enterColumnType(SqlFlowParser.ColumnTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnType}.
	 * @param ctx the parse tree
	 */
	void exitColumnType(SqlFlowParser.ColumnTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#lengthOneDimension}.
	 * @param ctx the parse tree
	 */
	void enterLengthOneDimension(SqlFlowParser.LengthOneDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#lengthOneDimension}.
	 * @param ctx the parse tree
	 */
	void exitLengthOneDimension(SqlFlowParser.LengthOneDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#lengthTwoOptionalDimension}.
	 * @param ctx the parse tree
	 */
	void enterLengthTwoOptionalDimension(SqlFlowParser.LengthTwoOptionalDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#lengthTwoOptionalDimension}.
	 * @param ctx the parse tree
	 */
	void exitLengthTwoOptionalDimension(SqlFlowParser.LengthTwoOptionalDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#lengthTwoStringDimension}.
	 * @param ctx the parse tree
	 */
	void enterLengthTwoStringDimension(SqlFlowParser.LengthTwoStringDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#lengthTwoStringDimension}.
	 * @param ctx the parse tree
	 */
	void exitLengthTwoStringDimension(SqlFlowParser.LengthTwoStringDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#lengthOneTypeDimension}.
	 * @param ctx the parse tree
	 */
	void enterLengthOneTypeDimension(SqlFlowParser.LengthOneTypeDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#lengthOneTypeDimension}.
	 * @param ctx the parse tree
	 */
	void exitLengthOneTypeDimension(SqlFlowParser.LengthOneTypeDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#mapTypeDimension}.
	 * @param ctx the parse tree
	 */
	void enterMapTypeDimension(SqlFlowParser.MapTypeDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#mapTypeDimension}.
	 * @param ctx the parse tree
	 */
	void exitMapTypeDimension(SqlFlowParser.MapTypeDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#rowTypeDimension}.
	 * @param ctx the parse tree
	 */
	void enterRowTypeDimension(SqlFlowParser.RowTypeDimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#rowTypeDimension}.
	 * @param ctx the parse tree
	 */
	void exitRowTypeDimension(SqlFlowParser.RowTypeDimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnConstraint}.
	 * @param ctx the parse tree
	 */
	void enterColumnConstraint(SqlFlowParser.ColumnConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnConstraint}.
	 * @param ctx the parse tree
	 */
	void exitColumnConstraint(SqlFlowParser.ColumnConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#metadataColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMetadataColumnDefinition(SqlFlowParser.MetadataColumnDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#metadataColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMetadataColumnDefinition(SqlFlowParser.MetadataColumnDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#metadataKey}.
	 * @param ctx the parse tree
	 */
	void enterMetadataKey(SqlFlowParser.MetadataKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#metadataKey}.
	 * @param ctx the parse tree
	 */
	void exitMetadataKey(SqlFlowParser.MetadataKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#computedColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void enterComputedColumnDefinition(SqlFlowParser.ComputedColumnDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#computedColumnDefinition}.
	 * @param ctx the parse tree
	 */
	void exitComputedColumnDefinition(SqlFlowParser.ComputedColumnDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#computedColumnExpression}.
	 * @param ctx the parse tree
	 */
	void enterComputedColumnExpression(SqlFlowParser.ComputedColumnExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#computedColumnExpression}.
	 * @param ctx the parse tree
	 */
	void exitComputedColumnExpression(SqlFlowParser.ComputedColumnExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#watermarkDefinition}.
	 * @param ctx the parse tree
	 */
	void enterWatermarkDefinition(SqlFlowParser.WatermarkDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#watermarkDefinition}.
	 * @param ctx the parse tree
	 */
	void exitWatermarkDefinition(SqlFlowParser.WatermarkDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tableConstraint}.
	 * @param ctx the parse tree
	 */
	void enterTableConstraint(SqlFlowParser.TableConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tableConstraint}.
	 * @param ctx the parse tree
	 */
	void exitTableConstraint(SqlFlowParser.TableConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#constraintName}.
	 * @param ctx the parse tree
	 */
	void enterConstraintName(SqlFlowParser.ConstraintNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#constraintName}.
	 * @param ctx the parse tree
	 */
	void exitConstraintName(SqlFlowParser.ConstraintNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#selfDefinitionClause}.
	 * @param ctx the parse tree
	 */
	void enterSelfDefinitionClause(SqlFlowParser.SelfDefinitionClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#selfDefinitionClause}.
	 * @param ctx the parse tree
	 */
	void exitSelfDefinitionClause(SqlFlowParser.SelfDefinitionClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#partitionDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPartitionDefinition(SqlFlowParser.PartitionDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#partitionDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPartitionDefinition(SqlFlowParser.PartitionDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#transformList}.
	 * @param ctx the parse tree
	 */
	void enterTransformList(SqlFlowParser.TransformListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#transformList}.
	 * @param ctx the parse tree
	 */
	void exitTransformList(SqlFlowParser.TransformListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code identityTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 */
	void enterIdentityTransform(SqlFlowParser.IdentityTransformContext ctx);
	/**
	 * Exit a parse tree produced by the {@code identityTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 */
	void exitIdentityTransform(SqlFlowParser.IdentityTransformContext ctx);
	/**
	 * Enter a parse tree produced by the {@code applyTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 */
	void enterApplyTransform(SqlFlowParser.ApplyTransformContext ctx);
	/**
	 * Exit a parse tree produced by the {@code applyTransform}
	 * labeled alternative in {@link SqlFlowParser#transform}.
	 * @param ctx the parse tree
	 */
	void exitApplyTransform(SqlFlowParser.ApplyTransformContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#transformArgument}.
	 * @param ctx the parse tree
	 */
	void enterTransformArgument(SqlFlowParser.TransformArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#transformArgument}.
	 * @param ctx the parse tree
	 */
	void exitTransformArgument(SqlFlowParser.TransformArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#likeDefinition}.
	 * @param ctx the parse tree
	 */
	void enterLikeDefinition(SqlFlowParser.LikeDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#likeDefinition}.
	 * @param ctx the parse tree
	 */
	void exitLikeDefinition(SqlFlowParser.LikeDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#likeOption}.
	 * @param ctx the parse tree
	 */
	void enterLikeOption(SqlFlowParser.LikeOptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#likeOption}.
	 * @param ctx the parse tree
	 */
	void exitLikeOption(SqlFlowParser.LikeOptionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createCatalog}.
	 * @param ctx the parse tree
	 */
	void enterCreateCatalog(SqlFlowParser.CreateCatalogContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createCatalog}.
	 * @param ctx the parse tree
	 */
	void exitCreateCatalog(SqlFlowParser.CreateCatalogContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createDatabase}.
	 * @param ctx the parse tree
	 */
	void enterCreateDatabase(SqlFlowParser.CreateDatabaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createDatabase}.
	 * @param ctx the parse tree
	 */
	void exitCreateDatabase(SqlFlowParser.CreateDatabaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createView}.
	 * @param ctx the parse tree
	 */
	void enterCreateView(SqlFlowParser.CreateViewContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createView}.
	 * @param ctx the parse tree
	 */
	void exitCreateView(SqlFlowParser.CreateViewContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#createFunction}.
	 * @param ctx the parse tree
	 */
	void enterCreateFunction(SqlFlowParser.CreateFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#createFunction}.
	 * @param ctx the parse tree
	 */
	void exitCreateFunction(SqlFlowParser.CreateFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#usingClause}.
	 * @param ctx the parse tree
	 */
	void enterUsingClause(SqlFlowParser.UsingClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#usingClause}.
	 * @param ctx the parse tree
	 */
	void exitUsingClause(SqlFlowParser.UsingClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#jarFileName}.
	 * @param ctx the parse tree
	 */
	void enterJarFileName(SqlFlowParser.JarFileNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#jarFileName}.
	 * @param ctx the parse tree
	 */
	void exitJarFileName(SqlFlowParser.JarFileNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#alterTable}.
	 * @param ctx the parse tree
	 */
	void enterAlterTable(SqlFlowParser.AlterTableContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#alterTable}.
	 * @param ctx the parse tree
	 */
	void exitAlterTable(SqlFlowParser.AlterTableContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#renameDefinition}.
	 * @param ctx the parse tree
	 */
	void enterRenameDefinition(SqlFlowParser.RenameDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#renameDefinition}.
	 * @param ctx the parse tree
	 */
	void exitRenameDefinition(SqlFlowParser.RenameDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#setKeyValueDefinition}.
	 * @param ctx the parse tree
	 */
	void enterSetKeyValueDefinition(SqlFlowParser.SetKeyValueDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#setKeyValueDefinition}.
	 * @param ctx the parse tree
	 */
	void exitSetKeyValueDefinition(SqlFlowParser.SetKeyValueDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#addConstraint}.
	 * @param ctx the parse tree
	 */
	void enterAddConstraint(SqlFlowParser.AddConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#addConstraint}.
	 * @param ctx the parse tree
	 */
	void exitAddConstraint(SqlFlowParser.AddConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropConstraint}.
	 * @param ctx the parse tree
	 */
	void enterDropConstraint(SqlFlowParser.DropConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropConstraint}.
	 * @param ctx the parse tree
	 */
	void exitDropConstraint(SqlFlowParser.DropConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#addUnique}.
	 * @param ctx the parse tree
	 */
	void enterAddUnique(SqlFlowParser.AddUniqueContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#addUnique}.
	 * @param ctx the parse tree
	 */
	void exitAddUnique(SqlFlowParser.AddUniqueContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#notForced}.
	 * @param ctx the parse tree
	 */
	void enterNotForced(SqlFlowParser.NotForcedContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#notForced}.
	 * @param ctx the parse tree
	 */
	void exitNotForced(SqlFlowParser.NotForcedContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#alterView}.
	 * @param ctx the parse tree
	 */
	void enterAlterView(SqlFlowParser.AlterViewContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#alterView}.
	 * @param ctx the parse tree
	 */
	void exitAlterView(SqlFlowParser.AlterViewContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#alterDatabase}.
	 * @param ctx the parse tree
	 */
	void enterAlterDatabase(SqlFlowParser.AlterDatabaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#alterDatabase}.
	 * @param ctx the parse tree
	 */
	void exitAlterDatabase(SqlFlowParser.AlterDatabaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#alterFunction}.
	 * @param ctx the parse tree
	 */
	void enterAlterFunction(SqlFlowParser.AlterFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#alterFunction}.
	 * @param ctx the parse tree
	 */
	void exitAlterFunction(SqlFlowParser.AlterFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropCatalog}.
	 * @param ctx the parse tree
	 */
	void enterDropCatalog(SqlFlowParser.DropCatalogContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropCatalog}.
	 * @param ctx the parse tree
	 */
	void exitDropCatalog(SqlFlowParser.DropCatalogContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropTable}.
	 * @param ctx the parse tree
	 */
	void enterDropTable(SqlFlowParser.DropTableContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropTable}.
	 * @param ctx the parse tree
	 */
	void exitDropTable(SqlFlowParser.DropTableContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropDatabase}.
	 * @param ctx the parse tree
	 */
	void enterDropDatabase(SqlFlowParser.DropDatabaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropDatabase}.
	 * @param ctx the parse tree
	 */
	void exitDropDatabase(SqlFlowParser.DropDatabaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropView}.
	 * @param ctx the parse tree
	 */
	void enterDropView(SqlFlowParser.DropViewContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropView}.
	 * @param ctx the parse tree
	 */
	void exitDropView(SqlFlowParser.DropViewContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dropFunction}.
	 * @param ctx the parse tree
	 */
	void enterDropFunction(SqlFlowParser.DropFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dropFunction}.
	 * @param ctx the parse tree
	 */
	void exitDropFunction(SqlFlowParser.DropFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#insertStatement}.
	 * @param ctx the parse tree
	 */
	void enterInsertStatement(SqlFlowParser.InsertStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#insertStatement}.
	 * @param ctx the parse tree
	 */
	void exitInsertStatement(SqlFlowParser.InsertStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#insertSimpleStatement}.
	 * @param ctx the parse tree
	 */
	void enterInsertSimpleStatement(SqlFlowParser.InsertSimpleStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#insertSimpleStatement}.
	 * @param ctx the parse tree
	 */
	void exitInsertSimpleStatement(SqlFlowParser.InsertSimpleStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#insertPartitionDefinition}.
	 * @param ctx the parse tree
	 */
	void enterInsertPartitionDefinition(SqlFlowParser.InsertPartitionDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#insertPartitionDefinition}.
	 * @param ctx the parse tree
	 */
	void exitInsertPartitionDefinition(SqlFlowParser.InsertPartitionDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#valuesDefinition}.
	 * @param ctx the parse tree
	 */
	void enterValuesDefinition(SqlFlowParser.ValuesDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#valuesDefinition}.
	 * @param ctx the parse tree
	 */
	void exitValuesDefinition(SqlFlowParser.ValuesDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#valuesRowDefinition}.
	 * @param ctx the parse tree
	 */
	void enterValuesRowDefinition(SqlFlowParser.ValuesRowDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#valuesRowDefinition}.
	 * @param ctx the parse tree
	 */
	void exitValuesRowDefinition(SqlFlowParser.ValuesRowDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#insertMulStatementCompatibility}.
	 * @param ctx the parse tree
	 */
	void enterInsertMulStatementCompatibility(SqlFlowParser.InsertMulStatementCompatibilityContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#insertMulStatementCompatibility}.
	 * @param ctx the parse tree
	 */
	void exitInsertMulStatementCompatibility(SqlFlowParser.InsertMulStatementCompatibilityContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#insertMulStatement}.
	 * @param ctx the parse tree
	 */
	void enterInsertMulStatement(SqlFlowParser.InsertMulStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#insertMulStatement}.
	 * @param ctx the parse tree
	 */
	void exitInsertMulStatement(SqlFlowParser.InsertMulStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#queryStatement}.
	 * @param ctx the parse tree
	 */
	void enterQueryStatement(SqlFlowParser.QueryStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#queryStatement}.
	 * @param ctx the parse tree
	 */
	void exitQueryStatement(SqlFlowParser.QueryStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#valuesClause}.
	 * @param ctx the parse tree
	 */
	void enterValuesClause(SqlFlowParser.ValuesClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#valuesClause}.
	 * @param ctx the parse tree
	 */
	void exitValuesClause(SqlFlowParser.ValuesClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#withClause}.
	 * @param ctx the parse tree
	 */
	void enterWithClause(SqlFlowParser.WithClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#withClause}.
	 * @param ctx the parse tree
	 */
	void exitWithClause(SqlFlowParser.WithClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#withItem}.
	 * @param ctx the parse tree
	 */
	void enterWithItem(SqlFlowParser.WithItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#withItem}.
	 * @param ctx the parse tree
	 */
	void exitWithItem(SqlFlowParser.WithItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#withItemName}.
	 * @param ctx the parse tree
	 */
	void enterWithItemName(SqlFlowParser.WithItemNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#withItemName}.
	 * @param ctx the parse tree
	 */
	void exitWithItemName(SqlFlowParser.WithItemNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#selectStatement}.
	 * @param ctx the parse tree
	 */
	void enterSelectStatement(SqlFlowParser.SelectStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#selectStatement}.
	 * @param ctx the parse tree
	 */
	void exitSelectStatement(SqlFlowParser.SelectStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#selectClause}.
	 * @param ctx the parse tree
	 */
	void enterSelectClause(SqlFlowParser.SelectClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#selectClause}.
	 * @param ctx the parse tree
	 */
	void exitSelectClause(SqlFlowParser.SelectClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#projectItemDefinition}.
	 * @param ctx the parse tree
	 */
	void enterProjectItemDefinition(SqlFlowParser.ProjectItemDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#projectItemDefinition}.
	 * @param ctx the parse tree
	 */
	void exitProjectItemDefinition(SqlFlowParser.ProjectItemDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#overWindowItem}.
	 * @param ctx the parse tree
	 */
	void enterOverWindowItem(SqlFlowParser.OverWindowItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#overWindowItem}.
	 * @param ctx the parse tree
	 */
	void exitOverWindowItem(SqlFlowParser.OverWindowItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#fromClause}.
	 * @param ctx the parse tree
	 */
	void enterFromClause(SqlFlowParser.FromClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#fromClause}.
	 * @param ctx the parse tree
	 */
	void exitFromClause(SqlFlowParser.FromClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tableExpression}.
	 * @param ctx the parse tree
	 */
	void enterTableExpression(SqlFlowParser.TableExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tableExpression}.
	 * @param ctx the parse tree
	 */
	void exitTableExpression(SqlFlowParser.TableExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tableReference}.
	 * @param ctx the parse tree
	 */
	void enterTableReference(SqlFlowParser.TableReferenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tableReference}.
	 * @param ctx the parse tree
	 */
	void exitTableReference(SqlFlowParser.TableReferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePrimary}.
	 * @param ctx the parse tree
	 */
	void enterTablePrimary(SqlFlowParser.TablePrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePrimary}.
	 * @param ctx the parse tree
	 */
	void exitTablePrimary(SqlFlowParser.TablePrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#systemTimePeriod}.
	 * @param ctx the parse tree
	 */
	void enterSystemTimePeriod(SqlFlowParser.SystemTimePeriodContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#systemTimePeriod}.
	 * @param ctx the parse tree
	 */
	void exitSystemTimePeriod(SqlFlowParser.SystemTimePeriodContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dateTimeExpression}.
	 * @param ctx the parse tree
	 */
	void enterDateTimeExpression(SqlFlowParser.DateTimeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dateTimeExpression}.
	 * @param ctx the parse tree
	 */
	void exitDateTimeExpression(SqlFlowParser.DateTimeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#inlineDataValueClause}.
	 * @param ctx the parse tree
	 */
	void enterInlineDataValueClause(SqlFlowParser.InlineDataValueClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#inlineDataValueClause}.
	 * @param ctx the parse tree
	 */
	void exitInlineDataValueClause(SqlFlowParser.InlineDataValueClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowTVFClause}.
	 * @param ctx the parse tree
	 */
	void enterWindowTVFClause(SqlFlowParser.WindowTVFClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowTVFClause}.
	 * @param ctx the parse tree
	 */
	void exitWindowTVFClause(SqlFlowParser.WindowTVFClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowTVFExpression}.
	 * @param ctx the parse tree
	 */
	void enterWindowTVFExpression(SqlFlowParser.WindowTVFExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowTVFExpression}.
	 * @param ctx the parse tree
	 */
	void exitWindowTVFExpression(SqlFlowParser.WindowTVFExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowTVFName}.
	 * @param ctx the parse tree
	 */
	void enterWindowTVFName(SqlFlowParser.WindowTVFNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowTVFName}.
	 * @param ctx the parse tree
	 */
	void exitWindowTVFName(SqlFlowParser.WindowTVFNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowTVFParam}.
	 * @param ctx the parse tree
	 */
	void enterWindowTVFParam(SqlFlowParser.WindowTVFParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowTVFParam}.
	 * @param ctx the parse tree
	 */
	void exitWindowTVFParam(SqlFlowParser.WindowTVFParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timeIntervalParamName}.
	 * @param ctx the parse tree
	 */
	void enterTimeIntervalParamName(SqlFlowParser.TimeIntervalParamNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timeIntervalParamName}.
	 * @param ctx the parse tree
	 */
	void exitTimeIntervalParamName(SqlFlowParser.TimeIntervalParamNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#columnDescriptor}.
	 * @param ctx the parse tree
	 */
	void enterColumnDescriptor(SqlFlowParser.ColumnDescriptorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#columnDescriptor}.
	 * @param ctx the parse tree
	 */
	void exitColumnDescriptor(SqlFlowParser.ColumnDescriptorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#joinCondition}.
	 * @param ctx the parse tree
	 */
	void enterJoinCondition(SqlFlowParser.JoinConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#joinCondition}.
	 * @param ctx the parse tree
	 */
	void exitJoinCondition(SqlFlowParser.JoinConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void enterWhereClause(SqlFlowParser.WhereClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void exitWhereClause(SqlFlowParser.WhereClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupByClause}.
	 * @param ctx the parse tree
	 */
	void enterGroupByClause(SqlFlowParser.GroupByClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupByClause}.
	 * @param ctx the parse tree
	 */
	void exitGroupByClause(SqlFlowParser.GroupByClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupItemDefinition}.
	 * @param ctx the parse tree
	 */
	void enterGroupItemDefinition(SqlFlowParser.GroupItemDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupItemDefinition}.
	 * @param ctx the parse tree
	 */
	void exitGroupItemDefinition(SqlFlowParser.GroupItemDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupingSets}.
	 * @param ctx the parse tree
	 */
	void enterGroupingSets(SqlFlowParser.GroupingSetsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupingSets}.
	 * @param ctx the parse tree
	 */
	void exitGroupingSets(SqlFlowParser.GroupingSetsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupingSetsNotationName}.
	 * @param ctx the parse tree
	 */
	void enterGroupingSetsNotationName(SqlFlowParser.GroupingSetsNotationNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupingSetsNotationName}.
	 * @param ctx the parse tree
	 */
	void exitGroupingSetsNotationName(SqlFlowParser.GroupingSetsNotationNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupWindowFunction}.
	 * @param ctx the parse tree
	 */
	void enterGroupWindowFunction(SqlFlowParser.GroupWindowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupWindowFunction}.
	 * @param ctx the parse tree
	 */
	void exitGroupWindowFunction(SqlFlowParser.GroupWindowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#groupWindowFunctionName}.
	 * @param ctx the parse tree
	 */
	void enterGroupWindowFunctionName(SqlFlowParser.GroupWindowFunctionNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#groupWindowFunctionName}.
	 * @param ctx the parse tree
	 */
	void exitGroupWindowFunctionName(SqlFlowParser.GroupWindowFunctionNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timeAttrColumn}.
	 * @param ctx the parse tree
	 */
	void enterTimeAttrColumn(SqlFlowParser.TimeAttrColumnContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timeAttrColumn}.
	 * @param ctx the parse tree
	 */
	void exitTimeAttrColumn(SqlFlowParser.TimeAttrColumnContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#havingClause}.
	 * @param ctx the parse tree
	 */
	void enterHavingClause(SqlFlowParser.HavingClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#havingClause}.
	 * @param ctx the parse tree
	 */
	void exitHavingClause(SqlFlowParser.HavingClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowClause}.
	 * @param ctx the parse tree
	 */
	void enterWindowClause(SqlFlowParser.WindowClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowClause}.
	 * @param ctx the parse tree
	 */
	void exitWindowClause(SqlFlowParser.WindowClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#namedWindow}.
	 * @param ctx the parse tree
	 */
	void enterNamedWindow(SqlFlowParser.NamedWindowContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#namedWindow}.
	 * @param ctx the parse tree
	 */
	void exitNamedWindow(SqlFlowParser.NamedWindowContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowSpec}.
	 * @param ctx the parse tree
	 */
	void enterWindowSpec(SqlFlowParser.WindowSpecContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowSpec}.
	 * @param ctx the parse tree
	 */
	void exitWindowSpec(SqlFlowParser.WindowSpecContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#matchRecognizeClause}.
	 * @param ctx the parse tree
	 */
	void enterMatchRecognizeClause(SqlFlowParser.MatchRecognizeClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#matchRecognizeClause}.
	 * @param ctx the parse tree
	 */
	void exitMatchRecognizeClause(SqlFlowParser.MatchRecognizeClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#orderByClause}.
	 * @param ctx the parse tree
	 */
	void enterOrderByClause(SqlFlowParser.OrderByClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#orderByClause}.
	 * @param ctx the parse tree
	 */
	void exitOrderByClause(SqlFlowParser.OrderByClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#orderItemDefinition}.
	 * @param ctx the parse tree
	 */
	void enterOrderItemDefinition(SqlFlowParser.OrderItemDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#orderItemDefinition}.
	 * @param ctx the parse tree
	 */
	void exitOrderItemDefinition(SqlFlowParser.OrderItemDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#limitClause}.
	 * @param ctx the parse tree
	 */
	void enterLimitClause(SqlFlowParser.LimitClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#limitClause}.
	 * @param ctx the parse tree
	 */
	void exitLimitClause(SqlFlowParser.LimitClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#partitionByClause}.
	 * @param ctx the parse tree
	 */
	void enterPartitionByClause(SqlFlowParser.PartitionByClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#partitionByClause}.
	 * @param ctx the parse tree
	 */
	void exitPartitionByClause(SqlFlowParser.PartitionByClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#quantifiers}.
	 * @param ctx the parse tree
	 */
	void enterQuantifiers(SqlFlowParser.QuantifiersContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#quantifiers}.
	 * @param ctx the parse tree
	 */
	void exitQuantifiers(SqlFlowParser.QuantifiersContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#measuresClause}.
	 * @param ctx the parse tree
	 */
	void enterMeasuresClause(SqlFlowParser.MeasuresClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#measuresClause}.
	 * @param ctx the parse tree
	 */
	void exitMeasuresClause(SqlFlowParser.MeasuresClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#patternDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPatternDefinition(SqlFlowParser.PatternDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#patternDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPatternDefinition(SqlFlowParser.PatternDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#patternVariable}.
	 * @param ctx the parse tree
	 */
	void enterPatternVariable(SqlFlowParser.PatternVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#patternVariable}.
	 * @param ctx the parse tree
	 */
	void exitPatternVariable(SqlFlowParser.PatternVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#outputMode}.
	 * @param ctx the parse tree
	 */
	void enterOutputMode(SqlFlowParser.OutputModeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#outputMode}.
	 * @param ctx the parse tree
	 */
	void exitOutputMode(SqlFlowParser.OutputModeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#afterMatchStrategy}.
	 * @param ctx the parse tree
	 */
	void enterAfterMatchStrategy(SqlFlowParser.AfterMatchStrategyContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#afterMatchStrategy}.
	 * @param ctx the parse tree
	 */
	void exitAfterMatchStrategy(SqlFlowParser.AfterMatchStrategyContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#patternVariablesDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPatternVariablesDefinition(SqlFlowParser.PatternVariablesDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#patternVariablesDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPatternVariablesDefinition(SqlFlowParser.PatternVariablesDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#windowFrame}.
	 * @param ctx the parse tree
	 */
	void enterWindowFrame(SqlFlowParser.WindowFrameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#windowFrame}.
	 * @param ctx the parse tree
	 */
	void exitWindowFrame(SqlFlowParser.WindowFrameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#frameBound}.
	 * @param ctx the parse tree
	 */
	void enterFrameBound(SqlFlowParser.FrameBoundContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#frameBound}.
	 * @param ctx the parse tree
	 */
	void exitFrameBound(SqlFlowParser.FrameBoundContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#withinClause}.
	 * @param ctx the parse tree
	 */
	void enterWithinClause(SqlFlowParser.WithinClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#withinClause}.
	 * @param ctx the parse tree
	 */
	void exitWithinClause(SqlFlowParser.WithinClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(SqlFlowParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(SqlFlowParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalNot}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalNot(SqlFlowParser.LogicalNotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalNot}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalNot(SqlFlowParser.LogicalNotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code predicated}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void enterPredicated(SqlFlowParser.PredicatedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code predicated}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void exitPredicated(SqlFlowParser.PredicatedContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exists}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void enterExists(SqlFlowParser.ExistsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exists}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void exitExists(SqlFlowParser.ExistsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalNested}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalNested(SqlFlowParser.LogicalNestedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalNested}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalNested(SqlFlowParser.LogicalNestedContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalBinary}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalBinary(SqlFlowParser.LogicalBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalBinary}
	 * labeled alternative in {@link SqlFlowParser#booleanExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalBinary(SqlFlowParser.LogicalBinaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#predicate}.
	 * @param ctx the parse tree
	 */
	void enterPredicate(SqlFlowParser.PredicateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#predicate}.
	 * @param ctx the parse tree
	 */
	void exitPredicate(SqlFlowParser.PredicateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#likePredicate}.
	 * @param ctx the parse tree
	 */
	void enterLikePredicate(SqlFlowParser.LikePredicateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#likePredicate}.
	 * @param ctx the parse tree
	 */
	void exitLikePredicate(SqlFlowParser.LikePredicateContext ctx);
	/**
	 * Enter a parse tree produced by the {@code valueExpressionDefault}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void enterValueExpressionDefault(SqlFlowParser.ValueExpressionDefaultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code valueExpressionDefault}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void exitValueExpressionDefault(SqlFlowParser.ValueExpressionDefaultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code comparison}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void enterComparison(SqlFlowParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by the {@code comparison}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void exitComparison(SqlFlowParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arithmeticBinary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void enterArithmeticBinary(SqlFlowParser.ArithmeticBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arithmeticBinary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void exitArithmeticBinary(SqlFlowParser.ArithmeticBinaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arithmeticUnary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void enterArithmeticUnary(SqlFlowParser.ArithmeticUnaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arithmeticUnary}
	 * labeled alternative in {@link SqlFlowParser#valueExpression}.
	 * @param ctx the parse tree
	 */
	void exitArithmeticUnary(SqlFlowParser.ArithmeticUnaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionCallExpression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallExpression(SqlFlowParser.FunctionCallExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionCallExpression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallExpression(SqlFlowParser.FunctionCallExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code dereference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterDereference(SqlFlowParser.DereferenceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code dereference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitDereference(SqlFlowParser.DereferenceContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterSimpleCase(SqlFlowParser.SimpleCaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitSimpleCase(SqlFlowParser.SimpleCaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code columnReference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterColumnReference(SqlFlowParser.ColumnReferenceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code columnReference}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitColumnReference(SqlFlowParser.ColumnReferenceContext ctx);
	/**
	 * Enter a parse tree produced by the {@code last}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterLast(SqlFlowParser.LastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code last}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitLast(SqlFlowParser.LastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code star}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterStar(SqlFlowParser.StarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code star}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitStar(SqlFlowParser.StarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code subscript}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterSubscript(SqlFlowParser.SubscriptContext ctx);
	/**
	 * Exit a parse tree produced by the {@code subscript}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitSubscript(SqlFlowParser.SubscriptContext ctx);
	/**
	 * Enter a parse tree produced by the {@code subqueryExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterSubqueryExpression(SqlFlowParser.SubqueryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code subqueryExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitSubqueryExpression(SqlFlowParser.SubqueryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cast}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterCast(SqlFlowParser.CastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cast}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitCast(SqlFlowParser.CastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constantDefault}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterConstantDefault(SqlFlowParser.ConstantDefaultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constantDefault}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitConstantDefault(SqlFlowParser.ConstantDefaultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenthesizedExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterParenthesizedExpression(SqlFlowParser.ParenthesizedExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenthesizedExpression}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitParenthesizedExpression(SqlFlowParser.ParenthesizedExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionCall}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(SqlFlowParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionCall}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(SqlFlowParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code searchedCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterSearchedCase(SqlFlowParser.SearchedCaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code searchedCase}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitSearchedCase(SqlFlowParser.SearchedCaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code position}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPosition(SqlFlowParser.PositionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code position}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPosition(SqlFlowParser.PositionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code first}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterFirst(SqlFlowParser.FirstContext ctx);
	/**
	 * Exit a parse tree produced by the {@code first}
	 * labeled alternative in {@link SqlFlowParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitFirst(SqlFlowParser.FirstContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionNameCreate}.
	 * @param ctx the parse tree
	 */
	void enterFunctionNameCreate(SqlFlowParser.FunctionNameCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionNameCreate}.
	 * @param ctx the parse tree
	 */
	void exitFunctionNameCreate(SqlFlowParser.FunctionNameCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionName}.
	 * @param ctx the parse tree
	 */
	void enterFunctionName(SqlFlowParser.FunctionNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionName}.
	 * @param ctx the parse tree
	 */
	void exitFunctionName(SqlFlowParser.FunctionNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionNameAndParams}.
	 * @param ctx the parse tree
	 */
	void enterFunctionNameAndParams(SqlFlowParser.FunctionNameAndParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionNameAndParams}.
	 * @param ctx the parse tree
	 */
	void exitFunctionNameAndParams(SqlFlowParser.FunctionNameAndParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionNameWithParams}.
	 * @param ctx the parse tree
	 */
	void enterFunctionNameWithParams(SqlFlowParser.FunctionNameWithParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionNameWithParams}.
	 * @param ctx the parse tree
	 */
	void exitFunctionNameWithParams(SqlFlowParser.FunctionNameWithParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#functionParam}.
	 * @param ctx the parse tree
	 */
	void enterFunctionParam(SqlFlowParser.FunctionParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#functionParam}.
	 * @param ctx the parse tree
	 */
	void exitFunctionParam(SqlFlowParser.FunctionParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#dereferenceDefinition}.
	 * @param ctx the parse tree
	 */
	void enterDereferenceDefinition(SqlFlowParser.DereferenceDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#dereferenceDefinition}.
	 * @param ctx the parse tree
	 */
	void exitDereferenceDefinition(SqlFlowParser.DereferenceDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#correlationName}.
	 * @param ctx the parse tree
	 */
	void enterCorrelationName(SqlFlowParser.CorrelationNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#correlationName}.
	 * @param ctx the parse tree
	 */
	void exitCorrelationName(SqlFlowParser.CorrelationNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedName(SqlFlowParser.QualifiedNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedName(SqlFlowParser.QualifiedNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timeIntervalExpression}.
	 * @param ctx the parse tree
	 */
	void enterTimeIntervalExpression(SqlFlowParser.TimeIntervalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timeIntervalExpression}.
	 * @param ctx the parse tree
	 */
	void exitTimeIntervalExpression(SqlFlowParser.TimeIntervalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#errorCapturingMultiUnitsInterval}.
	 * @param ctx the parse tree
	 */
	void enterErrorCapturingMultiUnitsInterval(SqlFlowParser.ErrorCapturingMultiUnitsIntervalContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#errorCapturingMultiUnitsInterval}.
	 * @param ctx the parse tree
	 */
	void exitErrorCapturingMultiUnitsInterval(SqlFlowParser.ErrorCapturingMultiUnitsIntervalContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#multiUnitsInterval}.
	 * @param ctx the parse tree
	 */
	void enterMultiUnitsInterval(SqlFlowParser.MultiUnitsIntervalContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#multiUnitsInterval}.
	 * @param ctx the parse tree
	 */
	void exitMultiUnitsInterval(SqlFlowParser.MultiUnitsIntervalContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#errorCapturingUnitToUnitInterval}.
	 * @param ctx the parse tree
	 */
	void enterErrorCapturingUnitToUnitInterval(SqlFlowParser.ErrorCapturingUnitToUnitIntervalContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#errorCapturingUnitToUnitInterval}.
	 * @param ctx the parse tree
	 */
	void exitErrorCapturingUnitToUnitInterval(SqlFlowParser.ErrorCapturingUnitToUnitIntervalContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#unitToUnitInterval}.
	 * @param ctx the parse tree
	 */
	void enterUnitToUnitInterval(SqlFlowParser.UnitToUnitIntervalContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#unitToUnitInterval}.
	 * @param ctx the parse tree
	 */
	void exitUnitToUnitInterval(SqlFlowParser.UnitToUnitIntervalContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#intervalValue}.
	 * @param ctx the parse tree
	 */
	void enterIntervalValue(SqlFlowParser.IntervalValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#intervalValue}.
	 * @param ctx the parse tree
	 */
	void exitIntervalValue(SqlFlowParser.IntervalValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tableAlias}.
	 * @param ctx the parse tree
	 */
	void enterTableAlias(SqlFlowParser.TableAliasContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tableAlias}.
	 * @param ctx the parse tree
	 */
	void exitTableAlias(SqlFlowParser.TableAliasContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#errorCapturingIdentifier}.
	 * @param ctx the parse tree
	 */
	void enterErrorCapturingIdentifier(SqlFlowParser.ErrorCapturingIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#errorCapturingIdentifier}.
	 * @param ctx the parse tree
	 */
	void exitErrorCapturingIdentifier(SqlFlowParser.ErrorCapturingIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code errorIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 */
	void enterErrorIdent(SqlFlowParser.ErrorIdentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code errorIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 */
	void exitErrorIdent(SqlFlowParser.ErrorIdentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code realIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 */
	void enterRealIdent(SqlFlowParser.RealIdentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code realIdent}
	 * labeled alternative in {@link SqlFlowParser#errorCapturingIdentifierExtra}.
	 * @param ctx the parse tree
	 */
	void exitRealIdent(SqlFlowParser.RealIdentContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierList(SqlFlowParser.IdentifierListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierList(SqlFlowParser.IdentifierListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#identifierSeq}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierSeq(SqlFlowParser.IdentifierSeqContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#identifierSeq}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierSeq(SqlFlowParser.IdentifierSeqContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unquotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterUnquotedIdentifierAlternative(SqlFlowParser.UnquotedIdentifierAlternativeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unquotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitUnquotedIdentifierAlternative(SqlFlowParser.UnquotedIdentifierAlternativeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code quotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterQuotedIdentifierAlternative(SqlFlowParser.QuotedIdentifierAlternativeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code quotedIdentifierAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitQuotedIdentifierAlternative(SqlFlowParser.QuotedIdentifierAlternativeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code nonReservedKeywordsAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterNonReservedKeywordsAlternative(SqlFlowParser.NonReservedKeywordsAlternativeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code nonReservedKeywordsAlternative}
	 * labeled alternative in {@link SqlFlowParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitNonReservedKeywordsAlternative(SqlFlowParser.NonReservedKeywordsAlternativeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#unquotedIdentifier}.
	 * @param ctx the parse tree
	 */
	void enterUnquotedIdentifier(SqlFlowParser.UnquotedIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#unquotedIdentifier}.
	 * @param ctx the parse tree
	 */
	void exitUnquotedIdentifier(SqlFlowParser.UnquotedIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#quotedIdentifier}.
	 * @param ctx the parse tree
	 */
	void enterQuotedIdentifier(SqlFlowParser.QuotedIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#quotedIdentifier}.
	 * @param ctx the parse tree
	 */
	void exitQuotedIdentifier(SqlFlowParser.QuotedIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#whenClause}.
	 * @param ctx the parse tree
	 */
	void enterWhenClause(SqlFlowParser.WhenClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#whenClause}.
	 * @param ctx the parse tree
	 */
	void exitWhenClause(SqlFlowParser.WhenClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#catalogPath}.
	 * @param ctx the parse tree
	 */
	void enterCatalogPath(SqlFlowParser.CatalogPathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#catalogPath}.
	 * @param ctx the parse tree
	 */
	void exitCatalogPath(SqlFlowParser.CatalogPathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#catalogPathCreate}.
	 * @param ctx the parse tree
	 */
	void enterCatalogPathCreate(SqlFlowParser.CatalogPathCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#catalogPathCreate}.
	 * @param ctx the parse tree
	 */
	void exitCatalogPathCreate(SqlFlowParser.CatalogPathCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#databasePath}.
	 * @param ctx the parse tree
	 */
	void enterDatabasePath(SqlFlowParser.DatabasePathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#databasePath}.
	 * @param ctx the parse tree
	 */
	void exitDatabasePath(SqlFlowParser.DatabasePathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#databasePathCreate}.
	 * @param ctx the parse tree
	 */
	void enterDatabasePathCreate(SqlFlowParser.DatabasePathCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#databasePathCreate}.
	 * @param ctx the parse tree
	 */
	void exitDatabasePathCreate(SqlFlowParser.DatabasePathCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePathCreate}.
	 * @param ctx the parse tree
	 */
	void enterTablePathCreate(SqlFlowParser.TablePathCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePathCreate}.
	 * @param ctx the parse tree
	 */
	void exitTablePathCreate(SqlFlowParser.TablePathCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePath}.
	 * @param ctx the parse tree
	 */
	void enterTablePath(SqlFlowParser.TablePathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePath}.
	 * @param ctx the parse tree
	 */
	void exitTablePath(SqlFlowParser.TablePathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#viewPath}.
	 * @param ctx the parse tree
	 */
	void enterViewPath(SqlFlowParser.ViewPathContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#viewPath}.
	 * @param ctx the parse tree
	 */
	void exitViewPath(SqlFlowParser.ViewPathContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#viewPathCreate}.
	 * @param ctx the parse tree
	 */
	void enterViewPathCreate(SqlFlowParser.ViewPathCreateContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#viewPathCreate}.
	 * @param ctx the parse tree
	 */
	void exitViewPathCreate(SqlFlowParser.ViewPathCreateContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#uid}.
	 * @param ctx the parse tree
	 */
	void enterUid(SqlFlowParser.UidContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#uid}.
	 * @param ctx the parse tree
	 */
	void exitUid(SqlFlowParser.UidContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#withOption}.
	 * @param ctx the parse tree
	 */
	void enterWithOption(SqlFlowParser.WithOptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#withOption}.
	 * @param ctx the parse tree
	 */
	void exitWithOption(SqlFlowParser.WithOptionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#ifNotExists}.
	 * @param ctx the parse tree
	 */
	void enterIfNotExists(SqlFlowParser.IfNotExistsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#ifNotExists}.
	 * @param ctx the parse tree
	 */
	void exitIfNotExists(SqlFlowParser.IfNotExistsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#ifExists}.
	 * @param ctx the parse tree
	 */
	void enterIfExists(SqlFlowParser.IfExistsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#ifExists}.
	 * @param ctx the parse tree
	 */
	void exitIfExists(SqlFlowParser.IfExistsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePropertyList}.
	 * @param ctx the parse tree
	 */
	void enterTablePropertyList(SqlFlowParser.TablePropertyListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePropertyList}.
	 * @param ctx the parse tree
	 */
	void exitTablePropertyList(SqlFlowParser.TablePropertyListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tableProperty}.
	 * @param ctx the parse tree
	 */
	void enterTableProperty(SqlFlowParser.TablePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tableProperty}.
	 * @param ctx the parse tree
	 */
	void exitTableProperty(SqlFlowParser.TablePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePropertyKey}.
	 * @param ctx the parse tree
	 */
	void enterTablePropertyKey(SqlFlowParser.TablePropertyKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePropertyKey}.
	 * @param ctx the parse tree
	 */
	void exitTablePropertyKey(SqlFlowParser.TablePropertyKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#tablePropertyValue}.
	 * @param ctx the parse tree
	 */
	void enterTablePropertyValue(SqlFlowParser.TablePropertyValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#tablePropertyValue}.
	 * @param ctx the parse tree
	 */
	void exitTablePropertyValue(SqlFlowParser.TablePropertyValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#logicalOperator}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOperator(SqlFlowParser.LogicalOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#logicalOperator}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOperator(SqlFlowParser.LogicalOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#comparisonOperator}.
	 * @param ctx the parse tree
	 */
	void enterComparisonOperator(SqlFlowParser.ComparisonOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#comparisonOperator}.
	 * @param ctx the parse tree
	 */
	void exitComparisonOperator(SqlFlowParser.ComparisonOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#bitOperator}.
	 * @param ctx the parse tree
	 */
	void enterBitOperator(SqlFlowParser.BitOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#bitOperator}.
	 * @param ctx the parse tree
	 */
	void exitBitOperator(SqlFlowParser.BitOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#mathOperator}.
	 * @param ctx the parse tree
	 */
	void enterMathOperator(SqlFlowParser.MathOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#mathOperator}.
	 * @param ctx the parse tree
	 */
	void exitMathOperator(SqlFlowParser.MathOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#unaryOperator}.
	 * @param ctx the parse tree
	 */
	void enterUnaryOperator(SqlFlowParser.UnaryOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#unaryOperator}.
	 * @param ctx the parse tree
	 */
	void exitUnaryOperator(SqlFlowParser.UnaryOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#constant}.
	 * @param ctx the parse tree
	 */
	void enterConstant(SqlFlowParser.ConstantContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#constant}.
	 * @param ctx the parse tree
	 */
	void exitConstant(SqlFlowParser.ConstantContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timePointLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTimePointLiteral(SqlFlowParser.TimePointLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timePointLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTimePointLiteral(SqlFlowParser.TimePointLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteral(SqlFlowParser.StringLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteral(SqlFlowParser.StringLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#decimalLiteral}.
	 * @param ctx the parse tree
	 */
	void enterDecimalLiteral(SqlFlowParser.DecimalLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#decimalLiteral}.
	 * @param ctx the parse tree
	 */
	void exitDecimalLiteral(SqlFlowParser.DecimalLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#booleanLiteral}.
	 * @param ctx the parse tree
	 */
	void enterBooleanLiteral(SqlFlowParser.BooleanLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#booleanLiteral}.
	 * @param ctx the parse tree
	 */
	void exitBooleanLiteral(SqlFlowParser.BooleanLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#setQuantifier}.
	 * @param ctx the parse tree
	 */
	void enterSetQuantifier(SqlFlowParser.SetQuantifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#setQuantifier}.
	 * @param ctx the parse tree
	 */
	void exitSetQuantifier(SqlFlowParser.SetQuantifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timePointUnit}.
	 * @param ctx the parse tree
	 */
	void enterTimePointUnit(SqlFlowParser.TimePointUnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timePointUnit}.
	 * @param ctx the parse tree
	 */
	void exitTimePointUnit(SqlFlowParser.TimePointUnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#timeIntervalUnit}.
	 * @param ctx the parse tree
	 */
	void enterTimeIntervalUnit(SqlFlowParser.TimeIntervalUnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#timeIntervalUnit}.
	 * @param ctx the parse tree
	 */
	void exitTimeIntervalUnit(SqlFlowParser.TimeIntervalUnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncParam}.
	 * @param ctx the parse tree
	 */
	void enterReservedKeywordsUsedAsFuncParam(SqlFlowParser.ReservedKeywordsUsedAsFuncParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncParam}.
	 * @param ctx the parse tree
	 */
	void exitReservedKeywordsUsedAsFuncParam(SqlFlowParser.ReservedKeywordsUsedAsFuncParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#reservedKeywordsNoParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void enterReservedKeywordsNoParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsNoParamsUsedAsFuncNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#reservedKeywordsNoParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void exitReservedKeywordsNoParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsNoParamsUsedAsFuncNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#reservedKeywordsFollowParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void enterReservedKeywordsFollowParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsFollowParamsUsedAsFuncNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#reservedKeywordsFollowParamsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void exitReservedKeywordsFollowParamsUsedAsFuncName(SqlFlowParser.ReservedKeywordsFollowParamsUsedAsFuncNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void enterReservedKeywordsUsedAsFuncName(SqlFlowParser.ReservedKeywordsUsedAsFuncNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#reservedKeywordsUsedAsFuncName}.
	 * @param ctx the parse tree
	 */
	void exitReservedKeywordsUsedAsFuncName(SqlFlowParser.ReservedKeywordsUsedAsFuncNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlFlowParser#nonReservedKeywords}.
	 * @param ctx the parse tree
	 */
	void enterNonReservedKeywords(SqlFlowParser.NonReservedKeywordsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlFlowParser#nonReservedKeywords}.
	 * @param ctx the parse tree
	 */
	void exitNonReservedKeywords(SqlFlowParser.NonReservedKeywordsContext ctx);
}