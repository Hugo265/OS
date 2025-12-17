package com.os.simulator.enums;

public enum ProcessState {
    NEW("新建"),
    READY("就绪"),
    RUNNING("运行"),
    BLOCKED("阻塞"),
    TERMINATED("终止");

    private final String description;

    ProcessState(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}