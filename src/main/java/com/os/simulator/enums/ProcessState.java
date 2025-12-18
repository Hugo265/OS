package com.os.simulator.enums;

/**
 * 进程状态枚举类
 * 定义了进程在其生命周期中可能处于的各种状态
 */
public enum ProcessState {
    /**
     * 新建状态：进程刚被创建，尚未进入就绪队列
     */
    NEW("新建"),
    
    /**
     * 就绪状态：进程已准备好运行，等待CPU分配
     */
    READY("就绪"),
    
    /**
     * 运行状态：进程正在CPU上执行
     */
    RUNNING("运行"),
    
    /**
     * 阻塞状态：进程因等待某事件（如I/O操作）而暂停执行
     */
    BLOCKED("阻塞"),
    
    /**
     * 终止状态：进程已完成执行或被强制终止
     */
    TERMINATED("终止");

    // 状态描述
    private final String description;

    /**
     * 构造函数
     * @param description 状态的中文描述
     */
    ProcessState(String description) {
        this.description = description;
    }

    /**
     * 获取状态描述
     * @return 状态的中文描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 重写toString方法，返回状态描述
     * @return 状态的中文描述
     */
    @Override
    public String toString() {
        return description;
    }
}