package com.chuncui.parse.flinksql.lineage.model;

import java.util.*;

public class TableLineage {
    private String targetTable;
    private Set<String> sourceTables = new HashSet<>();
    private String sqlType; // CREATE_TABLE, CTAS, INSERT, etc.
    private String originalSql;

    // 新增：DROP 操作相关信息
    private String dropType; // TABLE, DATABASE, VIEW, etc.
    private Map<String, String> dropDetails = new HashMap<>(); // DROP 操作详细信息

    private Map<String, ColumnLineage> columnLineages = new HashMap<>(); // 目标字段 -> 字段血缘

    // 新增：字段信息
    private List<ColumnInfo> columns = new ArrayList<>();

    // 新增：WITH 配置信息
    private Map<String, String> withOptions = new HashMap<>();

    private String alterOperation; // RENAME, ADD_COLUMN, DROP_COLUMN, MODIFY_COLUMN, etc.
    private Map<String, String> alterDetails = new HashMap<>(); // 操作详细信息

    public String getDropType() {
        return dropType;
    }

    public void setDropType(String dropType) {
        this.dropType = dropType;
    }

    public Map<String, String> getDropDetails() {
        return dropDetails;
    }

    public void setDropDetails(Map<String, String> dropDetails) {
        this.dropDetails = dropDetails;
    }

    public TableLineage() {}
    // ALTER 相关方法
    public String getAlterOperation() {
        return alterOperation;
    }

    public void setAlterOperation(String alterOperation) {
        this.alterOperation = alterOperation;
    }

    public Map<String, String> getAlterDetails() {
        return alterDetails;
    }

    public void setAlterDetails(Map<String, String> alterDetails) {
        this.alterDetails = alterDetails;
    }

    public void addAlterDetail(String key, String value) {
        this.alterDetails.put(key, value);
    }
    public TableLineage(String targetTable, String sqlType, String originalSql) {
        this.targetTable = targetTable;
        this.sqlType = sqlType;
        this.originalSql = originalSql;
    }

    // Getters and Setters
    public String getTargetTable() {
        return targetTable;
    }

    public void setTargetTable(String targetTable) {
        this.targetTable = targetTable;
    }

    public Set<String> getSourceTables() {
        return sourceTables;
    }

    public void setSourceTables(Set<String> sourceTables) {
        this.sourceTables = sourceTables;
    }

    public void addSourceTable(String sourceTable) {
        this.sourceTables.add(sourceTable);
    }

    public String getSqlType() {
        return sqlType;
    }

    public void setSqlType(String sqlType) {
        this.sqlType = sqlType;
    }

    public String getOriginalSql() {
        return originalSql;
    }

    public void setOriginalSql(String originalSql) {
        this.originalSql = originalSql;
    }

    public void addDropDetail(String key, String value) {
        this.dropDetails.put(key, value);
    }
    // 字段相关方法
    public List<ColumnInfo> getColumns() {
        return columns;
    }

    public void setColumns(List<ColumnInfo> columns) {
        this.columns = columns;
    }

    public void addColumn(ColumnInfo column) {
        this.columns.add(column);
    }

    public void addColumn(String name, String type, String comment) {
        this.columns.add(new ColumnInfo(name, type, comment));
    }

    // WITH 配置相关方法
    public Map<String, String> getWithOptions() {
        return withOptions;
    }

    public void setWithOptions(Map<String, String> withOptions) {
        this.withOptions = withOptions;
    }

    public void addWithOption(String key, String value) {
        this.withOptions.put(key, value);
    }

    public void addAllWithOptions(Map<String, String> options) {
        this.withOptions.putAll(options);
    }

    // 新增方法
    public Map<String, ColumnLineage> getColumnLineages() {
        return columnLineages;
    }

    public void setColumnLineages(Map<String, ColumnLineage> columnLineages) {
        this.columnLineages = columnLineages;
    }

    public void addColumnLineage(ColumnLineage columnLineage) {
        if (columnLineage != null && columnLineage.getTargetColumn() != null) {
            this.columnLineages.put(columnLineage.getTargetColumn(), columnLineage);
        }
    }

    public void addColumnLineage(String targetColumn, Set<ColumnReference> sources) {
        ColumnLineage lineage = new ColumnLineage(targetColumn);
        lineage.setSources(sources);
        this.columnLineages.put(targetColumn, lineage);
    }

    public ColumnLineage getColumnLineage(String targetColumn) {
        return columnLineages.get(targetColumn);
    }
    @Override
    public String toString() {
        return "TableLineage{" +
                "targetTable='" + targetTable + '\'' +
                ", sourceTables=" + sourceTables +
                ", sqlType='" + sqlType + '\'' +
                ", columns=" + columns +
                ", withOptions=" + withOptions +
                '}';
    }

    // 内部类：字段信息
    public static class ColumnInfo {
        private String name;
        private String type;
        private String comment;

        public ColumnInfo() {}

        public ColumnInfo(String name, String type) {
            this.name = name;
            this.type = type;
        }

        public ColumnInfo(String name, String type, String comment) {
            this.name = name;
            this.type = type;
            this.comment = comment;
        }

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        @Override
        public String toString() {
            return "ColumnInfo{" +
                    "name='" + name + '\'' +
                    ", type='" + type + '\'' +
                    (comment != null ? ", comment='" + comment + '\'' : "") +
                    '}';
        }
    }
}