package com.os.simulator.sync;

import com.os.simulator.core.PCB;

import java.util.HashMap;
import java.util.Map;

/**
 * 进程同步管理类
 * 负责管理系统中的信号量，提供进程间的同步机制
 * 支持经典的同步问题如生产者-消费者问题、读者-写者问题等
 */
public class ProcessSync {
    /** 存储系统中所有信号量的映射 */
    private Map<String, Semaphore> semaphores;

    /**
     * 构造函数，初始化同步管理器
     */
    public ProcessSync() {
        this.semaphores = new HashMap<>();
    }

    /**
     * 创建新的信号量
     * @param name 信号量名称
     * @param initialValue 信号量初始值
     */
    public void createSemaphore(String name, int initialValue) {
        semaphores.put(name, new Semaphore(name, initialValue));
        System.out.println("[同步管理器] 创建信号量 " + name + ", 初始值: " + initialValue);
    }

    /**
     * 根据名称获取信号量
     * @param name 信号量名称
     * @return 对应的信号量对象，如果不存在则返回null
     */
    public Semaphore getSemaphore(String name) {
        return semaphores.get(name);
    }

    /**
     * 进程等待（P操作）信号量
     * @param process 执行P操作的进程
     * @param semaphoreName 信号量名称
     * @return 如果成功获取信号量返回true，否则进程被阻塞返回false
     */
    public boolean wait(PCB process, String semaphoreName) {
        Semaphore sem = semaphores.get(semaphoreName);
        if (sem != null) {
            return sem.P(process);
        }
        System.out.println("[同步管理器] 错误: 信号量 " + semaphoreName + " 不存在");
        return false;
    }

    /**
     * 进程释放（V操作）信号量
     * @param process 执行V操作的进程
     * @param semaphoreName 信号量名称
     * @return 被唤醒的进程，如果没有进程被唤醒则返回null
     */
    public PCB signal(PCB process, String semaphoreName) {
        Semaphore sem = semaphores.get(semaphoreName);
        if (sem != null) {
            return sem.V(process);
        }
        System.out.println("[同步管理器] 错误: 信号量 " + semaphoreName + " 不存在");
        return null;
    }

    /**
     * 显示所有信号量的状态
     */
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

    /**
     * 生产者-消费者问题示例
     * 创建解决生产者-消费者问题所需的信号量
     */
    public void producerConsumerExample() {
        createSemaphore("mutex", 1);      // 互斥信号量
        createSemaphore("empty", 5);      // 空槽位
        createSemaphore("full", 0);       // 满槽位

        System.out.println("\n[示例] 生产者-消费者问题信号量已创建");
    }

    /**
     * 读者-写者问题示例
     * 创建解决读者-写者问题所需的信号量
     */
    public void readerWriterExample() {
        createSemaphore("write", 1);      // 写互斥
        createSemaphore("mutex", 1);      // 读者计数互斥

        System.out.println("\n[示例] 读者-写者问题信号量已创建");
    }
}