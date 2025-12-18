package com.os.simulator.scheduler;

import com.os.simulator.core.PCB;
import com.os.simulator.queue.BlockedQueue;
import com.os.simulator.queue.ReadyQueue;

/**
 * 调度器抽象基类
 * 定义了进程调度器的基本框架和通用功能
 * 具体的调度算法（如轮转调度）应继承此类并实现具体的调度逻辑
 */
public abstract class Scheduler {
    /** 就绪队列，存储已准备好运行的进程 */
    protected ReadyQueue readyQueue;
    
    /** 阻塞队列，存储因等待资源等原因被阻塞的进程 */
    protected BlockedQueue blockedQueue;
    
    /** 当前正在运行的进程 */
    protected PCB currentProcess;
    
    /** 当前系统时间 */
    protected int currentTime;

    /**
     * 构造函数，初始化调度器的基本组件
     */
    public Scheduler() {
        this.readyQueue = new ReadyQueue(false);
        this.blockedQueue = new BlockedQueue();
        this.currentProcess = null;
        this.currentTime = 0;
    }

    /**
     * 添加新进程到就绪队列
     * @param process 要添加的新进程
     */
    public void addProcess(PCB process) {
        process.setArrivalTime(currentTime);
        readyQueue.enqueue(process);
    }

    /**
     * 调度算法接口
     * 由具体调度器实现，负责从就绪队列中选择下一个要执行的进程
     */
    public abstract void schedule();

    /**
     * 执行一个时间片的接口
     * 由具体调度器实现，处理当前运行进程的执行逻辑
     */
    public abstract void executeTimeSlice();

    /**
     * 显示调度器当前状态信息的接口
     * 由具体调度器实现，用于展示调度器相关信息
     */
    public abstract void displaySchedulingInfo();

    /**
     * 获取就绪队列
     * @return 就绪队列实例
     */
    public ReadyQueue getReadyQueue() {
        return readyQueue;
    }

    /**
     * 获取阻塞队列
     * @return 阻塞队列实例
     */
    public BlockedQueue getBlockedQueue() {
        return blockedQueue;
    }

    /**
     * 获取当前运行的进程
     * @return 当前运行的进程，如果没有则返回null
     */
    public PCB getCurrentProcess() {
        return currentProcess;
    }

    /**
     * 获取当前系统时间
     * @return 当前系统时间
     */
    public int getCurrentTime() {
        return currentTime;
    }
}