package com.os.simulator.scheduler;

import com.os.simulator.core.PCB;
import com.os.simulator.queue.ReadyQueue;
import com.os.simulator.queue.BlockedQueue;

public abstract class Scheduler {
    protected ReadyQueue readyQueue;
    protected BlockedQueue blockedQueue;
    protected PCB currentProcess;
    protected int currentTime;

    public Scheduler() {
        this.readyQueue = new ReadyQueue(false);
        this.blockedQueue = new BlockedQueue();
        this.currentProcess = null;
        this.currentTime = 0;
    }

    // 添加新进程
    public void addProcess(PCB process) {
        process.setArrivalTime(currentTime);
        readyQueue.enqueue(process);
    }

    // 调度算法 - 由子类实现
    public abstract void schedule();

    // 执行一个时间片
    public abstract void executeTimeSlice();

    // 显示调度信息
    public abstract void displaySchedulingInfo();

    public ReadyQueue getReadyQueue() { return readyQueue; }
    public BlockedQueue getBlockedQueue() { return blockedQueue; }
    public PCB getCurrentProcess() { return currentProcess; }
    public int getCurrentTime() { return currentTime; }
}