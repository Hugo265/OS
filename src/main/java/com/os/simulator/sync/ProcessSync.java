package com.os.simulator.sync;

import com.os.simulator.core.PCB;
import java.util.HashMap;
import java.util.Map;

public class ProcessSync {
    private Map<String, Semaphore> semaphores;

    public ProcessSync() {
        this.semaphores = new HashMap<>();
    }

    // 创建信号量
    public void createSemaphore(String name, int initialValue) {
        semaphores.put(name, new Semaphore(name, initialValue));
        System.out.println("[同步管理器] 创建信号量 " + name + ", 初始值: " + initialValue);
    }

    // 获取信号量
    public Semaphore getSemaphore(String name) {
        return semaphores.get(name);
    }

    // 进程请求资源
    public boolean wait(PCB process, String semaphoreName) {
        Semaphore sem = semaphores.get(semaphoreName);
        if (sem != null) {
            return sem.P(process);
        }
        System.out.println("[同步管理器] 错误: 信号量 " + semaphoreName + " 不存在");
        return false;
    }

    // 进程释放资源
    public PCB signal(PCB process, String semaphoreName) {
        Semaphore sem = semaphores.get(semaphoreName);
        if (sem != null) {
            return sem.V(process);
        }
        System.out.println("[同步管理器] 错误: 信号量 " + semaphoreName + " 不存在");
        return null;
    }

    // 显示所有信号量状态
    public void displayAllSemaphores() {
        System.out.println("\n========== 所有信号量状态 ==========");
        if (semaphores.isEmpty()) {
            System.out.println("没有创建任何信号量");
        } else {
            for (Semaphore sem : semaphores.values()) {
                sem.display();
            }
        }
        System.out.println("==================================\n");
    }

    // 生产者-消费者问题示例
    public void producerConsumerExample() {
        createSemaphore("mutex", 1);      // 互斥信号量
        createSemaphore("empty", 5);      // 空槽位
        createSemaphore("full", 0);       // 满槽位

        System.out.println("\n[示例] 生产者-消费者问题信号量已创建");
    }

    // 读者-写者问题示例
    public void readerWriterExample() {
        createSemaphore("write", 1);      // 写互斥
        createSemaphore("mutex", 1);      // 读者计数互斥

        System.out.println("\n[示例] 读者-写者问题信号量已创建");
    }
}