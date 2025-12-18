package com.os.simulator.core;

import com.os.simulator.enums.ResourceType;

/**
 * 资源类
 * 表示系统中的各类资源，包括总数量和可用数量
 */
public class Resource {
    // 资源类型
    private final ResourceType type;
    // 资源总数
    private int total;
    // 可用资源数
    private int available;

    /**
     * 构造函数，创建一个新的资源实例
     * @param type 资源类型
     * @param total 资源总数
     */
    public Resource(ResourceType type, int total) {
        this.type = type;
        this.total = total;
        this.available = total;
    }

    /**
     * 分配资源
     * @param amount 请求分配的数量
     * @return 分配成功返回true，资源不足返回false
     */
    public boolean allocate(int amount) {
        if (amount <= available) {
            available -= amount;
            return true;
        }
        return false;
    }

    /**
     * 释放资源
     * @param amount 释放的资源数量
     */
    public void release(int amount) {
        available = Math.min(total, available + amount);
    }

    // Getters
    public ResourceType getType() {
        return type;
    }

    public int getTotal() {
        return total;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    /**
     * 重写toString方法，提供资源信息的字符串表示
     * @return 包含资源关键信息的字符串
     */
    @Override
    public String toString() {
        return String.format("%s: Total=%d, Available=%d", type, total, available);
    }
}