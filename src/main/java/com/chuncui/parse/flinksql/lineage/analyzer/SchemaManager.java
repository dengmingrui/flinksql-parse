// 新增：表结构管理器
package com.chuncui.parse.flinksql.lineage.analyzer;

import com.chuncui.parse.flinksql.lineage.model.TableLineage;
import java.util.*;

public class SchemaManager {
    private Map<String, TableSchema> tableSchemas = new HashMap<>();
    private String defaultCatalog;
    private String defaultDatabase;

    public SchemaManager(String defaultCatalog, String defaultDatabase) {
        this.defaultCatalog = defaultCatalog;
        this.defaultDatabase = defaultDatabase;
    }

    public void registerTableSchema(String tableName, List<TableLineage.ColumnInfo> columns) {
        String normalizedName = normalizeTableName(tableName);
      /*                                  System.out.println("DIAGNOSE: 字段: " + columns.stream().map(c -> c.getName()).collect(Collectors.toList()));*/

        tableSchemas.put(normalizedName, new TableSchema(normalizedName, columns));
     /*           System.out.println("DIAGNOSE: === 注册完成 ===\n");*/
    }

    public TableSchema getTableSchema(String tableName) {
        String normalizedName = normalizeTableName(tableName);
        return tableSchemas.get(normalizedName);
    }

    public boolean hasTableSchema(String tableName) {
        return tableSchemas.containsKey(normalizeTableName(tableName));
    }

    public List<String> getTableColumnNames(String tableName) {
        TableSchema schema = getTableSchema(tableName);
        if (schema != null) {
            return schema.getColumnNames();
        }
        return Collections.emptyList();
    }

    private String normalizeTableName(String tableName) {
        // 使用现有的 TableNameNormalizer 逻辑
        if (tableName.contains(".")) {
            return tableName;
        }
        return defaultCatalog + "." + defaultDatabase + "." + tableName;
    }

    // 内部表结构类
    public static class TableSchema {
        private String tableName;
        private List<TableLineage.ColumnInfo> columns;
        private Map<String, TableLineage.ColumnInfo> columnMap;

        public TableSchema(String tableName, List<TableLineage.ColumnInfo> columns) {
            this.tableName = tableName;
            this.columns = columns != null ? new ArrayList<>(columns) : new ArrayList<>();
            this.columnMap = new HashMap<>();

            for (TableLineage.ColumnInfo column : this.columns) {
                columnMap.put(column.getName().toLowerCase(), column);
            }
        }

        public boolean hasColumn(String columnName) {
            return columnMap.containsKey(columnName.toLowerCase());
        }

        public TableLineage.ColumnInfo getColumn(String columnName) {
            return columnMap.get(columnName.toLowerCase());
        }

        public List<String> getColumnNames() {
            List<String> names = new ArrayList<>();
            for (TableLineage.ColumnInfo column : columns) {
                names.add(column.getName());
            }
            return names;
        }

        public List<TableLineage.ColumnInfo> getColumns() {
            return new ArrayList<>(columns);
        }

        public String getTableName() {
            return tableName;
        }
    }
}