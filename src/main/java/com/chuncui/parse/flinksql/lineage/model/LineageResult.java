package com.chuncui.parse.flinksql.lineage.model;

import java.util.ArrayList;
import java.util.List;

public class LineageResult {
    private boolean success;
    private String message;
    private List<TableLineage> tableLineages = new ArrayList<>();

    public LineageResult() {}

    public LineageResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<TableLineage> getTableLineages() {
        return tableLineages;
    }

    public void setTableLineages(List<TableLineage> tableLineages) {
        this.tableLineages = tableLineages;
    }

    public void addTableLineage(TableLineage tableLineage) {
        this.tableLineages.add(tableLineage);
    }

    // Static factory methods
    public static LineageResult success(List<TableLineage> lineages) {
        LineageResult result = new LineageResult(true, "Success");
        result.setTableLineages(lineages);
        return result;
    }

    public static LineageResult error(String message) {
        return new LineageResult(false, message);
    }

    @Override
    public String toString() {
        return "LineageResult{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", tableLineages=" + tableLineages +
                '}';
    }
}