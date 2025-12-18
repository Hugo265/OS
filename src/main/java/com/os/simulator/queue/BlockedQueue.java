package com.os.simulator.queue;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;

import java.util.HashMap;
import java.util.Map;

/**
 * 阻塞队列类
 * 用于存储因等待资源或其他条件而被阻塞的进程
 * 继承自ProcessQueue基类，增加了对阻塞原因的跟踪功能
 */
public class BlockedQueue extends ProcessQueue {
    /** 存储进程PID与其阻塞原因映射关系的Map */
    private Map<Integer, String> blockReasons;

    /**
     * 构造函数，创建一个名为"阻塞队列"的阻塞队列实例
     */
    public BlockedQueue() {
        super("阻塞队列");
        this.blockReasons = new HashMap<>();
    }

    /**
     * 将进程加入阻塞队列，并记录阻塞原因
     * @param process 被阻塞的进程
     * @param reason 阻塞原因描述
     */
    public void enqueue(PCB process, String reason) {
        process.setState(ProcessState.BLOCKED);
        blockReasons.put(process.getPid(), reason);
        super.enqueue(process);
        System.out.println("  阻塞原因: " + reason);
    }

    /**
     * 重写父类的出队方法，在移除进程的同时也清除其阻塞原因记录
     * @return 从队列中移除的进程，如果队列为空则返回null
     */
    @Override
    public PCB dequeue() {
        PCB process = super.dequeue();
        if (process != null) {
            blockReasons.remove(process.getPid());
        }
        return process;
    }

    /**
     * 获取指定进程的阻塞原因
     * @param pid 进程ID
     * @return 阻塞原因描述，如果未找到则返回null
     */
    public String getBlockReason(int pid) {
        return blockReasons.get(pid);
    }

    /**
     * 重写父类的显示方法，增加显示每个进程的阻塞原因
     */
    @Override
    public void display() {
        System.out.println("\n======== " + name + " ========");
        System.out.println("队列长度: " + queue.size());
        if (!queue.isEmpty()) {
            System.out.println("队列内容:");
            for (PCB pcb : queue) {
                String reason = blockReasons.get(pcb.getPid());
                System.out.println("  " + pcb + " | 原因: " + reason);
            }
        } else {
            System.out.println("队列为空");
        }
        System.out.println("========================\n");
    }
}