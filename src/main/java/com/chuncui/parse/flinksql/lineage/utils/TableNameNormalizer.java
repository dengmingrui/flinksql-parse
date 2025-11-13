package com.chuncui.parse.flinksql.lineage.utils;

public class TableNameNormalizer {

    private final String defaultCatalog;
    private final String defaultDatabase;

    public TableNameNormalizer(String defaultCatalog, String defaultDatabase) {
        this.defaultCatalog = defaultCatalog;
        this.defaultDatabase = defaultDatabase;
    }

    /**
     * 规范化表名
     * 输入可能是: table_name, database.table_name, catalog.database.table_name
     * 输出统一为: catalog.database.table_name
     */
    public String normalizeTableName(String tableName) {
                if (tableName == null || tableName.trim().isEmpty()) {
            return tableName;
        }

        String normalized = tableName.trim();

        // 按点分割部分
        String[] parts = normalized.split("\\.");

        switch (parts.length) {
            case 1:
                // 只有表名: table_name -> catalog.database.table_name
                                return String.format("%s.%s.%s", defaultCatalog, defaultDatabase, parts[0]);
            case 2:
                // 数据库.表名: database.table_name -> catalog.database.table_name
                                return String.format("%s.%s.%s", defaultCatalog, parts[0], parts[1]);
            case 3:
                // 完整格式: catalog.database.table_name -> 保持不变
                                return normalized;
            default:
                // 处理异常情况，返回原样
                return normalized;
        }
    }

    /**
     * 从完整表名中提取各个部分
     */
    public TableNameParts parseTableName(String fullTableName) {
        String normalized = normalizeTableName(fullTableName);
        String[] parts = normalized.split("\\.");

        return new TableNameParts(
                parts.length >= 1 ? parts[0] : defaultCatalog,
                parts.length >= 2 ? parts[1] : defaultDatabase,
                parts.length >= 3 ? parts[2] : fullTableName
        );
    }

    /**
     * 表名各部分的数据类
     */
    public static class TableNameParts {
        private final String catalog;
        private final String database;
        private final String tableName;

        public TableNameParts(String catalog, String database, String tableName) {
            this.catalog = catalog;
            this.database = database;
            this.tableName = tableName;
        }

        // getters
        public String getCatalog() { return catalog; }
        public String getDatabase() { return database; }
        public String getTableName() { return tableName; }
        public String getFullName() { return catalog + "." + database + "." + tableName; }
    }
}
