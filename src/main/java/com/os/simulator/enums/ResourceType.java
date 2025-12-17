package com.os.simulator.enums;

public enum ResourceType {
    CPU("CPU"),
    MEMORY("内存"),
    IO_DEVICE("IO设备"),
    DISK("磁盘"),
    PRINTER("打印机");

    private final String description;

    ResourceType(String description) {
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