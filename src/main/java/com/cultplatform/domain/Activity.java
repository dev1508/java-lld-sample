package com.cultplatform.domain;

import com.cultplatform.domain.enums.ActivityType;

import java.util.ArrayList;
import java.util.List;

public class Activity {
    private final String id;
    private final String name;
    private final String centerId;
    private final ActivityType type;

    private final List<String> slotIds = new ArrayList<>();

    @Override
    public String toString() {
        return "Activity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", centerId='" + centerId + '\'' +
                ", type=" + type +
                ", slotIds=" + slotIds +
                '}';
    }

    public Activity(String id, String name, String centerId, ActivityType type) {
        this.id = id;
        this.name = name;
        this.centerId = centerId;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCenterId() {
        return centerId;
    }

    public ActivityType getType() {
        return type;
    }

    public List<String> getSlotIds() {
        return slotIds;
    }

    public void addSlot(String slotId) {
        this.slotIds.add(slotId);
    }
}
