package com.os.simulator.device.disk;

import com.os.simulator.core.PCB;

/**
 * 磁盘请求类
 * 表示一个访问特定磁道的请求
 */
public class DiskRequest {
    private int trackNumber; // 目标磁道号
    private PCB process;     // 发起请求的进程（可选）

    public DiskRequest(int trackNumber) {
        this(trackNumber, null);
    }

    public DiskRequest(int trackNumber, PCB process) {
        this.trackNumber = trackNumber;
        this.process = process;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    @Override
    public String toString() {
        return String.valueOf(trackNumber);
    }
}