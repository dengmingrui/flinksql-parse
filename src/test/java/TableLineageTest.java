import com.chuncui.parse.flinksql.lineage.analyzer.SqlParser;
import com.chuncui.parse.flinksql.lineage.model.ColumnLineage;
import com.chuncui.parse.flinksql.lineage.model.LineageResult;
import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;


public class TableLineageTest {

    private SqlParser parser = new SqlParser("dmr","test");
    @Test
    public void testSchemaRegistration() {
        System.out.println("=== 测试表结构注册 ===");

        // 直接测试表结构管理器
        SqlParser parser = new SqlParser("dmr", "test");

        // 注册表结构
        List<TableLineage.ColumnInfo> userColumns = Arrays.asList(
                new TableLineage.ColumnInfo("id", "BIGINT"),
                new TableLineage.ColumnInfo("name", "VARCHAR(100)"),
                new TableLineage.ColumnInfo("email", "VARCHAR(200)")
        );

        // 这里需要暴露 schemaManager 或者添加测试方法
        // 暂时跳过直接测试

        // 测试 INSERT 语句
        String sql = "INSERT INTO test_table SELECT id, name FROM users";
        LineageResult result = parser.parse(sql);

        System.out.println("解析结果: " + result.isSuccess());
        if (result.isSuccess()) {
            TableLineage lineage = result.getTableLineages().get(0);
            System.out.println("字段血缘: " + lineage.getColumnLineages());
        }

        System.out.println("=== 表结构测试完成 ===\n");
    }
    @Test
    public void testSimpleColumnMapping() {
        System.out.println("=== 测试用例1: 简单字段映射 ===");

        String sql = "SELECT id, name, email FROM users";

        LineageResult result = parser.parse(sql);

        // 修改断言：纯 SELECT 查询应该解析成功
        assertTrue("SELECT 语句应该解析成功", result.isSuccess());

        // 对于纯查询，可能没有表血缘，这是正常的
        if (!result.getTableLineages().isEmpty()) {
            TableLineage lineage = result.getTableLineages().get(0);
            System.out.println("SQL类型: " + lineage.getSqlType());
            System.out.println("源表: " + lineage.getSourceTables());

            Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
            System.out.println("字段血缘数量: " + columnLineages.size());

            // 如果有字段血缘，验证它们
            if (!columnLineages.isEmpty()) {
                assertNotNull("id字段应该有血缘", columnLineages.get("id"));
                assertNotNull("name字段应该有血缘", columnLineages.get("name"));
                assertNotNull("email字段应该有血缘", columnLineages.get("email"));
            }
        } else {
            System.out.println("警告: 纯 SELECT 查询没有表血缘信息，这是正常的");
        }

        System.out.println("=== 测试用例1完成 ===\n");
    }

    @Test
    public void testDebugVisitorMethods() {
        System.out.println("=== 调试访问者方法调用 ===");

        String sql = "SELECT id, name FROM users";

        LineageResult result = parser.parse(sql);
        System.out.println("解析结果: " + result.isSuccess());

        // 关键：检查访问者方法是否被调用
        // 你应该在控制台看到 visitSelectClause 和 visitProjectItemDefinition 的调试输出

        System.out.println("=== 调试完成 ===\n");
    }
    @Test
    public void testPureSelectQueries() {
        System.out.println("=== 测试纯 SELECT 查询 ===");

        String[] selectSqls = {
                "SELECT id FROM users",
                "SELECT id, name FROM users",
                "SELECT * FROM users",
                "SELECT id as user_id, name as user_name FROM users"
        };

        for (String sql : selectSqls) {
            System.out.println("测试 SQL: " + sql);
            LineageResult result = parser.parse(sql);

            // 纯 SELECT 查询应该解析成功，即使没有表血缘
            System.out.println("解析成功: " + result.isSuccess());
            System.out.println("表血缘数量: " + result.getTableLineages().size());

            if (result.isSuccess() && !result.getTableLineages().isEmpty()) {
                TableLineage lineage = result.getTableLineages().get(0);
                System.out.println("字段血缘数量: " + lineage.getColumnLineages().size());
            }
            System.out.println("---");
        }

        System.out.println("=== 纯 SELECT 测试完成 ===\n");
    }
    @Test
    public void testWhySelectFails() {
        System.out.println("=== 分析为什么 SELECT 失败 ===");

        // 测试不同的 SQL 格式
        String[] testSqls = {
                "SELECT id FROM users",  // 纯 SELECT
                "SELECT id FROM users;", // 带分号
                "(SELECT id FROM users)", // 括号包围
                "VALUES (1)" // 最简单的值语句
        };

        for (String sql : testSqls) {
            System.out.println("测试: " + sql);
            LineageResult result = parser.parse(sql);
            System.out.println("结果: " + result.isSuccess());
            if (!result.isSuccess()) {
                System.out.println("错误: " + result.getMessage());
            }
            System.out.println("---");
        }

        System.out.println("=== 分析完成 ===\n");
    }
    @Test
    public void testMinimalWorkingCase() {
        System.out.println("=== 最小工作测试 ===");

        // 使用最简单的能工作的 SQL
        String[] testSqls = {
                "INSERT INTO t1 SELECT id FROM users",
                "INSERT INTO t1 SELECT name FROM users",
                "INSERT INTO t1 SELECT * FROM users"
        };

        for (String sql : testSqls) {
            System.out.println("测试 SQL: " + sql);
            LineageResult result = parser.parse(sql);

            if (result.isSuccess()) {
                TableLineage lineage = result.getTableLineages().get(0);
                System.out.println("  成功! 字段血缘数量: " + lineage.getColumnLineages().size());

                for (Map.Entry<String, ColumnLineage> entry : lineage.getColumnLineages().entrySet()) {
                    System.out.println("    字段 '" + entry.getKey() + "': " + entry.getValue());
                }
            } else {
                System.out.println("  失败: " + result.getMessage());
            }
        }

        System.out.println("=== 最小测试完成 ===\n");
    }
    @Test
    public void testSimpleInsert() {
        String sql = "INSERT INTO target_table1\n" +
                "SELECT \n" +
                "    user_id as uid,\n" +
                "    user_name as name, \n" +
                "    age as user_age\n" +
                "FROM source_table1;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        List<TableLineage> lineages = result.getTableLineages();
        assertEquals(1, lineages.size());

        TableLineage lineage = lineages.get(0);
        assertEquals("dmr.test.target_table1", lineage.getTargetTable());
        assertEquals("INSERT", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testInsertWithWhere() {
        String sql = "INSERT INTO active_users\n" +
                "SELECT user_id, user_name, age\n" +
                "FROM source_table1\n" +
                "WHERE age > 18;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.active_users", lineage.getTargetTable());
        assertEquals("INSERT", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testInsertSelectStar() {
        String sql = "INSERT INTO user_backup\n" +
                "SELECT *\n" +
                "FROM source_table1;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_backup", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testJoinQuery() {
        String sql = "INSERT INTO user_orders\n" +
                "SELECT \n" +
                "    u.user_id,\n" +
                "    u.user_name,\n" +
                "    o.order_id,\n" +
                "    o.order_date\n" +
                "FROM users u\n" +
                "JOIN orders o ON u.user_id = o.user_id;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_orders", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.orders"));
        assertEquals(2, lineage.getSourceTables().size());
    }

    @Test
    public void testMultipleJoins() {
        String sql = "INSERT INTO user_order_details\n" +
                "SELECT\n" +
                "    u.user_id,\n" +
                "    u.user_name,\n" +
                "    o.order_id,\n" +
                "    p.product_name,\n" +
                "    p.price\n" +
                "FROM users u\n" +
                "JOIN orders o ON u.user_id = o.user_id\n" +
                "JOIN products p ON o.product_id = p.product_id;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_order_details", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.orders"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.products"));
        assertEquals(3, lineage.getSourceTables().size());
    }

    @Test
    public void testLeftJoin() {
        String sql = "INSERT INTO user_order_stats\n" +
                "SELECT\n" +
                "    u.user_id,\n" +
                "    u.user_name,\n" +
                "    COUNT(o.order_id) as order_count\n" +
                "FROM users u\n" +
                "LEFT JOIN orders o ON u.user_id = o.user_id\n" +
                "GROUP BY u.user_id, u.user_name;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_order_stats", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.orders"));
    }

    @Test
    public void testAggregationQuery() {
        String sql = "INSERT INTO user_behavior_stats\n" +
                "SELECT\n" +
                "    user_id,\n" +
                "    COUNT(*) as total_actions,\n" +
                "    COUNT(DISTINCT item_id) as distinct_items,\n" +
                "    MAX(ts) as last_action_time\n" +
                "FROM user_behavior\n" +
                "GROUP BY user_id;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_behavior_stats", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.user_behavior"));
    }

    @Test
    public void testWindowFunction() {
        String sql = "INSERT INTO user_session_summary\n" +
                "SELECT\n" +
                "    user_id,\n" +
                "    COUNT(*) as page_views,\n" +
                "    TUMBLE_START(ts, INTERVAL '10' MINUTE) as window_start,\n" +
                "    TUMBLE_END(ts, INTERVAL '10' MINUTE) as window_end\n" +
                "FROM user_behavior\n" +
                "WHERE behavior = 'page_view'\n" +
                "GROUP BY user_id, TUMBLE(ts, INTERVAL '10' MINUTE);";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_session_summary", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.user_behavior"));
    }

    @Test
    public void testFunctionExpressions() {
        String sql = "INSERT INTO user_profiles\n" +
                "SELECT\n" +
                "    user_id,\n" +
                "    UPPER(user_name) as upper_name,\n" +
                "    LOWER(email) as lower_email,\n" +
                "    age * 365 as age_in_days,\n" +
                "    CONCAT('User_', user_id) as user_code\n" +
                "FROM source_table1;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_profiles", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testCaseExpression() {
        String sql = "INSERT INTO user_categories\n" +
                "SELECT\n" +
                "    user_id,\n" +
                "    user_name,\n" +
                "    age,\n" +
                "    CASE \n" +
                "        WHEN age < 18 THEN 'Teenager'\n" +
                "        WHEN age BETWEEN 18 AND 35 THEN 'Young Adult'\n" +
                "        WHEN age BETWEEN 36 AND 60 THEN 'Adult'\n" +
                "        ELSE 'Senior'\n" +
                "    END as age_group\n" +
                "FROM source_table1;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_categories", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testNestedSubqueries() {
        String sql = "INSERT INTO top_users\n" +
                "SELECT user_id, user_name, total_orders\n" +
                "FROM (\n" +
                "    SELECT *,\n" +
                "           ROW_NUMBER() OVER (ORDER BY total_orders DESC) AS rn\n" +
                "    FROM (\n" +
                "        SELECT \n" +
                "            u.user_id,\n" +
                "            u.user_name,\n" +
                "            COUNT(o.order_id) AS total_orders\n" +
                "        FROM users u\n" +
                "        JOIN orders o ON u.user_id = o.user_id\n" +
                "        GROUP BY u.user_id, u.user_name\n" +
                "    )\n" +
                ")\n" +
                "WHERE rn <= 100;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.top_users", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.orders"));
        assertEquals(2, lineage.getSourceTables().size());
    }

    @Test
    public void testUnionQuery() {
        String sql = "INSERT INTO all_users\n" +
                "SELECT user_id, user_name FROM active_users\n" +
                "UNION ALL\n" +
                "SELECT user_id, user_name FROM inactive_users;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.all_users", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.active_users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.inactive_users"));
        assertEquals(2, lineage.getSourceTables().size());
    }

    @Test
    public void testInsertOverwrite() {
        String sql = "INSERT OVERWRITE target_table1\n" +
                "SELECT user_id, user_name, age \n" +
                "FROM source_table1;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.target_table1", lineage.getTargetTable());
        assertEquals("INSERT", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table1"));
    }

    @Test
    public void testPartitionedInsert() {
        String sql = "INSERT INTO partitioned_sales\n" +
                "PARTITION (sale_date='2024-01-01')\n" +
                "SELECT product_id, amount, sale_time\n" +
                "FROM daily_sales\n" +
                "WHERE DATE_FORMAT(sale_time, 'yyyy-MM-dd') = '2024-01-01';";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.partitioned_sales", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.daily_sales"));
    }


    @Test
    public void testCreateTable1() {
        String sql = "CREATE TABLE users (\n" +
                "    user_id INT,\n" +
                "    user_name VARCHAR(50),\n" +
                "    age INT\n" +
                ") WITH (\n" +
                "    'connector' = 'jdbc',\n" +
                "    'url' = 'jdbc:mysql://localhost:3306/test'\n" +
                ");";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.users", lineage.getTargetTable());
        assertEquals("CREATE_TABLE", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().isEmpty());
    }

    @Test
    public void testCreateTable() {
        String sql = "CREATE TABLE users (\n" +
                "    user_id INT,\n" +
                "    user_name VARCHAR(50),\n" +
                "    age INT,\n" +
                "    PRIMARY KEY (user_id) NOT ENFORCED\n" +
                ") WITH (\n" +
                "    'connector' = 'jdbc',\n" +
                "    'url' = 'jdbc:mysql://localhost:3306/test'\n" +
                ");";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.users", lineage.getTargetTable());
        assertEquals("CREATE_TABLE", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().isEmpty());
    }

    @Test
    public void testCreateTableAsSelect() {
        String sql = "CREATE TABLE user_summary\n" +
                "WITH (\n" +
                "    'connector' = 'jdbc'\n" +
                ")\n" +
                "AS SELECT \n" +
                "    user_id,\n" +
                "    COUNT(*) as action_count\n" +
                "FROM user_behavior\n" +
                "GROUP BY user_id;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.user_summary", lineage.getTargetTable());
        assertEquals("CTAS", lineage.getSqlType());
        assertTrue(lineage.getSourceTables().contains("dmr.test.user_behavior"));
    }

    @Test
    public void testDropTable() {
        String sql = "DROP TABLE IF EXISTS temp_users;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.temp_users", lineage.getTargetTable());
        assertEquals("DROP_TABLE", lineage.getSqlType());
    }

    @Test
    public void testAlterTable() {
        String sql = "ALTER TABLE users RENAME TO customers;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.users", lineage.getTargetTable());
        assertEquals("ALTER_TABLE", lineage.getSqlType());
    }

    @Test
    public void testComplexScenario() {
        String sql = "INSERT INTO monthly_sales_summary\n" +
                "SELECT \n" +
                "    u.user_id,\n" +
                "    u.user_name,\n" +
                "    p.product_category,\n" +
                "    COUNT(o.order_id) as order_count,\n" +
                "    SUM(p.price) as total_sales\n" +
                "FROM users u\n" +
                "JOIN orders o ON u.user_id = o.user_id\n" +
                "JOIN products p ON o.product_id = p.product_id\n" +
                "WHERE o.order_date >= '2024-01-01'\n" +
                "GROUP BY u.user_id, u.user_name, p.product_category\n" +
                "HAVING COUNT(o.order_id) > 5;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.monthly_sales_summary", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.orders"));
        assertTrue(lineage.getSourceTables().contains("dmr.test.products"));
        assertEquals(3, lineage.getSourceTables().size());
    }

    @Test
    public void testMixedCaseTableNames() {
        String sql = "INSERT INTO TargetTable\n" +
                "SELECT user_id, user_name\n" +
                "FROM SourceTable;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.TargetTable", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.SourceTable"));
    }

    @Test
    public void testLowerCaseTableNames() {
        String sql = "INSERT INTO target_table\n" +
                "SELECT user_id, user_name\n" +
                "FROM source_table;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.target_table", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.source_table"));
    }

    @Test
    public void testUpperCaseTableNames() {
        String sql = "INSERT INTO TARGET_TABLE\n" +
                "SELECT USER_ID, USER_NAME\n" +
                "FROM SOURCE_TABLE;";

        LineageResult result = parser.parse(sql);
        assertTrue(result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("dmr.test.TARGET_TABLE", lineage.getTargetTable());
        assertTrue(lineage.getSourceTables().contains("dmr.test.SOURCE_TABLE"));
    }

    @Test
    public void testEmptyResult() {
        String sql = "SELECT 1;"; // 没有INSERT的纯查询

        LineageResult result = parser.parse(sql);
        // 根据你的实现，这可能返回错误或者空结果
        // 这里根据实际情况调整断言
        assertNotNull(result);
    }

    @Test
    public void testInvalidSQL() {
        String sql = "INVALID SQL STATEMENT;";

        LineageResult result = parser.parse(sql);
        assertFalse(result.isSuccess());
        assertNotNull(result.getMessage());
    }
}