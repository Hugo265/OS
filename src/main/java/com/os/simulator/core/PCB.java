package com.os.simulator.core;

import com.os.simulator.enums.ProcessState;
import com.os.simulator.enums.ResourceType;

import java.util.HashMap;
import java.util.Map;

public class PCB {
    private static int nextPID = 1;

    private final int pid;
    private String name;
    private ProcessState state;
    private int priority;
    private int cpuTime;
    private int remainingTime;
    private int arrivalTime;
    private int waitingTime;
    private int turnaroundTime;
    private int timeQuantum;

    // 资源需求和分配
    private Map<ResourceType, Integer> maxNeed;      // 最大需求
    private Map<ResourceType, Integer> allocation;   // 已分配
    private Map<ResourceType, Integer> need;         // 还需要

    // 程序计数器和寄存器
    private int programCounter;
    private Map<String, Object> registers;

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

    // 设置资源需求
    public void setResourceNeed(ResourceType type, int max) {
        maxNeed.put(type, max);
        allocation.put(type, 0);
        need.put(type, max);
    }

    // 分配资源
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

    // 释放资源
    public void releaseResource(ResourceType type, int amount) {
        int currentAllocation = allocation.getOrDefault(type, 0);
        int currentNeed = need.getOrDefault(type, 0);

        allocation.put(type, Math.max(0, currentAllocation - amount));
        need.put(type, currentNeed + amount);
    }

    // Getters and Setters
    public int getPid() { return pid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ProcessState getState() { return state; }
    public void setState(ProcessState state) { this.state = state; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public int getCpuTime() { return cpuTime; }
    public void setCpuTime(int cpuTime) { this.cpuTime = cpuTime; }
    public int getRemainingTime() { return remainingTime; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }
    public int getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(int arrivalTime) { this.arrivalTime = arrivalTime; }
    public int getWaitingTime() { return waitingTime; }
    public void setWaitingTime(int waitingTime) { this.waitingTime = waitingTime; }
    public int getTurnaroundTime() { return turnaroundTime; }
    public void setTurnaroundTime(int turnaroundTime) { this.turnaroundTime = turnaroundTime; }
    public int getTimeQuantum() { return timeQuantum; }
    public void setTimeQuantum(int timeQuantum) { this.timeQuantum = timeQuantum; }
    public int getProgramCounter() { return programCounter; }
    public void setProgramCounter(int programCounter) { this.programCounter = programCounter; }

    public Map<ResourceType, Integer> getMaxNeed() { return new HashMap<>(maxNeed); }
    public Map<ResourceType, Integer> getAllocation() { return new HashMap<>(allocation); }
    public Map<ResourceType, Integer> getNeed() { return new HashMap<>(need); }

    @Override
    public String toString() {
        return String.format("PID:%d Name:%s State:%s Priority:%d Remaining:%d",
                pid, name, state, priority, remainingTime);
    }
}