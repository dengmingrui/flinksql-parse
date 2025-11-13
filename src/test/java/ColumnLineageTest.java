
import com.chuncui.parse.flinksql.lineage.analyzer.SchemaManager;
import com.chuncui.parse.flinksql.lineage.analyzer.SqlParser;
import com.chuncui.parse.flinksql.lineage.model.ColumnLineage;
import com.chuncui.parse.flinksql.lineage.model.ColumnReference;
import com.chuncui.parse.flinksql.lineage.model.LineageResult;
import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class ColumnLineageTest {

    private SqlParser parser;

    @Before
    public void setUp() {
        parser = new SqlParser("dmr", "test");

        // 注册测试表结构
        registerTestTableSchemas();

        // 验证表结构是否注册成功
        System.out.println("=== 检查表结构注册 ===");
        System.out.println("users表是否有结构: " + hasTableSchema("users"));
        System.out.println("users表字段: " + getTableColumnNames("users"));
        System.out.println("=== 表结构检查完成 ===\n");
    }

    // 在 SqlParser 中添加这些方法
    public boolean hasTableSchema(String tableName) {
        // 这个方法需要你在 SqlParser 中实现
        // 或者通过访问者来检查
        return true; // 临时返回 true
    }

    public List<String> getTableColumnNames(String tableName) {
        // 这个方法需要你在 SqlParser 中实现
        return Arrays.asList("id", "name", "email", "age", "created_at");
    }

    @Test
    public void testWorkingSQLFirst() {
        System.out.println("=== 测试能工作的 SQL ===");

        // INSERT 语句能工作，先测试它
        String sql = "INSERT INTO user_table SELECT id, name, email FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("INSERT 语句应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        System.out.println("目标表: " + lineage.getTargetTable());
        System.out.println("SQL类型: " + lineage.getSqlType());
        System.out.println("源表: " + lineage.getSourceTables());
        System.out.println("字段血缘数量: " + lineage.getColumnLineages().size());

        // 检查为什么字段血缘为0
        if (lineage.getColumnLineages().isEmpty()) {
            System.out.println("警告: 字段血缘为0");
            System.out.println("可能的原因:");
            System.out.println("1. visitProjectItemDefinition 没有被调用");
            System.out.println("2. 字段提取逻辑有问题");
            System.out.println("3. 表结构没有正确传递给访问者");
        }

        System.out.println("=== 测试完成 ===\n");
    }


    private void registerTestTableSchemas() {
        // 用户表结构
        parser.registerTableSchema("users", Arrays.asList(
                new TableLineage.ColumnInfo("id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("name", "VARCHAR(100)", "用户名"),
                new TableLineage.ColumnInfo("email", "VARCHAR(200)", "邮箱"),
                new TableLineage.ColumnInfo("age", "INT", "年龄"),
                new TableLineage.ColumnInfo("created_at", "TIMESTAMP", "创建时间")
        ));

        // 订单表结构
        parser.registerTableSchema("orders", Arrays.asList(
                new TableLineage.ColumnInfo("order_id", "BIGINT", "订单ID"),
                new TableLineage.ColumnInfo("user_id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("amount", "DECIMAL(10,2)", "订单金额"),
                new TableLineage.ColumnInfo("status", "VARCHAR(20)", "订单状态"),
                new TableLineage.ColumnInfo("order_date", "DATE", "订单日期")
        ));

        // 产品表结构
        parser.registerTableSchema("products", Arrays.asList(
                new TableLineage.ColumnInfo("product_id", "BIGINT", "产品ID"),
                new TableLineage.ColumnInfo("product_name", "VARCHAR(200)", "产品名称"),
                new TableLineage.ColumnInfo("price", "DECIMAL(8,2)", "价格"),
                new TableLineage.ColumnInfo("category", "VARCHAR(50)", "分类")
        ));
    }

    @Test
    public void testSelectColumnLineage() {
        System.out.println("=== 专门测试 SELECT 语句的字段血缘 ===");

        String sql = "SELECT id, name as user_name, email FROM users";

        // 先检查解析前的状态
        System.out.println("DIAGNOSE: 解析前检查:");
        System.out.println("DIAGNOSE: SQL: " + sql);

        LineageResult result = parser.parse(sql);
        assertTrue("SELECT 语句应该解析成功", result.isSuccess());

        if (!result.getTableLineages().isEmpty()) {
            TableLineage lineage = result.getTableLineages().get(0);
            System.out.println("DIAGNOSE: 解析结果:");
            System.out.println("DIAGNOSE: SQL类型: " + lineage.getSqlType());
            System.out.println("DIAGNOSE: 源表: " + lineage.getSourceTables());

            Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
            System.out.println("DIAGNOSE: 字段血缘数量: " + columnLineages.size());

            // 详细分析每个字段的血缘
            for (Map.Entry<String, ColumnLineage> entry : columnLineages.entrySet()) {
                System.out.println("DIAGNOSE: 分析字段 '" + entry.getKey() + "':");
                ColumnLineage colLineage = entry.getValue();
                for (ColumnReference source : colLineage.getSources()) {
                    String tableName = source.getTableName();
                    String columnName = source.getColumnName();
                    System.out.println("DIAGNOSE:   表名: " + (tableName != null ? tableName : "NULL"));
                    System.out.println("DIAGNOSE:   列名: " + columnName);
                }
            }

        } else {
            System.out.println("DIAGNOSE: 警告: 没有生成表血缘信息");
        }

        System.out.println("=== SELECT 测试完成 ===\n");
    }


    @Test
    public void testStarExpression() {
        System.out.println("=== 重新测试星号表达式 ===");
        String sql = "SELECT * FROM users";

        // 检查 SchemaManager 实例一致性
        System.out.println("DIAGNOSE: === 测试中的 SchemaManager 检查 ===");
        SchemaManager testSchemaManager = parser.getSchemaManager();
        System.out.println("DIAGNOSE: 测试中的 schemaManager: " + testSchemaManager);
        System.out.println("DIAGNOSE: 表结构检查 - dmr.test.users: " + testSchemaManager.hasTableSchema("dmr.test.users"));

        LineageResult result = parser.parse(sql);

        System.out.println("解析结果: " + (result.isSuccess() ? "成功" : "失败"));
        System.out.println("表血缘数量: " + (result.getTableLineages() != null ? result.getTableLineages().size() : 0));

        if (result.getTableLineages() != null && !result.getTableLineages().isEmpty()) {
            TableLineage lineage = result.getTableLineages().get(0);
            System.out.println("目标表: " + lineage.getTargetTable());
            System.out.println("SQL类型: " + lineage.getSqlType());
            System.out.println("源表: " + lineage.getSourceTables());

            Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
            System.out.println("字段血缘数量: " + (columnLineages != null ? columnLineages.size() : 0));

            if (columnLineages != null && !columnLineages.isEmpty()) {
                for (Map.Entry<String, ColumnLineage> entry : columnLineages.entrySet()) {
                    System.out.println("字段 '" + entry.getKey() + "' 的血缘:");
                    ColumnLineage colLineage = entry.getValue();
                    for (ColumnReference source : colLineage.getSources()) {
                        System.out.println("  <- " + source.getTableName() + "." + source.getColumnName());
                    }
                }
                assertTrue("应该有字段血缘", columnLineages.size() > 0);
            } else {
                System.out.println("错误: 没有字段血缘信息！");
                fail("SELECT * 应该生成字段血缘信息");
            }
        } else {
            System.out.println("错误: 没有表血缘信息！");
            fail("应该解析出表血缘信息");
        }
    }

    @Test
    public void testDebugColumnExtraction() {
        System.out.println("=== 调试字段提取过程 ===");

        // 使用最简单的 SQL 来调试
        String sql = "SELECT id FROM users";

        LineageResult result = parser.parse(sql);
        System.out.println("解析成功: " + result.isSuccess());

        if (result.isSuccess()) {
            System.out.println("表血缘数量: " + result.getTableLineages().size());

            for (TableLineage lineage : result.getTableLineages()) {
                System.out.println("表血缘: " + lineage);
                System.out.println("字段血缘: " + lineage.getColumnLineages());

                // 检查是否有访问者处理了 SELECT 项
                if (lineage.getColumnLineages().isEmpty()) {
                    System.out.println("警告: 没有提取到字段血缘");
                    System.out.println("可能的原因:");
                    System.out.println("1. visitProjectItemDefinition 方法没有被调用");
                    System.out.println("2. 字段提取逻辑有问题");
                    System.out.println("3. 当前SQL类型不支持字段血缘提取");
                }
            }
        }

        System.out.println("=== 调试完成 ===\n");
    }

    @Test
    public void testSimpleColumnMapping() {
        System.out.println("=== 测试用例1: 简单字段映射 ===");

        // 使用 SELECT 语句测试字段血缘
        String sql = "SELECT id, name, email FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("SELECT 语句应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        System.out.println("SQL类型: " + lineage.getSqlType());
        System.out.println("源表: " + lineage.getSourceTables());

        // 验证字段血缘
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        System.out.println("字段血缘数量: " + columnLineages.size());

        // 验证 id 字段血缘
        ColumnLineage idLineage = columnLineages.get("id");
        assertNotNull("id字段应该有血缘", idLineage);
        assertEquals("id字段目标名", "id", idLineage.getTargetColumn());
        assertEquals("id字段源数量", 1, idLineage.getSources().size());
        ColumnReference idSource = idLineage.getSources().iterator().next();
        assertEquals("id源表", "dmr.test.users", idSource.getTableName());
        assertEquals("id源字段", "id", idSource.getColumnName());
        System.out.println("id字段血缘: " + idLineage);

        // 验证其他字段...
        System.out.println("=== 测试用例1完成 ===\n");
    }

    private void verifyColumnLineages(TableLineage lineage) {
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        for (Map.Entry<String, ColumnLineage> entry : columnLineages.entrySet()) {
            String targetColumn = entry.getKey();
            ColumnLineage colLineage = entry.getValue();

            System.out.println("字段 " + targetColumn + " 的血缘: " + colLineage);

            for (ColumnReference source : colLineage.getSources()) {
                System.out.println("  <- 来源: " + source.getTableName() + "." + source.getColumnName());
            }
        }
    }

    @Test
    public void testColumnAlias() {
        System.out.println("=== 测试用例2: 字段别名 ===");
        String sql = "CREATE TABLE user_profile " +
                "WITH ('connector' = 'jdbc') " +  // 添加 WITH 子句
                "AS SELECT id as user_id, name as user_name, UPPER(email) as email_upper FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("SQL解析应该成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        System.out.println("目标表: " + lineage.getTargetTable());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        System.out.println("字段血缘数量: " + columnLineages.size());

        // 验证 user_id 字段血缘（别名）
        ColumnLineage userIdLineage = columnLineages.get("user_id");
        assertNotNull("user_id字段应该有血缘", userIdLineage);
        assertEquals("user_id字段源数量", 1, userIdLineage.getSources().size());
        ColumnReference userIdSource = userIdLineage.getSources().iterator().next();
        assertEquals("user_id源字段", "id", userIdSource.getColumnName());
        System.out.println("user_id字段血缘: " + userIdLineage);

        // 验证 user_name 字段血缘（别名）
        ColumnLineage userNameLineage = columnLineages.get("user_name");
        assertNotNull("user_name字段应该有血缘", userNameLineage);
        assertEquals("user_name字段源数量", 1, userNameLineage.getSources().size());
        ColumnReference userNameSource = userNameLineage.getSources().iterator().next();
        assertEquals("user_name源字段", "name", userNameSource.getColumnName());
        System.out.println("user_name字段血缘: " + userNameLineage);

        // 验证 email_upper 字段血缘（表达式别名）
        ColumnLineage emailUpperLineage = columnLineages.get("email_upper");
        assertNotNull("email_upper字段应该有血缘", emailUpperLineage);
        assertEquals("email_upper字段源数量", 1, emailUpperLineage.getSources().size());
        ColumnReference emailUpperSource = emailUpperLineage.getSources().iterator().next();
        assertEquals("email_upper源字段", "email", emailUpperSource.getColumnName());
        System.out.println("email_upper字段血缘: " + emailUpperLineage);

        System.out.println("=== 测试用例2完成 ===\n");
    }

    @Test
    public void testExpressionColumns() {
        System.out.println("=== 测试用例3: 表达式字段 ===");
        String sql = "CREATE TABLE user_stats " +
                "WITH ('connector' = 'jdbc') " +  // 添加 WITH 子句
                "AS SELECT id, age, age + 1 as next_age, age * 2 as double_age FROM users";
        LineageResult result = parser.parse(sql);
        assertTrue("SQL解析应该成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        // 验证 next_age 字段血缘（表达式）
        ColumnLineage nextAgeLineage = columnLineages.get("next_age");
        assertNotNull("next_age字段应该有血缘", nextAgeLineage);
        assertEquals("next_age字段源数量", 1, nextAgeLineage.getSources().size());
        ColumnReference nextAgeSource = nextAgeLineage.getSources().iterator().next();
        assertEquals("next_age源字段", "age", nextAgeSource.getColumnName());
        System.out.println("next_age字段血缘: " + nextAgeLineage);

        // 验证 double_age 字段血缘（表达式）
        ColumnLineage doubleAgeLineage = columnLineages.get("double_age");
        assertNotNull("double_age字段应该有血缘", doubleAgeLineage);
        assertEquals("double_age字段源数量", 1, doubleAgeLineage.getSources().size());
        ColumnReference doubleAgeSource = doubleAgeLineage.getSources().iterator().next();
        assertEquals("double_age源字段", "age", doubleAgeSource.getColumnName());
        System.out.println("double_age字段血缘: " + doubleAgeLineage);

        System.out.println("=== 测试用例3完成 ===\n");
    }

    @Test
    public void testMultiTableJoin() {
        System.out.println("=== 测试用例5: 多表JOIN ===");
        String sql = "CREATE TABLE user_orders " +
                "WITH ('connector' = 'jdbc') " +  // 添加 WITH 子句
                "AS SELECT u.id as user_id, u.name, o.order_id, o.amount " +
                "FROM users u JOIN orders o ON u.id = o.user_id";
        LineageResult result = parser.parse(sql);
        assertTrue("SQL解析应该成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        System.out.println("源表: " + lineage.getSourceTables());
        assertEquals("应该有两个源表", 2, lineage.getSourceTables().size());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        // 验证来自users表的字段
        ColumnLineage userIdLineage = columnLineages.get("user_id");
        assertNotNull("user_id字段应该有血缘", userIdLineage);
        ColumnReference userIdSource = userIdLineage.getSources().iterator().next();
        assertEquals("user_id源表", "dmr.test.users", userIdSource.getTableName());
        assertEquals("user_id源字段", "id", userIdSource.getColumnName());
        System.out.println("user_id字段血缘: " + userIdLineage);

        ColumnLineage nameLineage = columnLineages.get("name");
        assertNotNull("name字段应该有血缘", nameLineage);
        ColumnReference nameSource = nameLineage.getSources().iterator().next();
        assertEquals("name源表", "dmr.test.users", nameSource.getTableName());
        assertEquals("name源字段", "name", nameSource.getColumnName());
        System.out.println("name字段血缘: " + nameLineage);

        // 验证来自orders表的字段
        ColumnLineage orderIdLineage = columnLineages.get("order_id");
        assertNotNull("order_id字段应该有血缘", orderIdLineage);
        ColumnReference orderIdSource = orderIdLineage.getSources().iterator().next();
        assertEquals("order_id源表", "dmr.test.orders", orderIdSource.getTableName());
        assertEquals("order_id源字段", "order_id", orderIdSource.getColumnName());
        System.out.println("order_id字段血缘: " + orderIdLineage);

        ColumnLineage amountLineage = columnLineages.get("amount");
        assertNotNull("amount字段应该有血缘", amountLineage);
        ColumnReference amountSource = amountLineage.getSources().iterator().next();
        assertEquals("amount源表", "dmr.test.orders", amountSource.getTableName());
        assertEquals("amount源字段", "amount", amountSource.getColumnName());
        System.out.println("amount字段血缘: " + amountLineage);

        System.out.println("=== 测试用例5完成 ===\n");
    }

    @Test
    public void testComplexExpressions() {
        System.out.println("=== 测试用例6: 支持的表达式 ===");
        String sql = "CREATE TABLE user_analysis " +
                "WITH ('connector' = 'jdbc') " +
                "AS SELECT " +
                "  id, " +
                "  UPPER(name) as upper_name, " +  // 使用支持的 UPPER 函数
                "  age + 1 as next_age, " +        // 算术表达式
                "  YEAR(created_at) as created_year " +  // 使用支持的 YEAR 函数
                "FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("SQL解析应该成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

// 验证 UPPER 表达式中的字段引用
        ColumnLineage upperNameLineage = columnLineages.get("upper_name");
        assertNotNull("upper_name字段应该有血缘", upperNameLineage);
        boolean hasNameReference = upperNameLineage.getSources().stream()
                .anyMatch(ref -> "name".equals(ref.getColumnName()));
        assertTrue("UPPER表达式应该包含name字段引用", hasNameReference);
        System.out.println("upper_name字段血缘: " + upperNameLineage);

// 验证算术表达式中的字段引用
        ColumnLineage nextAgeLineage = columnLineages.get("next_age");
        assertNotNull("next_age字段应该有血缘", nextAgeLineage);
        boolean hasAgeReference = nextAgeLineage.getSources().stream()
                .anyMatch(ref -> "age".equals(ref.getColumnName()));
        assertTrue("算术表达式应该包含age字段引用", hasAgeReference);
        System.out.println("next_age字段血缘: " + nextAgeLineage);

// 验证 YEAR 函数中的字段引用
        ColumnLineage createdYearLineage = columnLineages.get("created_year");
        assertNotNull("created_year字段应该有血缘", createdYearLineage);
        boolean hasCreatedAtReference = createdYearLineage.getSources().stream()
                .anyMatch(ref -> "created_at".equals(ref.getColumnName()));
        assertTrue("YEAR函数应该包含created_at字段引用", hasCreatedAtReference);
        System.out.println("created_year字段血缘: " + createdYearLineage);

        System.out.println("=== 测试用例6完成 ===\n");
    }

    @Test
    public void testInsertStatement() {
        System.out.println("=== 测试用例7: INSERT语句 ===");

        // 使用 INSERT 语句测试
        String sql = "INSERT INTO user_backup  SELECT id, name, email FROM users as b";

        LineageResult result = parser.parse(sql);
        assertTrue("INSERT 语句应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        System.out.println("目标表: " + lineage.getTargetTable());
        System.out.println("SQL类型: " + lineage.getSqlType());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        System.out.println("字段血缘数量: " + columnLineages.size());

        // 验证INSERT语句的字段映射
        assertNotNull("id字段应该有血缘", columnLineages.get("id"));
        assertNotNull("name字段应该有血缘", columnLineages.get("name"));
        assertNotNull("email字段应该有血缘", columnLineages.get("email"));

        System.out.println("=== 测试用例7完成 ===\n");
    }

    @Test
    public void testDebugFieldExtraction() {
        System.out.println("=== 调试字段提取 ===");

        String sql = "SELECT id, name as user_name, email FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("SQL应该解析成功", result.isSuccess());

        if (!result.getTableLineages().isEmpty()) {
            TableLineage lineage = result.getTableLineages().get(0);
            System.out.println("表血缘信息:");
            System.out.println("  - 目标表: " + lineage.getTargetTable());
            System.out.println("  - SQL类型: " + lineage.getSqlType());
            System.out.println("  - 源表: " + lineage.getSourceTables());

            Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
            System.out.println("字段血缘数量: " + columnLineages.size());

            if (columnLineages.isEmpty()) {
                System.out.println("警告: 没有提取到字段血缘!");
                System.out.println("可能的问题:");
                System.out.println("1. visitProjectItemDefinition 方法没有被调用");
                System.out.println("2. 字段提取逻辑有错误");
                System.out.println("3. 表结构没有正确注册");
            } else {
                System.out.println("字段血缘详情:");
                for (Map.Entry<String, ColumnLineage> entry : columnLineages.entrySet()) {
                    ColumnLineage colLineage = entry.getValue();
                    System.out.println("  " + entry.getKey() + ":");
                    for (ColumnReference source : colLineage.getSources()) {
                        System.out.println("    <- " + source.getTableName() + "." + source.getColumnName());
                    }
                }
            }
        } else {
            System.out.println("警告: 没有生成表血缘信息");
        }

        System.out.println("=== 调试完成 ===\n");
    }

    @Test
    public void testMinimalCase() {
        System.out.println("=== 最小测试用例 ===");

        // 最简单的测试
        String sql = "SELECT id FROM users";

        LineageResult result = parser.parse(sql);
        System.out.println("解析成功: " + result.isSuccess());

        if (result.isSuccess()) {
            System.out.println("表血缘数量: " + result.getTableLineages().size());

            for (TableLineage lineage : result.getTableLineages()) {
                System.out.println("表血缘: " + lineage);
                System.out.println("字段血缘Map: " + lineage.getColumnLineages());
                System.out.println("字段血缘大小: " + lineage.getColumnLineages().size());

                // 检查具体的字段
                ColumnLineage idLineage = lineage.getColumnLineage("id");
                System.out.println("id字段血缘: " + idLineage);

                if (idLineage != null) {
                    System.out.println("id字段源数量: " + idLineage.getSources().size());
                    for (ColumnReference source : idLineage.getSources()) {
                        System.out.println("  id来源: " + source.getTableName() + "." + source.getColumnName());
                    }
                }
            }
        }

        System.out.println("=== 最小测试完成 ===\n");
    }

    @Test
    public void testTableQualifiedColumns() {
        System.out.println("=== 测试用例8: 带表名的字段 ===");
        String sql = "CREATE TABLE qualified_test " +
                "WITH ('connector' = 'jdbc') " +  // 添加 WITH 子句
                "AS SELECT users.id, users.name, orders.amount " +
                "FROM users, orders WHERE users.id = orders.user_id";
        LineageResult result = parser.parse(sql);
        assertTrue("SQL解析应该成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        // 验证带表名前缀的字段
        ColumnLineage idLineage = columnLineages.get("id");
        assertNotNull("id字段应该有血缘", idLineage);
        ColumnReference idSource = idLineage.getSources().iterator().next();
        assertEquals("id源表", "dmr.test.users", idSource.getTableName());
        assertEquals("id源字段", "id", idSource.getColumnName());
        System.out.println("id字段血缘: " + idLineage);

        ColumnLineage amountLineage = columnLineages.get("amount");
        assertNotNull("amount字段应该有血缘", amountLineage);
        ColumnReference amountSource = amountLineage.getSources().iterator().next();
        assertEquals("amount源表", "dmr.test.orders", amountSource.getTableName());
        assertEquals("amount源字段", "amount", amountSource.getColumnName());
        System.out.println("amount字段血缘: " + amountLineage);

        System.out.println("=== 测试用例8完成 ===\n");
    }
}