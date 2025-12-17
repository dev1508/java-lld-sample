package com.cultplatform.repository;

import com.cultplatform.domain.ActivitySlot;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ActivitySlotRepository {

    private Map<String, ActivitySlot> activitySlotIds = new ConcurrentHashMap<>();


    public void save(ActivitySlot activitySlot) {
        activitySlotIds.put(activitySlot.getId(), activitySlot);
    }

    public ActivitySlot getActivitySlot(String activitySlotId) {
        return Optional.ofNullable(activitySlotIds.get(activitySlotId))
                .orElseThrow(() -> new IllegalArgumentException("No ActivitySlot found with id: " + activitySlotId));
    }
}
