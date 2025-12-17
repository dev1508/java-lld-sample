package com.cultplatform.repository;

import com.cultplatform.domain.Center;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CenterRepository {

    private Map<String, Center> centerIds = new ConcurrentHashMap<>();


    public void save(Center center) {
        centerIds.put(center.getId(), center);
    }

    public Center getCenter(String centerId) {
        return Optional.ofNullable(centerIds.get(centerId))
                .orElseThrow(() -> new IllegalArgumentException("No Center found with id: " + centerId));
    }

    public List<String> getAllCenterIds() {
        return centerIds.keySet().stream().toList();
    }

    public List<Center> getAllCenters() {
        return centerIds.values().stream().toList();
    }
}
