package com.os.simulator.scheduler;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;

public class RoundRobinScheduler extends Scheduler {
    private int timeQuantum;
    private int quantumRemaining;

    public RoundRobinScheduler(int timeQuantum) {
        super();
        this.timeQuantum = timeQuantum;
        this.quantumRemaining = timeQuantum;
    }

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

    public void setTimeQuantum(int timeQuantum) {
        this.timeQuantum = timeQuantum;
    }
}