package com.os.simulator.core;

import com.os.simulator.enums.ResourceType;

public class Resource {
    private final ResourceType type;
    private int total;
    private int available;

    public Resource(ResourceType type, int total) {
        this.type = type;
        this.total = total;
        this.available = total;
    }

    public boolean allocate(int amount) {
        if (amount <= available) {
            available -= amount;
            return true;
        }
        return false;
    }

    public void release(int amount) {
        available = Math.min(total, available + amount);
    }

    // Getters
    public ResourceType getType() { return type; }
    public int getTotal() { return total; }
    public int getAvailable() { return available; }

    public void setAvailable(int available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("%s: Total=%d, Available=%d", type, total, available);
    }
}