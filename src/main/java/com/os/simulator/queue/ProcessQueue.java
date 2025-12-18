package com.os.simulator.queue;

import com.os.simulator.core.PCB;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 进程队列抽象基类
 * 提供进程队列的基本功能，包括入队、出队、查看队首元素等操作
 * 具体的队列类型（如就绪队列、阻塞队列）应继承此类并实现特定功能
 */
public abstract class ProcessQueue {
    /** 存储进程的队列 */
    public Queue<PCB> queue;
    
    /** 队列名称 */
    protected String name;

    /**
     * 构造函数
     * @param name 队列名称
     */
    public ProcessQueue(String name) {
        this.queue = new LinkedList<>();
        this.name = name;
    }

    /**
     * 添加进程到队列末尾
     * @param process 要添加的进程控制块
     */
    public void enqueue(PCB process) {
        queue.offer(process);
        System.out.println("[" + name + "] 进程 " + process.getName() + " 入队");
    }

    /**
     * 从队列头部移除并返回进程
     * @return 队列头部的进程，如果队列为空则返回null
     */
    public PCB dequeue() {
        PCB process = queue.poll();
        if (process != null) {
            System.out.println("[" + name + "] 进程 " + process.getName() + " 出队");
        }
        return process;
    }

    /**
     * 查看队列头部的进程但不移除
     * @return 队列头部的进程，如果队列为空则返回null
     */
    public PCB peek() {
        return queue.peek();
    }

    /**
     * 判断队列是否为空
     * @return 如果队列为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    /**
     * 获取队列中进程的数量
     * @return 队列中进程的数量
     */
    public int size() {
        return queue.size();
    }

    /**
     * 显示队列信息
     * 包括队列名称、大小以及队列中的所有进程
     */
    public void display() {
        System.out.println("\n======== " + name + " ========");
        System.out.println("队列长度: " + queue.size());
        if (!queue.isEmpty()) {
            System.out.println("队列内容:");
            for (PCB pcb : queue) {
                System.out.println("  " + pcb);
            }
        } else {
            System.out.println("队列为空");
        }
        System.out.println("========================\n");
    }

    /**
     * 获取队列名称
     * @return 队列名称
     */
    public String getName() {
        return name;
    }
}