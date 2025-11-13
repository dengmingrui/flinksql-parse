// 新增：字段血缘模型类
package com.chuncui.parse.flinksql.lineage.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ColumnLineage {
    private String targetColumn;           // 目标字段
    private Set<ColumnReference> sources;  // 源字段集合
    private String transformExpression;    // 转换表达式（可选）

    public ColumnLineage() {
        this.sources = new HashSet<>();
    }

    public ColumnLineage(String targetColumn) {
        this();
        this.targetColumn = targetColumn;
    }

    // Getters and Setters
    public String getTargetColumn() {
        return targetColumn;
    }

    public void setTargetColumn(String targetColumn) {
        this.targetColumn = targetColumn;
    }

    public Set<ColumnReference> getSources() {
        return sources;
    }

    public void setSources(Set<ColumnReference> sources) {
        this.sources = sources;
    }

    public void addSource(ColumnReference source) {
        this.sources.add(source);
    }

    public void addAllSources(Set<ColumnReference> sources) {
        this.sources.addAll(sources);
    }

    public String getTransformExpression() {
        return transformExpression;
    }

    public void setTransformExpression(String transformExpression) {
        this.transformExpression = transformExpression;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ColumnLineage that = (ColumnLineage) o;
        return Objects.equals(targetColumn, that.targetColumn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetColumn);
    }

    @Override
    public String toString() {
        return "ColumnLineage{" +
                "targetColumn='" + targetColumn + '\'' +
                ", sources=" + sources +
                (transformExpression != null ? ", transform='" + transformExpression + '\'' : "") +
                '}';
    }
}