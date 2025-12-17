package com.os.simulator.queue;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;
import java.util.HashMap;
import java.util.Map;

public class BlockedQueue extends ProcessQueue {
    private Map<Integer, String> blockReasons;

    public BlockedQueue() {
        super("阻塞队列");
        this.blockReasons = new HashMap<>();
    }

    public void enqueue(PCB process, String reason) {
        process.setState(ProcessState.BLOCKED);
        blockReasons.put(process.getPid(), reason);
        super.enqueue(process);
        System.out.println("  阻塞原因: " + reason);
    }

    @Override
    public PCB dequeue() {
        PCB process = super.dequeue();
        if (process != null) {
            blockReasons.remove(process.getPid());
        }
        return process;
    }

    public String getBlockReason(int pid) {
        return blockReasons.get(pid);
    }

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