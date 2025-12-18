package com.os.simulator.enums;

/**
 * 资源类型枚举类
 * 定义了系统中各种可用资源的类型
 */
public enum ResourceType {
    /**
     * CPU资源
     */
    CPU("CPU"),
    
    /**
     * 内存资源
     */
    MEMORY("内存"),
    
    /**
     * IO设备资源
     */
    IO_DEVICE("IO设备"),
    
    /**
     * 磁盘资源
     */
    DISK("磁盘"),
    
    /**
     * 打印机资源
     */
    PRINTER("打印机");

    // 资源描述
    private final String description;

    /**
     * 构造函数
     * @param description 资源类型的中文描述
     */
    ResourceType(String description) {
        this.description = description;
    }

    /**
     * 获取资源类型描述
     * @return 资源类型的中文描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 重写toString方法，返回资源类型描述
     * @return 资源类型的中文描述
     */
    @Override
    public String toString() {
        return description;
    }
}