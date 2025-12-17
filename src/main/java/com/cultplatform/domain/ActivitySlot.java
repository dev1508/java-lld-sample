package com.cultplatform.domain;

import com.cultplatform.domain.value.TimeRange;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

public class ActivitySlot {
    private final String id;
    private final String activityId;
    private final TimeRange timeRange;
    private final int capacity;

    private boolean pause = false;

    private ReentrantLock lock;

    private Queue<String> waitlistedUserIds = new ArrayDeque<>();

    public ActivitySlot(String id, String activityId, TimeRange timeRange, int capacity) {
        if (timeRange.getStart().getHour() < 6 || timeRange.getEnd().getHour() > 21) {
            throw new IllegalArgumentException("The earliest and latest slot can be 6 AM and 9 PM respectively.");
        }
        this.id = id;
        this.activityId = activityId;
        this.timeRange = timeRange;
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public String getActivityId() {
        return activityId;
    }

    public TimeRange getTimeRange() {
        return timeRange;
    }

    @Override
    public String toString() {
        return "ActivitySlot{" +
                "id='" + id + '\'' +
                ", activityId='" + activityId + '\'' +
                ", timeRange=" + timeRange +
                ", capacity=" + capacity +
                ", pause=" + pause +
                ", waitlistedUserIds=" + waitlistedUserIds +
                '}';
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isPause() {
        return pause;
    }

    public void pauseSlot() {
        this.pause = true;
    }

    public void resumeSlot() {
        this.pause = false;
    }

    public Queue<String> getWaitlistedUserIds() {
        return waitlistedUserIds;
    }

    public void addToWaitlist(String userId) {
        this.waitlistedUserIds.add(userId);
    }
}
