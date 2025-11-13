package com.chuncui.parse.flinksql.lineage.analyzer;

import com.chuncui.parse.flinksql.lineage.model.TableLineage;

import java.util.*;

public class TableLineageManager {

    // 存储所有解析的表血缘
    private List<TableLineage> allLineages = new ArrayList<>();

    // 表依赖关系：目标表 -> 源表集合
    private Map<String, Set<String>> upstreamDependencies = new HashMap<>();

    // 表被依赖关系：源表 -> 目标表集合
    private Map<String, Set<String>> downstreamDependencies = new HashMap<>();

    // 添加表血缘
    public void addTableLineage(TableLineage lineage) {
        if (lineage == null) return;

        allLineages.add(lineage);

        String targetTable = lineage.getTargetTable();
        Set<String> sourceTables = lineage.getSourceTables();

        // 构建依赖关系
        for (String sourceTable : sourceTables) {
            // 上流依赖：目标表依赖哪些源表
            upstreamDependencies.computeIfAbsent(targetTable, k -> new HashSet<>()).add(sourceTable);
            // 下流依赖：源表被哪些目标表依赖
            downstreamDependencies.computeIfAbsent(sourceTable, k -> new HashSet<>()).add(targetTable);
        }

        // 确保所有表都在图中（即使是只有目标表没有源表的情况）
        upstreamDependencies.putIfAbsent(targetTable, new HashSet<>());
        for (String sourceTable : sourceTables) {
            downstreamDependencies.putIfAbsent(sourceTable, new HashSet<>());
        }
    }

    // 获取表的直接上游（依赖的表）
    public Set<String> getDirectUpstream(String tableName) {
        return upstreamDependencies.getOrDefault(tableName, new HashSet<>());
    }

    // 获取表的直接下游（依赖该表的表）
    public Set<String> getDirectDownstream(String tableName) {
        return downstreamDependencies.getOrDefault(tableName, new HashSet<>());
    }

    // 获取表的完整上游（递归所有依赖）
    public Set<String> getFullUpstream(String tableName) {
        Set<String> fullUpstream = new HashSet<>();
        getUpstreamRecursive(tableName, fullUpstream, new HashSet<>());
        return fullUpstream;
    }

    private void getUpstreamRecursive(String tableName, Set<String> result, Set<String> visited) {
        if (visited.contains(tableName)) return;
        visited.add(tableName);

        Set<String> directUpstream = getDirectUpstream(tableName);
        result.addAll(directUpstream);

        for (String upstreamTable : directUpstream) {
            getUpstreamRecursive(upstreamTable, result, visited);
        }
    }

    // 获取表的完整下游（递归所有被依赖）
    public Set<String> getFullDownstream(String tableName) {
        Set<String> fullDownstream = new HashSet<>();
        getDownstreamRecursive(tableName, fullDownstream, new HashSet<>());
        return fullDownstream;
    }

    private void getDownstreamRecursive(String tableName, Set<String> result, Set<String> visited) {
        if (visited.contains(tableName)) return;
        visited.add(tableName);

        Set<String> directDownstream = getDirectDownstream(tableName);
        result.addAll(directDownstream);

        for (String downstreamTable : directDownstream) {
            getDownstreamRecursive(downstreamTable, result, visited);
        }
    }

    // 获取所有表血缘
    public List<TableLineage> getAllLineages() {
        return new ArrayList<>(allLineages);
    }

    // 获取血缘图
    public Map<String, Set<String>> getLineageGraph() {
        return new HashMap<>(upstreamDependencies);
    }

    // 打印血缘关系
    public void printLineage() {
                for (TableLineage lineage : allLineages) {
                                                                    }

                for (Map.Entry<String, Set<String>> entry : upstreamDependencies.entrySet()) {
            String targetTable = entry.getKey();
            Set<String> sourceTables = entry.getValue();

            if (sourceTables.isEmpty()) {
                            } else {
                for (String sourceTable : sourceTables) {
                                    }
            }
        }
    }

    // 清空血缘数据
    public void clear() {
        allLineages.clear();
        upstreamDependencies.clear();
        downstreamDependencies.clear();
    }
}