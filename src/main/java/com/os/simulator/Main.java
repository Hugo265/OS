package com.os.simulator;

import com.os.simulator.core.PCB;
import com.os.simulator.deadlock.BankersAlgorithm;
import com.os.simulator.device.disk.DiskAlgorithmType;
import com.os.simulator.device.disk.DiskScheduler;
import com.os.simulator.enums.ResourceType;
import com.os.simulator.scheduler.RoundRobinScheduler;
import com.os.simulator.sync.ProcessSync;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 操作系统模拟器主类
 * 提供了一个交互式的界面，用于演示各种操作系统概念
 * 包括进程调度、同步机制、死锁避免等
 */
public class Main {
    /**
     * 程序入口点
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    操作系统进程管理模拟器");
        System.out.println("========================================\n");

        Scanner scanner = new Scanner(System.in);

        // 演示菜单
        while (true) {
            System.out.println("\n请选择演示模块:");
            System.out.println("1. RR调度器演示");
            System.out.println("2. 信号量同步演示");
            System.out.println("3. 银行家算法演示");
            System.out.println("4. 综合演示");
            System.out.println("5. 磁盘调度算法演示");
            System.out.println("6. 综合演示");
            System.out.println("0. 退出");

            System.out.print("请选择: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    demonstrateRRScheduler();
                    break;
                case 2:
                    demonstrateSemaphore();
                    break;
                case 3:
                    demonstrateBankersAlgorithm();
                    break;
                case 4:
                    comprehensiveDemo();
                    break;
                case 5:
                    demonstrateDiskScheduling();
                    break;
                case 6:
                    comprehensiveDemo();
                    break;
                case 0:
                    System.out.println("\n感谢使用！再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重试");
            }
        }
    }

    /**
     * RR调度器演示
     * 演示轮转调度算法的工作原理
     */
    private static void demonstrateRRScheduler() {
        System.out.println("\n========== RR调度器演示 ==========\n");

        RoundRobinScheduler scheduler = new RoundRobinScheduler(3);

        // 创建进程
        PCB p1 = new PCB("P1", 1, 10);
        PCB p2 = new PCB("P2", 2, 5);
        PCB p3 = new PCB("P3", 3, 8);

        scheduler.addProcess(p1);
        scheduler.addProcess(p2);
        scheduler.addProcess(p3);

        scheduler.displaySchedulingInfo();
        scheduler.getReadyQueue().display();

        // 模拟执行
        System.out.println("\n开始模拟执行...\n");
        for (int i = 0; i < 30; i++) {
            scheduler.executeTimeSlice();

            if (scheduler.getReadyQueue().isEmpty() &&
                    scheduler.getCurrentProcess() == null) {
                System.out.println("\n所有进程执行完毕！");
                break;
            }
        }

        scheduler.displaySchedulingInfo();
    }

    /**
     * 信号量演示
     * 演示信号量在进程同步中的应用
     */
    private static void demonstrateSemaphore() {
        System.out.println("\n========== 信号量同步演示 ==========\n");

        ProcessSync sync = new ProcessSync();

        // 生产者-消费者问题
        sync.producerConsumerExample();

        PCB producer1 = new PCB("生产者1", 1, 10);
        PCB producer2 = new PCB("生产者2", 1, 10);
        PCB consumer1 = new PCB("消费者1", 1, 10);
        PCB consumer2 = new PCB("消费者2", 1, 10);

        System.out.println("\n模拟生产者-消费者操作:\n");

        // 生产者生产
        System.out.println("--- 生产者1 生产 ---");
        sync.wait(producer1, "empty");
        sync.wait(producer1, "mutex");
        System.out.println("  [生产者1] 正在生产...");
        sync.signal(producer1, "mutex");
        sync.signal(producer1, "full");

        // 消费者消费
        System.out.println("\n--- 消费者1 消费 ---");
        sync.wait(consumer1, "full");
        sync.wait(consumer1, "mutex");
        System.out.println("  [消费者1] 正在消费...");
        sync.signal(consumer1, "mutex");
        sync.signal(consumer1, "empty");

        sync.displayAllSemaphores();
    }

    /**
     * 银行家算法演示
     * 演示银行家算法如何避免死锁
     */
    private static void demonstrateBankersAlgorithm() {
        System.out.println("\n========== 银行家算法演示 ==========\n");

        BankersAlgorithm banker = new BankersAlgorithm();

        // 初始化系统资源
        Map<ResourceType, Integer> systemResources = new HashMap<>();
        systemResources.put(ResourceType.CPU, 10);
        systemResources.put(ResourceType.MEMORY, 5);
        systemResources.put(ResourceType.IO_DEVICE, 7);
        banker.initializeResources(systemResources);

        // 创建进程并设置最大需求
        PCB p0 = new PCB("P0", 1, 10);
        p0.setResourceNeed(ResourceType.CPU, 7);
        p0.setResourceNeed(ResourceType.MEMORY, 5);
        p0.setResourceNeed(ResourceType.IO_DEVICE, 3);

        PCB p1 = new PCB("P1", 2, 10);
        p1.setResourceNeed(ResourceType.CPU, 3);
        p1.setResourceNeed(ResourceType.MEMORY, 2);
        p1.setResourceNeed(ResourceType.IO_DEVICE, 2);

        PCB p2 = new PCB("P2", 3, 10);
        p2.setResourceNeed(ResourceType.CPU, 9);
        p2.setResourceNeed(ResourceType.MEMORY, 0);
        p2.setResourceNeed(ResourceType.IO_DEVICE, 2);

        PCB p3 = new PCB("P3", 4, 10);
        p3.setResourceNeed(ResourceType.CPU, 2);
        p3.setResourceNeed(ResourceType.MEMORY, 2);
        p3.setResourceNeed(ResourceType.IO_DEVICE, 2);

        PCB p4 = new PCB("P4", 5, 10);
        p4.setResourceNeed(ResourceType.CPU, 4);
        p4.setResourceNeed(ResourceType.MEMORY, 3);
        p4.setResourceNeed(ResourceType.IO_DEVICE, 3);

        banker.addProcess(p0);
        banker.addProcess(p1);
        banker.addProcess(p2);
        banker.addProcess(p3);
        banker.addProcess(p4);

        // 初始分配
        Map<ResourceType, Integer> request1 = new HashMap<>();
        request1.put(ResourceType.CPU, 0);
        request1.put(ResourceType.MEMORY, 1);
        request1.put(ResourceType.IO_DEVICE, 0);
        banker.requestResources(p0, request1);

        Map<ResourceType, Integer> request2 = new HashMap<>();
        request2.put(ResourceType.CPU, 2);
        request2.put(ResourceType.MEMORY, 0);
        request2.put(ResourceType.IO_DEVICE, 0);
        banker.requestResources(p1, request2);

        Map<ResourceType, Integer> request3 = new HashMap<>();
        request3.put(ResourceType.CPU, 3);
        request3.put(ResourceType.MEMORY, 0);
        request3.put(ResourceType.IO_DEVICE, 2);
        banker.requestResources(p2, request3);

        Map<ResourceType, Integer> request4 = new HashMap<>();
        request4.put(ResourceType.CPU, 2);
        request4.put(ResourceType.MEMORY, 1);
        request4.put(ResourceType.IO_DEVICE, 1);
        banker.requestResources(p3, request4);

        Map<ResourceType, Integer> request5 = new HashMap<>();
        request5.put(ResourceType.CPU, 0);
        request5.put(ResourceType.MEMORY, 0);
        request5.put(ResourceType.IO_DEVICE, 2);
        banker.requestResources(p4, request5);

        // P1请求额外资源（安全）
        Map<ResourceType, Integer> p1Request = new HashMap<>();
        p1Request.put(ResourceType.CPU, 1);
        p1Request.put(ResourceType.MEMORY, 0);
        p1Request.put(ResourceType.IO_DEVICE, 2);
        banker.requestResources(p1, p1Request);

        // P4请求额外资源（可能不安全）
        Map<ResourceType, Integer> p4Request = new HashMap<>();
        p4Request.put(ResourceType.CPU, 3);
        p4Request.put(ResourceType.MEMORY, 3);
        p4Request.put(ResourceType.IO_DEVICE, 0);
        banker.requestResources(p4, p4Request);

        // 死锁检测
        banker.detectDeadlock();
    }

    /**
     * 综合演示
     * 演示多个操作系统组件协同工作的场景
     */
    private static void comprehensiveDemo() {
        System.out.println("\n========== 综合演示 ==========\n");
        System.out.println("演示场景: 多进程协作与资源管理\n");

        // 1. 创建调度器
        RoundRobinScheduler scheduler = new RoundRobinScheduler(2);

        // 2. 创建同步管理器
        ProcessSync sync = new ProcessSync();
        sync.createSemaphore("resource", 2);

        // 3. 创建银行家算法
        BankersAlgorithm banker = new BankersAlgorithm();
        Map<ResourceType, Integer> resources = new HashMap<>();
        resources.put(ResourceType.CPU, 5);
        resources.put(ResourceType.MEMORY, 3);
        banker.initializeResources(resources);

        // 4. 创建进程
        PCB p1 = new PCB("任务A", 1, 6);
        p1.setResourceNeed(ResourceType.CPU, 3);
        p1.setResourceNeed(ResourceType.MEMORY, 2);

        PCB p2 = new PCB("任务B", 2, 4);
        p2.setResourceNeed(ResourceType.CPU, 2);
        p2.setResourceNeed(ResourceType.MEMORY, 1);

        // 5. 添加到各个管理器
        scheduler.addProcess(p1);
        scheduler.addProcess(p2);
        banker.addProcess(p1);
        banker.addProcess(p2);

        System.out.println("\n--- 初始状态 ---");
        scheduler.displaySchedulingInfo();
        banker.displayAllocationMatrix();

        // 6. 模拟执行
        System.out.println("\n--- 开始执行 ---");
        for (int i = 0; i < 6; i++) {
            System.out.println("\n=== 时间片 " + (i + 1) + " ===");
            scheduler.executeTimeSlice();

            if (i == 2) {
                // P1请求资源
                Map<ResourceType, Integer> req = new HashMap<>();
                req.put(ResourceType.CPU, 2);
                req.put(ResourceType.MEMORY, 1);
                banker.requestResources(p1, req);
            }
        }

        System.out.println("\n--- 最终状态 ---");
        scheduler.displaySchedulingInfo();
        sync.displayAllSemaphores();
        banker.displayAllocationMatrix();
    }


    private static void demonstrateDiskScheduling() {
        System.out.println("\n========== 磁盘调度算法演示 ==========\n");

        // 默认初始磁头位置
        int startTrack = 53;
        DiskScheduler scheduler = new DiskScheduler(startTrack);

        // 添加一组经典的测试数据 (例如: 98, 183, 37, 122, 14, 124, 65, 67)
        int[] requests = {98, 183, 37, 122, 14, 124, 65, 67};
        for (int req : requests) {
            scheduler.addRequest(req);
        }

        System.out.println("演示数据已加载: [98, 183, 37, 122, 14, 124, 65, 67]");
        System.out.println("初始磁头位置: " + startTrack);

        // 依次演示所有算法
        scheduler.execute(DiskAlgorithmType.FCFS);
        scheduler.execute(DiskAlgorithmType.SSTF);
        scheduler.execute(DiskAlgorithmType.SCAN);
        scheduler.execute(DiskAlgorithmType.CSCAN);
    }
}