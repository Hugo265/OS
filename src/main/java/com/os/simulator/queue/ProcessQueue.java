package com.os.simulator.queue;

import com.os.simulator.core.PCB;
import java.util.LinkedList;
import java.util.Queue;

public abstract class ProcessQueue {
    public Queue<PCB> queue;
    protected String name;

    public ProcessQueue(String name) {
        this.queue = new LinkedList<>();
        this.name = name;
    }

    // 添加进程 - 可被子类重写
    public void enqueue(PCB process) {
        queue.offer(process);
        System.out.println("[" + name + "] 进程 " + process.getName() + " 入队");
    }

    // 移除进程
    public PCB dequeue() {
        PCB process = queue.poll();
        if (process != null) {
            System.out.println("[" + name + "] 进程 " + process.getName() + " 出队");
        }
        return process;
    }

    // 查看队首进程
    public PCB peek() {
        return queue.peek();
    }

    // 判断队列是否为空
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // 获取队列大小
    public int size() {
        return queue.size();
    }

    // 显示队列信息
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

    public String getName() {
        return name;
    }
}