import com.chuncui.parse.flinksql.lineage.analyzer.SqlParser;
import com.chuncui.parse.flinksql.lineage.model.ColumnLineage;
import com.chuncui.parse.flinksql.lineage.model.ColumnReference;
import com.chuncui.parse.flinksql.lineage.model.LineageResult;
import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

import static org.junit.Assert.*;

public class FlinkSqlLineageTest {

    private SqlParser parser;

    @Before
    public void setUp() {
        parser = new SqlParser("dmr", "test");
        registerTestTableSchemas();
    }

    private void registerTestTableSchemas() {
        // 用户表结构
        parser.registerTableSchema("users", Arrays.asList(
                new TableLineage.ColumnInfo("user_id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("username", "VARCHAR(100)", "用户名"),
                new TableLineage.ColumnInfo("email", "VARCHAR(200)", "邮箱"),
                new TableLineage.ColumnInfo("age", "INT", "年龄"),
                new TableLineage.ColumnInfo("city", "VARCHAR(50)", "城市"),
                new TableLineage.ColumnInfo("registration_date", "TIMESTAMP", "注册日期"),
                new TableLineage.ColumnInfo("last_login", "TIMESTAMP", "最后登录"),
                new TableLineage.ColumnInfo("status", "VARCHAR(20)", "状态")
        ));

        parser.registerTableSchema("orders", Arrays.asList(
                new TableLineage.ColumnInfo("order_id", "BIGINT", "订单ID"),
                new TableLineage.ColumnInfo("user_id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("product_id", "BIGINT", "产品ID"),
                new TableLineage.ColumnInfo("quantity", "INT", "数量"),
                new TableLineage.ColumnInfo("unit_price", "DECIMAL(10,2)", "单价"),
                new TableLineage.ColumnInfo("total_amount", "DECIMAL(10,2)", "总金额"),
                new TableLineage.ColumnInfo("order_time", "TIMESTAMP", "订单时间"),
                new TableLineage.ColumnInfo("order_status", "VARCHAR(20)", "订单状态")
        ));

        parser.registerTableSchema("products", Arrays.asList(
                new TableLineage.ColumnInfo("product_id", "BIGINT", "产品ID"),
                new TableLineage.ColumnInfo("product_name", "VARCHAR(200)", "产品名称"),
                new TableLineage.ColumnInfo("category", "VARCHAR(50)", "分类"),
                new TableLineage.ColumnInfo("brand", "VARCHAR(50)", "品牌"),
                new TableLineage.ColumnInfo("price", "DECIMAL(8,2)", "价格")
        ));

        parser.registerTableSchema("user_profiles", Arrays.asList(
                new TableLineage.ColumnInfo("profile_id", "BIGINT", "档案ID"),
                new TableLineage.ColumnInfo("user_id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("preferences", "VARCHAR(500)", "偏好设置"),
                new TableLineage.ColumnInfo("loyalty_score", "DECIMAL(5,2)", "忠诚度分数")
        ));

        // 目标表结构
        parser.registerTableSchema("user_summary", Arrays.asList(
                new TableLineage.ColumnInfo("user_id", "BIGINT", "用户ID"),
                new TableLineage.ColumnInfo("username", "VARCHAR(100)", "用户名"),
                new TableLineage.ColumnInfo("order_count", "BIGINT", "订单数"),
                new TableLineage.ColumnInfo("total_spent", "DECIMAL(15,2)", "总消费")
        ));

        parser.registerTableSchema("daily_sales", Arrays.asList(
                new TableLineage.ColumnInfo("sale_date", "DATE", "销售日期"),
                new TableLineage.ColumnInfo("product_id", "BIGINT", "产品ID"),
                new TableLineage.ColumnInfo("total_quantity", "INT", "总数量"),
                new TableLineage.ColumnInfo("total_revenue", "DECIMAL(15,2)", "总收入")
        ));
    }

    @Test
    public void testInsertIntoSelect() {
        System.out.println("=== 测试 INSERT INTO SELECT ===");

        String sql = "INSERT INTO user_summary (user_id, username, order_count, total_spent)\n" +
                "SELECT \n" +
                "  u.user_id,\n" +
                "  u.username,\n" +
                "  COUNT(o.order_id) as order_count,\n" +
                "  COALESCE(SUM(o.total_amount), 0) as total_spent\n" +
                "FROM users u\n" +
                "LEFT JOIN orders o ON u.user_id = o.user_id\n" +
                "WHERE o.order_status = 'COMPLETED' OR o.order_id IS NULL\n" +
                "GROUP BY u.user_id, u.username";

        LineageResult result = parser.parse(sql);
        assertTrue("INSERT INTO SELECT 应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("目标表应该是 user_summary", "dmr.test.user_summary", lineage.getTargetTable());
        assertEquals("SQL类型应该是 INSERT", "INSERT", lineage.getSqlType());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "order_count", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_spent", "orders", "total_amount");

        System.out.println("=== INSERT INTO SELECT 测试完成 ===\n");
    }
    @Test
    public void testTwoTablesToOneColumn() {
        System.out.println("=== 测试两个表两个字段加工成目标表一个字段 ===");

        String sql = "INSERT INTO dmr.test.user_order_stats (combined_score)\n" +
                "SELECT \n" +
                "  (u.loyalty_score * 0.6 + o.total_amount * 0.4) as combined_score\n" +
                "FROM dmr.test.users u\n" +
                "JOIN dmr.test.orders o ON u.user_id = o.user_id\n" +
                "WHERE u.status = 'ACTIVE' AND o.order_status = 'COMPLETED'";

        LineageResult result = parser.parse(sql);
        assertTrue("两个表加工成一个字段应该解析成功", result.isSuccess());
        assertEquals("应该有一个血缘关系", 1, result.getTableLineages().size());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("目标表应该是 user_order_stats", "dmr.test.user_order_stats", lineage.getTargetTable());
        assertEquals("SQL类型应该是 INSERT", "INSERT", lineage.getSqlType());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        // 验证字段血缘
        assertEquals("应该只有1个字段血缘", 1, columnLineages.size());

        // 目标字段 combined_score 应该来源于两个源表的两个字段
        ColumnLineage combinedScoreLineage = columnLineages.get("combined_score");
        assertNotNull("combined_score 字段血缘应该存在", combinedScoreLineage);

        Set<ColumnReference> sources = combinedScoreLineage.getSources();
        assertEquals("combined_score 应该有2个来源字段", 2, sources.size());

        // 验证具体来源
        boolean hasLoyaltyScore = sources.stream().anyMatch(ref ->
                "loyalty_score".equals(ref.getColumnName()) && "dmr.test.users".equals(ref.getTableName()));
        boolean hasTotalAmount = sources.stream().anyMatch(ref ->
                "total_amount".equals(ref.getColumnName()) && "dmr.test.orders".equals(ref.getTableName()));

        assertTrue("combined_score 应该来源于 users.loyalty_score", hasLoyaltyScore);
        assertTrue("combined_score 应该来源于 orders.total_amount", hasTotalAmount);

        System.out.println("=== 两个表两个字段加工成目标表一个字段测试完成 ===\n");
    }

    @Test
    public void testInsertOverwrite() {
        System.out.println("=== 测试 INSERT OVERWRITE ===");

        String sql = "INSERT OVERWRITE daily_sales\n" +
                "SELECT\n" +
                "  CAST(order_time AS DATE) as sale_date,\n" +
                "  product_id,\n" +
                "  SUM(quantity) as total_quantity,\n" +
                "  SUM(total_amount) as total_revenue\n" +
                "FROM orders\n" +
                "WHERE order_status = 'COMPLETED'\n" +
                "  AND order_time >= CURRENT_DATE - INTERVAL '7' DAY\n" +
                "GROUP BY CAST(order_time AS DATE), product_id";

        LineageResult result = parser.parse(sql);
        assertTrue("INSERT OVERWRITE 应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("目标表应该是 daily_sales", "dmr.test.daily_sales", lineage.getTargetTable());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        verifyColumnLineage(columnLineages, "sale_date", "orders", "order_time");
        verifyColumnLineage(columnLineages, "product_id", "orders", "product_id");
        verifyColumnLineage(columnLineages, "total_quantity", "orders", "quantity");
        verifyColumnLineage(columnLineages, "total_revenue", "orders", "total_amount");

        System.out.println("=== INSERT OVERWRITE 测试完成 ===\n");
    }

    @Test
    public void testSimpleSelect() {
        System.out.println("=== 测试简单 SELECT ===");

        String sql = "SELECT user_id, username, email FROM users WHERE status = 'ACTIVE'";

        LineageResult result = parser.parse(sql);
        assertTrue("SELECT 应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        assertEquals("SQL类型应该是 SELECT", "SELECT", lineage.getSqlType());

        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "email", "users", "email");

        System.out.println("=== 简单 SELECT 测试完成 ===\n");
    }

    @Test
    public void testSelectWithExpressions() {
        System.out.println("=== 测试带表达式的 SELECT ===");

        String sql = "SELECT \n" +
                "  user_id,\n" +
                "  UPPER(username) as upper_name,\n" +
                "  age + 1 as next_age,\n" +
                "  CONCAT(city, '-', status) as location_status\n" +
                "FROM users\n" +
                "WHERE age > 18";

        LineageResult result = parser.parse(sql);
        assertTrue("带表达式的 SELECT 应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        verifyColumnLineage(columnLineages, "upper_name", "users", "username");
        verifyColumnLineage(columnLineages, "next_age", "users", "age");
        verifyColumnLineage(columnLineages, "location_status", "users", "city");
        verifyColumnLineage(columnLineages, "location_status", "users", "status");

        System.out.println("=== 带表达式的 SELECT 测试完成 ===\n");
    }

    @Test
    public void testJoinWithAlias() {
        System.out.println("=== 测试带别名的 JOIN ===");

        String sql = "SELECT \n" +
                "  u.user_id,\n" +
                "  u.username,\n" +
                "  o.order_id,\n" +
                "  o.total_amount,\n" +
                "  p.product_name\n" +
                "FROM users u\n" +
                "JOIN orders o ON u.user_id = o.user_id\n" +
                "JOIN products p ON o.product_id = p.product_id\n" +
                "WHERE o.order_status = 'COMPLETED'";

        LineageResult result = parser.parse(sql);
        assertTrue("JOIN 应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "order_id", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_amount", "orders", "total_amount");
        verifyColumnLineage(columnLineages, "product_name", "products", "product_name");

        System.out.println("=== 带别名的 JOIN 测试完成 ===\n");
    }

    @Test
    public void testAggregationQueries() {
        System.out.println("=== 测试聚合查询 ===");

        String sql = "SELECT \n" +
                "  user_id,\n" +
                "  COUNT(order_id) as order_count,\n" +
                "  SUM(total_amount) as total_spent,\n" +
                "  AVG(total_amount) as avg_order_value,\n" +
                "  MAX(total_amount) as max_order_value\n" +
                "FROM orders\n" +
                "WHERE order_status = 'COMPLETED'\n" +
                "GROUP BY user_id\n" +
                "HAVING COUNT(order_id) > 5";

        LineageResult result = parser.parse(sql);
        assertTrue("聚合查询应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        verifyColumnLineage(columnLineages, "order_count", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_spent", "orders", "total_amount");
        verifyColumnLineage(columnLineages, "avg_order_value", "orders", "total_amount");
        verifyColumnLineage(columnLineages, "max_order_value", "orders", "total_amount");

        System.out.println("=== 聚合查询测试完成 ===\n");
    }



    @Test
    public void testCaseWhenExpressions() {
        System.out.println("=== 测试 CASE WHEN 表达式 ===");

        String sql = "SELECT \n" +
                "  user_id,\n" +
                "  username,\n" +
                "  CASE \n" +
                "    WHEN age < 20 THEN 'Teen'\n" +
                "    WHEN age BETWEEN 20 AND 35 THEN 'Young Adult'\n" +
                "    WHEN age BETWEEN 36 AND 50 THEN 'Middle Aged'\n" +
                "    ELSE 'Senior'\n" +
                "  END as age_group,\n" +
                "  CASE status\n" +
                "    WHEN 'ACTIVE' THEN '活跃'\n" +
                "    WHEN 'INACTIVE' THEN '非活跃'\n" +
                "    ELSE '未知'\n" +
                "  END as status_cn\n" +
                "FROM users";

        LineageResult result = parser.parse(sql);
        assertTrue("CASE WHEN 表达式应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        verifyColumnLineage(columnLineages, "age_group", "users", "age");
        verifyColumnLineage(columnLineages, "status_cn", "users", "status");

        System.out.println("=== CASE WHEN 表达式测试完成 ===\n");
    }


    @Test
    public void testBasicSelectInsert() {
        System.out.println("=== 测试基础 SELECT-INSERT 血缘 ===");

        String sql = "INSERT INTO user_summary " +
                "SELECT u.user_id, u.username, COUNT(*) as order_count, SUM(o.total_amount) as total_spent " +
                "FROM users u JOIN orders o ON u.user_id = o.user_id " +
                "WHERE u.status = 'ACTIVE' " +
                "GROUP BY u.user_id, u.username";

        LineageResult result = parser.parse(sql);
        assertTrue("INSERT-SELECT 应该解析成功", result.isSuccess());
        assertEquals("应该有一个血缘关系", 1, result.getTableLineages().size());

        TableLineage lineage = result.getTableLineages().get(0);

        // 验证表血缘
        assertEquals("目标表应该是 user_summary", "dmr.test.user_summary", lineage.getTargetTable());
        assertEquals("应该有2个源表", 2, lineage.getSourceTables().size());
        assertTrue("源表应该包含 users", lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue("源表应该包含 orders", lineage.getSourceTables().contains("dmr.test.orders"));

        // 验证字段血缘
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        assertEquals("应该有3个字段血缘", 3, columnLineages.size());

        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
       // verifyColumnLineage(columnLineages, "order_count", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_spent", "orders", "total_amount");

        System.out.println("=== 基础 SELECT-INSERT 血缘测试完成 ===\n");
    }

    @Test
    public void testInsertWithSubquery() {
        System.out.println("=== 测试带子查询的 INSERT ===");

        String sql = "INSERT INTO dmr.test.active_user_stats " +
                "SELECT u.user_id, u.username, " +
                "       (SELECT COUNT(order_id) FROM dmr.test.orders o WHERE o.user_id = u.user_id) as order_count, " +
                "       (SELECT SUM(total_amount) FROM dmr.test.orders o WHERE o.user_id = u.user_id) as total_spent " +
                "FROM dmr.test.users u " +
                "WHERE u.status = 'ACTIVE'";

        LineageResult result = parser.parse(sql);
        assertTrue("带子查询的 INSERT 应该解析成功", result.isSuccess());
        assertEquals("应该有一个血缘关系", 1, result.getTableLineages().size());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        assertEquals("应该有4个字段血缘", 4, columnLineages.size());
        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "order_count", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_spent", "orders", "total_amount");

        System.out.println("=== 带子查询的 INSERT 测试完成 ===\n");
    }

    @Test
    public void testMultiTableJoin() {
        System.out.println("=== 测试多表 JOIN 血缘 ===");


        String sql = "INSERT INTO daily_sales " +
                "SELECT CAST(o.order_time AS DATE) as sale_date, p.product_id, " +
                "       SUM(o.quantity) as total_quantity, SUM(o.total_amount) as total_revenue " +
                "FROM orders o " +
                "JOIN products p ON o.product_id = p.product_id " +
                "WHERE o.order_status = 'COMPLETED' " +
                "GROUP BY CAST(o.order_time AS DATE), p.product_id";


        LineageResult result = parser.parse(sql);
        assertTrue("多表 JOIN 应该解析成功", result.isSuccess());
        assertEquals("应该有一个血缘关系", 1, result.getTableLineages().size());

        TableLineage lineage = result.getTableLineages().get(0);

        // 验证表血缘
        assertEquals("应该有2个源表", 2, lineage.getSourceTables().size());
        assertTrue("源表应该包含 orders", lineage.getSourceTables().contains("dmr.test.orders"));
        assertTrue("源表应该包含 products", lineage.getSourceTables().contains("dmr.test.products"));

        // 验证字段血缘
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        assertEquals("应该有4个字段血缘", 4, columnLineages.size());

        verifyColumnLineage(columnLineages, "sale_date", "orders", "order_time");
        verifyColumnLineage(columnLineages, "product_id", "products", "product_id");
        verifyColumnLineage(columnLineages, "total_quantity", "orders", "quantity");
        verifyColumnLineage(columnLineages, "total_revenue", "orders", "total_amount");

        System.out.println("=== 多表 JOIN 血缘测试完成 ===\n");
    }

    @Test
    public void testPureSelectQuery() {
        System.out.println("=== 测试纯 SELECT 查询血缘 ===");

        String sql = "SELECT " +
                "  u.user_id, " +
                "  u.username, " +
                "  u.email, " +
                "  COUNT(DISTINCT o.order_id) as distinct_orders, " +
                "  AVG(o.total_amount) as avg_order_value " +
                "FROM users u " +
                "LEFT JOIN orders o ON u.user_id = o.user_id " +
                "WHERE u.city = 'Beijing' AND u.status = 'ACTIVE' " +
                "GROUP BY u.user_id, u.username, u.email " +
                "HAVING COUNT(o.order_id) > 5";

        LineageResult result = parser.parse(sql);
        assertTrue("纯 SELECT 查询应该解析成功", result.isSuccess());
        assertEquals("应该有一个血缘关系", 1, result.getTableLineages().size());

        TableLineage lineage = result.getTableLineages().get(0);

        // 验证表血缘
        assertEquals("目标表应该是 QUERY_RESULT", "QUERY_RESULT", lineage.getTargetTable());
        assertEquals("应该有2个源表", 2, lineage.getSourceTables().size());
        assertTrue("源表应该包含 users", lineage.getSourceTables().contains("dmr.test.users"));
        assertTrue("源表应该包含 orders", lineage.getSourceTables().contains("dmr.test.orders"));

        // 验证字段血缘
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();
        assertEquals("应该有5个字段血缘", 5, columnLineages.size());

        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "email", "users", "email");
        verifyColumnLineage(columnLineages, "distinct_orders", "orders", "order_id");
        verifyColumnLineage(columnLineages, "avg_order_value", "orders", "total_amount");

        System.out.println("=== 纯 SELECT 查询血缘测试完成 ===\n");
    }

    @Test
    public void testComplexExpressions() {
        System.out.println("=== 测试复杂表达式血缘 ===");

        String sql = "INSERT INTO user_summary " +
                "SELECT " +
                "  u.user_id, " +
                "  u.username, " +
                "  COUNT(o.order_id) as order_count, " +
                "  ROUND(SUM(o.total_amount), 2) as total_spent, " +
                "  CASE WHEN up.loyalty_score > 80 THEN 'VIP' ELSE 'Standard' END as user_level " +
                "FROM users u " +
                "LEFT JOIN orders o ON u.user_id = o.user_id " +
                "LEFT JOIN user_profiles up ON u.user_id = up.user_id " +
                "GROUP BY u.user_id, u.username, up.loyalty_score";

        LineageResult result = parser.parse(sql);
        assertTrue("复杂表达式应该解析成功", result.isSuccess());

        TableLineage lineage = result.getTableLineages().get(0);
        Map<String, ColumnLineage> columnLineages = lineage.getColumnLineages();

        // 验证复杂表达式的血缘
        verifyColumnLineage(columnLineages, "user_id", "users", "user_id");
        verifyColumnLineage(columnLineages, "username", "users", "username");
        verifyColumnLineage(columnLineages, "order_count", "orders", "order_id");
        verifyColumnLineage(columnLineages, "total_spent", "orders", "total_amount");
        verifyColumnLineage(columnLineages, "user_level", "user_profiles", "loyalty_score");

        System.out.println("=== 复杂表达式血缘测试完成 ===\n");
    }

    private void verifyColumnLineage(Map<String, ColumnLineage> columnLineages,
                                     String targetColumn,
                                     String expectedTable,
                                     String expectedColumn) {
        assertNotNull("字段血缘映射不应该为null", columnLineages);
        assertTrue("字段 " + targetColumn + " 应该有血缘关系",
                columnLineages.containsKey(targetColumn));

        ColumnLineage lineage = columnLineages.get(targetColumn);
        assertNotNull("字段 " + targetColumn + " 的血缘不应该为null", lineage);

        Set<ColumnReference> sources = lineage.getSources();
        assertNotNull("字段 " + targetColumn + " 的源列不应该为null", sources);
        assertFalse("字段 " + targetColumn + " 的源列不应该为空", sources.isEmpty());

        boolean found = sources.stream()
                .anyMatch(ref ->
                        ref != null &&
                                ref.getTableName() != null &&
                                ref.getTableName().endsWith("." + expectedTable) && // 修改这里
                                ref.getColumnName() != null &&
                                ref.getColumnName().equals(expectedColumn)
                );

        assertTrue("字段 " + targetColumn + " 应该包含来源 " + expectedTable + "." + expectedColumn +
                "，但实际来源是: " + sources, found);
    }
}