package com.os.simulator.deadlock;

import com.os.simulator.core.PCB;
import com.os.simulator.core.Resource;
import com.os.simulator.enums.ResourceType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 银行家算法实现类
 * 用于避免死锁的安全资源分配算法
 * 通过预先检查资源分配的安全性来防止系统进入不安全状态
 */
public class BankersAlgorithm {
    /** 系统中的所有资源 */
    private Map<ResourceType, Resource> resources;
    
    /** 系统中的所有进程 */
    private List<PCB> processes;

    /**
     * 构造函数，初始化银行家算法所需的数据结构
     */
    public BankersAlgorithm() {
        this.resources = new HashMap<>();
        this.processes = new ArrayList<>();
    }

    /**
     * 初始化系统资源
     * @param resourceMap 资源类型与数量的映射关系
     */
    public void initializeResources(Map<ResourceType, Integer> resourceMap) {
        for (Map.Entry<ResourceType, Integer> entry : resourceMap.entrySet()) {
            resources.put(entry.getKey(), new Resource(entry.getKey(), entry.getValue()));
        }
        System.out.println("\n[银行家算法] 系统资源初始化完成");
        displayResources();
    }

    /**
     * 添加进程到系统中
     * @param process 要添加的进程
     */
    public void addProcess(PCB process) {
        processes.add(process);
        System.out.println("[银行家算法] 添加进程: " + process.getName());
    }

    /**
     * 进程请求资源
     * @param process 请求资源的进程
     * @param request 请求的资源类型与数量映射
     * @return 如果资源分配成功返回true，否则返回false
     */
    public boolean requestResources(PCB process, Map<ResourceType, Integer> request) {
        System.out.println("\n[银行家算法] 进程 " + process.getName() + " 请求资源");

        // 1. 检查请求是否超过需求
        for (Map.Entry<ResourceType, Integer> entry : request.entrySet()) {
            ResourceType type = entry.getKey();
            int amount = entry.getValue();
            int need = process.getNeed().getOrDefault(type, 0);

            if (amount > need) {
                System.out.println("  拒绝: 请求量(" + amount + ")超过需求量(" + need + ") - " + type);
                return false;
            }
        }

        // 2. 检查是否有足够的可用资源
        for (Map.Entry<ResourceType, Integer> entry : request.entrySet()) {
            ResourceType type = entry.getKey();
            int amount = entry.getValue();
            Resource resource = resources.get(type);

            if (resource == null || amount > resource.getAvailable()) {
                System.out.println("  拒绝: 可用资源不足 - " + type);
                return false;
            }
        }

        // 3. 尝试分配（暂时）
        Map<ResourceType, Integer> originalAvailable = new HashMap<>();
        for (Map.Entry<ResourceType, Integer> entry : request.entrySet()) {
            ResourceType type = entry.getKey();
            int amount = entry.getValue();
            Resource resource = resources.get(type);

            originalAvailable.put(type, resource.getAvailable());
            resource.allocate(amount);
            process.allocateResource(type, amount);
        }

        // 4. 安全性检查
        if (isSafeState()) {
            System.out.println("  批准: 系统处于安全状态");
            displayAllocationMatrix();
            return true;
        } else {
            // 回滚分配
            System.out.println("  拒绝: 分配后系统将处于不安全状态");
            for (Map.Entry<ResourceType, Integer> entry : request.entrySet()) {
                ResourceType type = entry.getKey();
                int amount = entry.getValue();
                Resource resource = resources.get(type);

                resource.setAvailable(originalAvailable.get(type));
                process.releaseResource(type, amount);
            }
            return false;
        }
    }

    /**
     * 安全性检查算法
     * 检查当前系统状态是否为安全状态
     * @return 如果系统处于安全状态返回true，否则返回false
     */
    private boolean isSafeState() {
        System.out.println("\n  [安全性检查] 开始检查系统状态");

        // 工作向量（可用资源）
        Map<ResourceType, Integer> work = new HashMap<>();
        for (Map.Entry<ResourceType, Resource> entry : resources.entrySet()) {
            work.put(entry.getKey(), entry.getValue().getAvailable());
        }

        // 标记进程是否完成
        Map<Integer, Boolean> finish = new HashMap<>();
        for (PCB process : processes) {
            finish.put(process.getPid(), false);
        }

        // 安全序列
        List<PCB> safeSequence = new ArrayList<>();
        int count = 0;

        // 寻找安全序列
        while (count < processes.size()) {
            boolean found = false;

            for (PCB process : processes) {
                if (finish.get(process.getPid())) {
                    continue;
                }

                // 检查该进程的需求是否能被满足
                boolean canFinish = true;
                for (Map.Entry<ResourceType, Integer> entry : process.getNeed().entrySet()) {
                    ResourceType type = entry.getKey();
                    int need = entry.getValue();
                    int available = work.getOrDefault(type, 0);

                    if (need > available) {
                        canFinish = false;
                        break;
                    }
                }

                if (canFinish) {
                    // 该进程可以完成，回收其资源
                    for (Map.Entry<ResourceType, Integer> entry : process.getAllocation().entrySet()) {
                        ResourceType type = entry.getKey();
                        int allocated = entry.getValue();
                        work.put(type, work.get(type) + allocated);
                    }

                    finish.put(process.getPid(), true);
                    safeSequence.add(process);
                    count++;
                    found = true;

                    System.out.println("    进程 " + process.getName() + " 可以完成");
                }
            }

            if (!found) {
                System.out.println("  [安全性检查] 未找到安全序列，系统不安全！");
                return false;
            }
        }

        // 找到安全序列
        System.out.print("  [安全性检查] 找到安全序列: ");
        for (int i = 0; i < safeSequence.size(); i++) {
            System.out.print(safeSequence.get(i).getName());
            if (i < safeSequence.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("\n");

        return true;
    }

    /**
     * 进程释放资源
     * @param process 释放资源的进程
     * @param release 释放的资源类型与数量映射
     */
    public void releaseResources(PCB process, Map<ResourceType, Integer> release) {
        System.out.println("\n[银行家算法] 进程 " + process.getName() + " 释放资源");

        for (Map.Entry<ResourceType, Integer> entry : release.entrySet()) {
            ResourceType type = entry.getKey();
            int amount = entry.getValue();
            Resource resource = resources.get(type);

            if (resource != null) {
                resource.release(amount);
                process.releaseResource(type, amount);
                System.out.println("  释放 " + type + ": " + amount);
            }
        }

        displayResources();
    }

    /**
     * 显示系统资源状态
     */
    public void displayResources() {
        System.out.println("\n  系统资源状态:");
        for (Resource resource : resources.values()) {
            System.out.println("    " + resource);
        }
    }

    /**
     * 显示资源分配矩阵
     * 展示各进程的资源分配情况和需求情况
     */
    public void displayAllocationMatrix() {
        System.out.println("\n  资源分配矩阵:");
        System.out.println("  " + String.format("%-10s", "进程"));

        // 打印资源类型表头
        for (ResourceType type : resources.keySet()) {
            System.out.print(String.format("%-12s", type + "(分配/需求)"));
        }
        System.out.println();

        // 打印每个进程的分配和需求
        for (PCB process : processes) {
            System.out.print("  " + String.format("%-10s", process.getName()));

            for (ResourceType type : resources.keySet()) {
                int allocated = process.getAllocation().getOrDefault(type, 0);
                int need = process.getNeed().getOrDefault(type, 0);
                System.out.print(String.format("%-12s", allocated + "/" + need));
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * 死锁检测
     * 通过安全性检查来判断系统是否存在死锁风险
     * @return 可能发生死锁的进程列表
     */
    public List<PCB> detectDeadlock() {
        System.out.println("\n[银行家算法] 执行死锁检测");

        if (isSafeState()) {
            System.out.println("  系统安全，无死锁");
            return new ArrayList<>();
        } else {
            System.out.println("  警告: 检测到潜在死锁风险");
            // 返回可能死锁的进程
            List<PCB> deadlockedProcesses = new ArrayList<>();
            for (PCB process : processes) {
                if (process.getRemainingTime() > 0) {
                    deadlockedProcesses.add(process);
                }
            }
            return deadlockedProcesses;
        }
    }
}