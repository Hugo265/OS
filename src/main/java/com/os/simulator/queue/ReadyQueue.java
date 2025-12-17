package com.os.simulator.queue;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;
import java.util.PriorityQueue;
import java.util.Comparator;

public class ReadyQueue extends ProcessQueue {
    private boolean usePriority;

    public ReadyQueue(boolean usePriority) {
        super("就绪队列");
        this.usePriority = usePriority;

        if (usePriority) {
            // 使用优先级队列
            this.queue = new PriorityQueue<>(Comparator.comparingInt(PCB::getPriority).reversed());
        }
    }

    @Override
    public void enqueue(PCB process) {
        process.setState(ProcessState.READY);
        super.enqueue(process);
    }

    // 按优先级获取进程
    public PCB getHighestPriority() {
        if (usePriority && !queue.isEmpty()) {
            return dequeue();
        }
        return null;
    }
}