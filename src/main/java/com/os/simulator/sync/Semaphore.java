package com.os.simulator.sync;

import com.os.simulator.core.PCB;
import java.util.LinkedList;
import java.util.Queue;

public class Semaphore {
    private int value;
    private Queue<PCB> waitingQueue;
    private String name;

    public Semaphore(String name, int initialValue) {
        this.name = name;
        this.value = initialValue;
        this.waitingQueue = new LinkedList<>();
    }

    // P操作 (wait/down)
    public synchronized boolean P(PCB process) {
        System.out.println("[信号量 " + name + "] 进程 " + process.getName() + " 请求P操作");

        value--;

        if (value < 0) {
            // 资源不足，进程阻塞
            waitingQueue.offer(process);
            System.out.println("[信号量 " + name + "] 资源不足，进程 " + process.getName() + " 阻塞");
            System.out.println("  当前信号量值: " + value + ", 等待队列长度: " + waitingQueue.size());
            return false;
        } else {
            System.out.println("[信号量 " + name + "] 进程 " + process.getName() + " 获得资源");
            System.out.println("  当前信号量值: " + value);
            return true;
        }
    }

    // V操作 (signal/up)
    public synchronized PCB V(PCB process) {
        System.out.println("[信号量 " + name + "] 进程 " + process.getName() + " 执行V操作");

        value++;

        if (value <= 0 && !waitingQueue.isEmpty()) {
            // 唤醒一个等待进程
            PCB wokenProcess = waitingQueue.poll();
            System.out.println("[信号量 " + name + "] 唤醒进程 " + wokenProcess.getName());
            System.out.println("  当前信号量值: " + value + ", 等待队列长度: " + waitingQueue.size());
            return wokenProcess;
        } else {
            System.out.println("[信号量 " + name + "] 释放资源");
            System.out.println("  当前信号量值: " + value);
            return null;
        }
    }

    public int getValue() {
        return value;
    }

    public int getWaitingCount() {
        return waitingQueue.size();
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("\n======== 信号量: " + name + " ========");
        System.out.println("当前值: " + value);
        System.out.println("等待进程数: " + waitingQueue.size());
        if (!waitingQueue.isEmpty()) {
            System.out.println("等待队列:");
            for (PCB pcb : waitingQueue) {
                System.out.println("  " + pcb.getName());
            }
        }
        System.out.println("========================\n");
    }
}