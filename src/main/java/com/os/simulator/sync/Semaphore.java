package com.os.simulator.sync;

import com.os.simulator.core.PCB;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 信号量类
 * 实现了经典的信号量机制，用于进程间的同步与互斥
 * 支持P操作（wait）和V操作（signal）
 */
public class Semaphore {
    /** 信号量的值 */
    private int value;
    
    /** 等待该信号量的进程队列 */
    private Queue<PCB> waitingQueue;
    
    /** 信号量名称 */
    private String name;

    /**
     * 构造函数
     * @param name 信号量名称
     * @param initialValue 信号量初始值
     */
    public Semaphore(String name, int initialValue) {
        this.name = name;
        this.value = initialValue;
        this.waitingQueue = new LinkedList<>();
    }

    /**
     * P操作（wait操作）
     * 尝试获取信号量，如果无法获取则将进程加入等待队列
     * @param process 执行P操作的进程
     * @return 如果成功获取信号量返回true，否则进程被阻塞返回false
     */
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

    /**
     * V操作（signal操作）
     * 释放信号量，如果有进程在等待则唤醒其中一个进程
     * @param process 执行V操作的进程
     * @return 被唤醒的进程，如果没有进程被唤醒则返回null
     */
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

    /**
     * 获取信号量当前值
     * @return 信号量的当前值
     */
    public int getValue() {
        return value;
    }

    /**
     * 获取等待该信号量的进程数量
     * @return 等待队列中的进程数量
     */
    public int getWaitingCount() {
        return waitingQueue.size();
    }

    /**
     * 获取信号量名称
     * @return 信号量名称
     */
    public String getName() {
        return name;
    }

    /**
     * 显示信号量状态
     * 包括信号量名称、当前值以及等待队列中的进程
     */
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