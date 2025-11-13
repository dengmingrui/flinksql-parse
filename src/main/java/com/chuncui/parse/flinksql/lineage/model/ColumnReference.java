// 新增：字段引用类
package com.chuncui.parse.flinksql.lineage.model;

import java.util.Objects;

public class ColumnReference {
    private String tableName;    // 表名
    private String columnName;   // 字段名
    private String alias;        // 别名（如果有）

    public ColumnReference() {}

    public ColumnReference(String tableName, String columnName) {
        this.tableName = tableName;
        this.columnName = columnName;
    }

    public ColumnReference(String tableName, String columnName, String alias) {
        this.tableName = tableName;
        this.columnName = columnName;
        this.alias = alias;
    }

    // Getters and Setters
    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getFullName() {
        if (tableName != null) {
            return tableName + "." + columnName;
        }
        return columnName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ColumnReference that = (ColumnReference) o;
        return Objects.equals(tableName, that.tableName) &&
                Objects.equals(columnName, that.columnName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tableName, columnName);
    }

    @Override
    public String toString() {
        String base = tableName != null ? tableName + "." + columnName : columnName;
        return alias != null ? base + " AS " + alias : base;
    }
}