package com.os.simulator.scheduler;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;

/**
 * Round Robin（轮转）调度器实现类
 * RR调度算法是一种基于时间片的抢占式调度算法，每个进程被分配一个固定的时间片，
 * 当时间片用完时，即使进程未完成也需要让出CPU，回到就绪队列末尾等待下一次调度
 */
public class RoundRobinScheduler extends Scheduler {
    // 时间片大小
    private int timeQuantum;
    // 当前剩余时间片
    private int quantumRemaining;

    /**
     * 构造函数
     * @param timeQuantum 每个进程分配的时间片大小
     */
    public RoundRobinScheduler(int timeQuantum) {
        super();
        this.timeQuantum = timeQuantum;
        this.quantumRemaining = timeQuantum;
    }

    /**
     * 调度方法：从就绪队列中选择下一个要执行的进程
     * 如果当前没有运行的进程且就绪队列不为空，则取出队首进程执行
     */
    @Override
    public void schedule() {
        // 如果当前没有运行进程，从就绪队列取一个
        if (currentProcess == null && !readyQueue.isEmpty()) {
            currentProcess = readyQueue.dequeue();
            currentProcess.setState(ProcessState.RUNNING);
            quantumRemaining = timeQuantum;
            System.out.println("\n[调度器] 进程 " + currentProcess.getName() + " 开始运行");
        }
    }

    /**
     * 执行一个时间片的方法
     * 处理当前运行进程的执行逻辑，包括时间片耗尽和进程完成的情况
     */
    @Override
    public void executeTimeSlice() {
        if (currentProcess == null) {
            schedule();
            if (currentProcess == null) {
                System.out.println("[时间 " + currentTime + "] 系统空闲");
                currentTime++;
                return;
            }
        }

        // 执行一个时间单位
        currentProcess.setCpuTime(currentProcess.getCpuTime() + 1);
        currentProcess.setRemainingTime(currentProcess.getRemainingTime() - 1);
        quantumRemaining--;
        currentTime++;

        System.out.println(String.format("[时间 %d] 进程 %s 执行中 | 剩余时间:%d | 时间片剩余:%d",
                currentTime, currentProcess.getName(),
                currentProcess.getRemainingTime(), quantumRemaining));

        // 检查进程是否完成
        if (currentProcess.getRemainingTime() <= 0) {
            currentProcess.setState(ProcessState.TERMINATED);
            currentProcess.setTurnaroundTime(currentTime - currentProcess.getArrivalTime());
            System.out.println("\n[调度器] 进程 " + currentProcess.getName() + " 执行完成");
            System.out.println("  周转时间: " + currentProcess.getTurnaroundTime());
            System.out.println("  等待时间: " + currentProcess.getWaitingTime());
            currentProcess = null;
            quantumRemaining = timeQuantum;
            schedule();
        }
        // 检查时间片是否用完
        else if (quantumRemaining <= 0) {
            System.out.println("\n[调度器] 进程 " + currentProcess.getName() + " 时间片用完，重新入队");
            currentProcess.setState(ProcessState.READY);
            readyQueue.enqueue(currentProcess);
            currentProcess = null;
            quantumRemaining = timeQuantum;
            schedule();
        }

        // 更新就绪队列中进程的等待时间
        for (PCB pcb : readyQueue.queue) {
            pcb.setWaitingTime(pcb.getWaitingTime() + 1);
        }
    }

    /**
     * 显示调度器当前状态信息
     * 包括调度算法类型、时间片大小、当前时间、运行进程等信息
     */
    @Override
    public void displaySchedulingInfo() {
        System.out.println("\n========== 调度器状态 ==========");
        System.out.println("调度算法: 轮转调度 (RR)");
        System.out.println("时间片大小: " + timeQuantum);
        System.out.println("当前时间: " + currentTime);

        if (currentProcess != null) {
            System.out.println("当前运行进程: " + currentProcess.getName());
            System.out.println("时间片剩余: " + quantumRemaining);
        } else {
            System.out.println("当前运行进程: 无");
        }

        System.out.println("就绪队列大小: " + readyQueue.size());
        System.out.println("阻塞队列大小: " + blockedQueue.size());
        System.out.println("==============================\n");
    }

    /**
     * 设置时间片大小
     * @param timeQuantum 新的时间片大小
     */
    public void setTimeQuantum(int timeQuantum) {
        this.timeQuantum = timeQuantum;
    }
}