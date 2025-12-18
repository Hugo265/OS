package com.os.simulator.core;

import com.os.simulator.enums.ProcessState;
import com.os.simulator.enums.ResourceType;

import java.util.HashMap;
import java.util.Map;

/**
 * 进程控制块（Process Control Block）类
 * 用于表示和管理进程的所有信息，包括进程状态、资源需求、时间统计等
 */
public class PCB {
    // 下一个进程ID，用于自动生成唯一的PID
    private static int nextPID = 1;

    // 进程基本信息
    private final int pid;           // 进程标识符
    private String name;             // 进程名称
    private ProcessState state;      // 进程状态
    private int priority;            // 进程优先级
    
    // 时间相关属性
    private int cpuTime;             // 已使用的CPU时间
    private int remainingTime;       // 剩余执行时间
    private int arrivalTime;         // 到达时间
    private int waitingTime;         // 等待时间
    private int turnaroundTime;      // 周转时间
    private int timeQuantum;         // 时间片
    
    // 资源需求和分配
    private Map<ResourceType, Integer> maxNeed;      // 最大需求
    private Map<ResourceType, Integer> allocation;   // 已分配
    private Map<ResourceType, Integer> need;         // 还需要

    // 程序计数器和寄存器
    private int programCounter;                      // 程序计数器
    private Map<String, Object> registers;           // 寄存器集合

    /**
     * 构造函数，创建一个新的进程控制块
     * @param name 进程名称
     * @param priority 进程优先级
     * @param burstTime 进程所需的CPU执行时间（突发时间）
     */
    public PCB(String name, int priority, int burstTime) {
        this.pid = nextPID++;
        this.name = name;
        this.state = ProcessState.NEW;
        this.priority = priority;
        this.cpuTime = 0;
        this.remainingTime = burstTime;
        this.arrivalTime = 0;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.timeQuantum = 0;
        this.programCounter = 0;

        this.maxNeed = new HashMap<>();
        this.allocation = new HashMap<>();
        this.need = new HashMap<>();
        this.registers = new HashMap<>();
    }

    /**
     * 设置资源需求
     * @param type 资源类型
     * @param max 最大需求量
     */
    public void setResourceNeed(ResourceType type, int max) {
        maxNeed.put(type, max);
        allocation.put(type, 0);
        need.put(type, max);
    }

    /**
     * 分配资源给进程
     * @param type 资源类型
     * @param amount 分配数量
     * @return 分配成功返回true，否则返回false
     */
    public boolean allocateResource(ResourceType type, int amount) {
        int currentAllocation = allocation.getOrDefault(type, 0);
        int currentNeed = need.getOrDefault(type, 0);

        if (amount > currentNeed) {
            return false;
        }

        allocation.put(type, currentAllocation + amount);
        need.put(type, currentNeed - amount);
        return true;
    }

    /**
     * 释放进程占用的资源
     * @param type 资源类型
     * @param amount 释放数量
     */
    public void releaseResource(ResourceType type, int amount) {
        int currentAllocation = allocation.getOrDefault(type, 0);
        int currentNeed = need.getOrDefault(type, 0);

        allocation.put(type, Math.max(0, currentAllocation - amount));
        need.put(type, currentNeed + amount);
    }

    // Getters and Setters
    public int getPid() {
        return pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProcessState getState() {
        return state;
    }

    public void setState(ProcessState state) {
        this.state = state;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getCpuTime() {
        return cpuTime;
    }

    public void setCpuTime(int cpuTime) {
        this.cpuTime = cpuTime;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(int remainingTime) {
        this.remainingTime = remainingTime;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public void setTurnaroundTime(int turnaroundTime) {
        this.turnaroundTime = turnaroundTime;
    }

    public int getTimeQuantum() {
        return timeQuantum;
    }

    public void setTimeQuantum(int timeQuantum) {
        this.timeQuantum = timeQuantum;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setProgramCounter(int programCounter) {
        this.programCounter = programCounter;
    }

    public Map<ResourceType, Integer> getMaxNeed() {
        return new HashMap<>(maxNeed);
    }

    public Map<ResourceType, Integer> getAllocation() {
        return new HashMap<>(allocation);
    }

    public Map<ResourceType, Integer> getNeed() {
        return new HashMap<>(need);
    }

    /**
     * 重写toString方法，提供进程信息的字符串表示
     * @return 包含进程关键信息的字符串
     */
    @Override
    public String toString() {
        return String.format("PID:%d Name:%s State:%s Priority:%d Remaining:%d",
                pid, name, state, priority, remainingTime);
    }
}