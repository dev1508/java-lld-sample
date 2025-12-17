package com.cultplatform.repository;

import com.cultplatform.domain.User;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    private Map<String, User> userIds = new ConcurrentHashMap<>();

    public void save(User user) {
        userIds.put(user.getId(), user);
    }

    public User getUser(String userId) {
        return Optional.ofNullable(userIds.get(userId))
                .orElseThrow(() -> new IllegalArgumentException("No User found with id: " + userId));
    }
}
