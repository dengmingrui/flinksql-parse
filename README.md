# Flink SQL Lineage Parser

一个基于 ANTLR4 的 Flink SQL 血缘解析工具，用于提取和分析 Flink SQL 语句中的表级和列级数据血缘关系。

## 项目概述

本项目旨在为 Apache Flink SQL 提供完整的数据血缘分析能力。通过解析 Flink SQL 语句，自动识别源表与目标表之间的依赖关系，并深入到字段级别追踪数据流转路径，帮助用户理解数据流向、进行影响分析和数据治理。

## 核心功能

- **表级血缘分析** - 识别 SQL 中涉及的数据表依赖关系
- **列级血缘分析** - 跟踪字段间的数据流转和转换关系
- **Flink SQL 全语法支持** - 完整支持 Flink SQL DDL、DML 语句
- **复杂表达式解析** - 支持函数调用、计算字段等复杂场景
- **多语句批处理** - 支持同时分析多个 SQL 语句

## 项目架构

```
src/main/java/com/startdt/simba/flinksql/lineage/
├── analyzer/           # 核心分析引擎
├── model/              # 数据模型定义
├── parser/             # ANTLR 生成的解析器
└── utils/              # 工具类
```


### 核心组件

#### 解析器层
- [SqlFlowParser](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/parser/SqlFlowParser.java#L15-L18497) - 主解析器，由 ANTLR 根据语法文件生成
- [SqlFlowLexer](file:///～/projects/gitlab/parse/flinksql-parse/gen/SqlFlowLexer.java#L10-L4078) - 词法分析器，负责词法标记化
- [SqlFlowParserVisitor](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/parser/SqlFlowParserVisitor.java#L13-L1346) - 访问者接口，用于遍历语法树

#### 分析引擎层
- [SqlParser](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/analyzer/SqlParser.java#L15-L111) - SQL 解析入口，封装了解析逻辑
- [TableLineageManager](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/analyzer/TableLineageManager.java#L6-L122) - 表血缘管理器，协调整个分析过程
- [TableLineageVisitor](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/analyzer/TableLineageVisitor.java#L12-L1486) - 表血缘访问者，实现具体的血缘提取逻辑

#### 数据模型层
- [LineageResult](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/LineageResult.java#L5-L65) - 血缘分析结果容器
- [TableLineage](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/TableLineage.java#L4-L230) - 表级血缘信息
- [ColumnLineage](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/ColumnLineage.java#L7-L75) - 列级血缘信息
- [ColumnRef](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/ColumnRef.java#L4-L75) - 列引用信息

## 支持的 SQL 语句类型

### DDL 语句
- CREATE TABLE / VIEW / DATABASE / FUNCTION / CATALOG
- ALTER TABLE / VIEW / DATABASE / FUNCTION
- DROP TABLE / VIEW / DATABASE / FUNCTION / CATALOG

### DML 语句
- INSERT INTO / INSERT OVERWRITE
- SELECT 查询（包括复杂查询如 JOIN、子查询、窗口函数等）

### 其他语句
- DESCRIBE / EXPLAIN / USE / SHOW 等辅助语句

## 使用方法

### 基本用法

```java
// 创建 SQL 解析器实例
SqlParser sqlParser = new SqlParser();

// 解析单条 SQL 语句
String sql = "INSERT INTO target_table SELECT a, b FROM source_table";
LineageResult result = sqlParser.parse(sql);

// 获取表级血缘
List<TableLineage> tableLineages = result.getTableLineages();

// 获取列级血缘
List<ColumnLineage> columnLineages = result.getColumnLineages();
```


### 批量处理

```java
// 解析多条 SQL 语句
String multiSql = "CREATE TABLE t1(...); INSERT INTO t2 SELECT * FROM t1;";
LineageResult result = sqlParser.parse(multiSql);
```


## 数据模型详解

### LineageResult
血缘分析结果的顶层容器，包含所有表级和列级血缘信息。

### TableLineage
表示表之间的血缘关系：
- [sourceTables](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/TableLineage.java#L6-L6) - 源表集合
- [targetTable](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/TableLineage.java#L5-L5) - 目标表
- `operationType` - 操作类型（INSERT、CREATE等）

### ColumnLineage
表示列之间的血缘关系：
- [targetColumn](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/ColumnLineage.java#L8-L8) - 目标列
- `sourceColumns` - 源列集合
- [expression](file:///～/projects/gitlab/parse/starrocks-parse-3.2/src/main/java/com/startdt/simba/parse/starrocks32/event/StarrocksRule.java#L106-L106) - 转换表达式
- [tableName](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/model/ColumnRef.java#L7-L7) - 所属表名

## 技术特点

### 1. 基于 ANTLR4 的精确解析
采用 ANTLR4 语法解析器，确保对 Flink SQL 语法的精确识别和处理。

### 2. 访问者模式设计
使用访问者模式遍历语法树，便于扩展新的分析逻辑和处理规则。

### 3. 血缘关系追踪
通过符号表和作用域管理，准确追踪字段在不同表间的流转关系。

### 4. 表达式解析
支持复杂表达式的解析，包括函数调用、算术运算、条件表达式等。

## 测试覆盖

项目包含完善的单元测试：

- [TableLineageTest](file:///～/projects/gitlab/parse/flinksql-parse/src/test/java/TableLineageTest.java#L13-L621) - 表级血缘测试用例
- [ColumnLineageTest](file:///～/projects/gitlab/parse/flinksql-parse/src/test/java/ColumnLineageTest.java#L16-L566) - 列级血缘测试用例
- [FlinkSqlLineageTest](file:///～/projects/gitlab/parse/flinksql-parse/src/test/java/FlinkSqlLineageTest.java#L14-L520) - 综合功能测试

运行测试：
```bash
mvn test
```


## 构建与部署

### 环境要求
- Java 8+
- Maven 3.6+

### 构建项目
```bash
mvn clean compile
```


### 运行测试
```bash
mvn test
```


## 应用场景

### 数据治理
帮助企业梳理数据资产间的依赖关系，建立完整的数据地图。

### 影响分析
分析表结构变更对下游数据的影响范围，降低变更风险。

### 数据质量追踪
追踪数据质量问题的传播路径，快速定位问题根源。

### ETL 流程优化
通过血缘关系分析，优化数据处理流程设计。

## 扩展性说明

### 自定义语法支持
可通过修改 [SqlFlowParser.g4](file:///～/projects/gitlab/parse/flinksql-parse/src/main/antlr4/SqlFlowParser.g4) 语法文件扩展对新语法的支持。

### 业务定制开发
可继承 [TableLineageVisitor](file:///～/projects/gitlab/parse/flinksql-parse/src/main/java/com/startdt/simba/flinksql/lineage/analyzer/TableLineageVisitor.java#L12-L1486) 实现特定业务场景的血缘分析逻辑。

### 集成方案
支持作为独立服务或嵌入到数据治理平台中使用。

## 注意事项

1. 本项目专注于 Flink SQL 语法解析，对其他 SQL 方言支持有限
2. 复杂 UDF 函数和自定义表达式可能需要额外适配
3. 建议根据实际业务场景调整血缘分析的粒度和深度
4. 对于超大 SQL 语句，建议分批处理以保证性能

## 未来规划

- 支持更多 Flink SQL 特性
- 增强对复杂表达式的处理能力
- 提供 RESTful API 接口
- 集成图形化血缘展示功能