package com.os.simulator.device.disk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 磁盘调度器
 * 负责接收磁盘请求并根据选定的算法执行调度
 */
public class DiskScheduler {
    private int currentTrack; // 当前磁头位置
    private List<DiskRequest> requestQueue; // 请求队列

    public DiskScheduler(int startTrack) {
        this.currentTrack = startTrack;
        this.requestQueue = new ArrayList<>();
    }

    /**
     * 添加访问请求
     */
    public void addRequest(int trackNumber) {
        requestQueue.add(new DiskRequest(trackNumber));
    }

    /**
     * 执行调度算法
     */
    public void execute(DiskAlgorithmType type) {
        System.out.println("\n========== 执行磁盘调度: " + type.getDescription() + " ==========");
        System.out.println("初始磁头位置: " + currentTrack);
        System.out.print("请求序列: " + requestQueue + "\n");
        System.out.println("--------------------------------------------------");

        // 复制一份队列，以免修改原始数据，方便多次演示不同算法
        List<DiskRequest> workQueue = new ArrayList<>(requestQueue);

        int totalMovement = 0;
        int startPos = currentTrack;

        switch (type) {
            case FCFS:
                totalMovement = runFCFS(workQueue, startPos);
                break;
            case SSTF:
                totalMovement = runSSTF(workQueue, startPos);
                break;
            case SCAN:
                totalMovement = runSCAN(workQueue, startPos, true); // 默认向磁道号增加的方向移动
                break;
            case CSCAN:
                totalMovement = runCSCAN(workQueue, startPos);
                break;
        }

        System.out.println("--------------------------------------------------");
        System.out.println("调度结束");
        System.out.println("总寻道长度: " + totalMovement);
        System.out.printf("平均寻道长度: %.2f\n", (double) totalMovement / requestQueue.size());
        System.out.println("==================================================\n");
    }

    // 1. 先来先服务 (FCFS)
    private int runFCFS(List<DiskRequest> queue, int current) {
        int total = 0;
        for (DiskRequest req : queue) {
            int next = req.getTrackNumber();
            int dist = Math.abs(next - current);
            System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
            total += dist;
            current = next;
        }
        return total;
    }

    // 2. 最短寻道时间优先 (SSTF)
    private int runSSTF(List<DiskRequest> queue, int current) {
        int total = 0;
        while (!queue.isEmpty()) {
            // 寻找距离当前位置最近的请求
            int finalCurrent = current;
            DiskRequest nearest = queue.stream()
                    .min(Comparator.comparingInt(req -> Math.abs(req.getTrackNumber() - finalCurrent)))
                    .orElse(null);

            if (nearest != null) {
                int next = nearest.getTrackNumber();
                int dist = Math.abs(next - current);
                System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
                total += dist;
                current = next;
                queue.remove(nearest);
            }
        }
        return total;
    }

    // 3. 扫描算法 (SCAN) - 电梯算法
    private int runSCAN(List<DiskRequest> queue, int current, boolean directionUp) {
        int total = 0;
        // 排序
        queue.sort(Comparator.comparingInt(DiskRequest::getTrackNumber));

        // 分割为左右两部分
        List<DiskRequest> left = new ArrayList<>();
        List<DiskRequest> right = new ArrayList<>();

        for (DiskRequest req : queue) {
            if (req.getTrackNumber() < current) {
                left.add(req);
            } else {
                right.add(req);
            }
        }

        // 如果向大号方向移动 (Right)
        if (directionUp) {
            // 处理右边 (从小到大)
            for (DiskRequest req : right) {
                int next = req.getTrackNumber();
                int dist = Math.abs(next - current);
                System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
                total += dist;
                current = next;
            }
            // 掉头处理左边 (从大到小，所以要反转left)
            Collections.reverse(left);
            for (DiskRequest req : left) {
                int next = req.getTrackNumber();
                int dist = Math.abs(next - current);
                System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
                total += dist;
                current = next;
            }
        } else {
            // 向小号方向移动逻辑类似，此处省略，演示默认方向即可
            // ...
        }
        return total;
    }

    // 4. 循环扫描算法 (C-SCAN)
    private int runCSCAN(List<DiskRequest> queue, int current) {
        int total = 0;
        queue.sort(Comparator.comparingInt(DiskRequest::getTrackNumber));

        List<DiskRequest> left = new ArrayList<>();
        List<DiskRequest> right = new ArrayList<>();

        for (DiskRequest req : queue) {
            if (req.getTrackNumber() < current) {
                left.add(req);
            } else {
                right.add(req);
            }
        }

        // 1. 先向外移动处理右边的请求
        for (DiskRequest req : right) {
            int next = req.getTrackNumber();
            int dist = Math.abs(next - current);
            System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
            total += dist;
            current = next;
        }

        // 2. 直接"跳"回最里面的请求（模拟磁头直接复位到最内侧，不计算中间的寻道时间或计算为大跳跃）
        // 标准C-SCAN定义中，复位过程不处理请求
        if (!left.isEmpty()) {
            // 从最内侧（最小磁道号）开始继续向外扫描
            // 注意：这里是否计算从最外侧跳回最内侧的距离视具体教材定义而定
            // 这里我们模拟复位过程，计算移动距离
            int next = left.get(0).getTrackNumber();
            int dist = Math.abs(next - current);
            System.out.printf("从 %d -> %d (循环回绕，移动距离: %d)\n", current, next, dist);
            total += dist;
            current = next;

            // 处理剩余的
            for (int i = 1; i < left.size(); i++) {
                next = left.get(i).getTrackNumber();
                dist = Math.abs(next - current);
                System.out.printf("从 %d -> %d (移动距离: %d)\n", current, next, dist);
                total += dist;
                current = next;
            }
        }

        return total;
    }
}