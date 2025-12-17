package com.cultplatform.repository;

import com.cultplatform.domain.Activity;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ActivityRepository {

    private Map<String, Activity> activityIds = new ConcurrentHashMap<>();


    public void save(Activity activity) {
        activityIds.put(activity.getId(), activity);
    }

    public Activity getActivity(String activityId) {
        return Optional.ofNullable(activityIds.get(activityId))
                .orElseThrow(() -> new IllegalArgumentException("No Activity found with id: " + activityId));
    }
}
