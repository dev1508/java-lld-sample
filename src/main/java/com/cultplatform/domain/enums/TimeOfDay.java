package com.cultplatform.domain.enums;

import java.time.LocalTime;

public enum TimeOfDay {
    MORNING,
    AFTERNOON,
    EVENING,
    NIGHT;

    public static TimeOfDay of(LocalTime time) {
        int hour = time.getHour();

        if (hour >= 6 && hour < 12) return MORNING;
        if (hour >= 12 && hour < 17) return AFTERNOON;
        if (hour >= 17 && hour < 20) return EVENING;
        return NIGHT;

    }
}
