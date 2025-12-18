package com.os.simulator.queue;

import com.os.simulator.core.PCB;
import com.os.simulator.enums.ProcessState;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 就绪队列类
 * 用于存储已准备好运行但尚未获得CPU的进程
 * 支持普通队列和优先级队列两种模式
 */
public class ReadyQueue extends ProcessQueue {
    /** 是否使用优先级调度 */
    private boolean usePriority;

    /**
     * 构造函数
     * @param usePriority 是否启用优先级调度，true表示使用优先级队列，false表示使用普通队列
     */
    public ReadyQueue(boolean usePriority) {
        super("就绪队列");
        this.usePriority = usePriority;

        if (usePriority) {
            // 使用优先级队列，按进程优先级降序排列
            this.queue = new PriorityQueue<>(Comparator.comparingInt(PCB::getPriority).reversed());
        }
    }

    /**
     * 重写父类的入队方法，将进程状态设置为就绪状态
     * @param process 要加入就绪队列的进程
     */
    @Override
    public void enqueue(PCB process) {
        process.setState(ProcessState.READY);
        super.enqueue(process);
    }

    /**
     * 获取并移除优先级最高的进程
     * 仅在启用优先级调度时有效
     * @return 优先级最高的进程，如果队列为空或未启用优先级调度则返回null
     */
    public PCB getHighestPriority() {
        if (usePriority && !queue.isEmpty()) {
            return dequeue();
        }
        return null;
    }
}