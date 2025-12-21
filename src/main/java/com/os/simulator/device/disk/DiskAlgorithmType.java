package com.os.simulator.device.disk;

/**
 * 磁盘调度算法类型枚举
 */
public enum DiskAlgorithmType {
    FCFS("先来先服务 (First Come First Serve)"),
    SSTF("最短寻道时间优先 (Shortest Seek Time First)"),
    SCAN("扫描算法/电梯算法 (SCAN)"),
    CSCAN("循环扫描算法 (Circular SCAN)");

    private final String description;

    DiskAlgorithmType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}