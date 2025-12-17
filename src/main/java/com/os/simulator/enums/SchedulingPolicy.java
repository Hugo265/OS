package com.os.simulator.enums;

public enum SchedulingPolicy {
    ROUND_ROBIN("轮转调度"),
    PRIORITY("优先级调度"),
    FCFS("先来先服务"),
    SJF("短作业优先");

    private final String description;

    SchedulingPolicy(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}