package com.os.simulator.enums;

/**
 * 调度策略枚举类
 * 定义了系统支持的各种进程调度算法
 */
public enum SchedulingPolicy {
    /** 轮转调度算法 */
    ROUND_ROBIN("轮转调度"),
    
    /** 优先级调度算法 */
    PRIORITY("优先级调度"),
    
    /** 先来先服务调度算法 */
    FCFS("先来先服务"),
    
    /** 短作业优先调度算法 */
    SJF("短作业优先");

    // 调度策略描述
    private final String description;

    /**
     * 构造函数
     * @param description 调度策略的中文描述
     */
    SchedulingPolicy(String description) {
        this.description = description;
    }

    /**
     * 获取调度策略描述
     * @return 调度策略的中文描述
     */
    public String getDescription() {
        return description;
    }
}