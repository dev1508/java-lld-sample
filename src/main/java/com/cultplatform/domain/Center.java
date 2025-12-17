package com.cultplatform.domain;

import com.cultplatform.domain.value.Location;

import java.util.ArrayList;
import java.util.List;

public class Center {
    @Override
    public String toString() {
        return "Center{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location=" + location +
                ", activityIds=" + activityIds +
                '}';
    }

    private final String id;
    private final String name;
    private final Location location;

    private final List<String> activityIds = new ArrayList<>();

    public Center(String id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public List<String> getActivityIds() {
        return activityIds;
    }

    public void addActivity(String activityId) {
        this.activityIds.add(activityId);
    }
}
