package com.cultplatform.domain.value;

import java.time.LocalDateTime;
import java.time.LocalTime;

public final class TimeRange {
    private final LocalDateTime start;
    private final LocalDateTime end; // half-open

    @Override
    public String toString() {
        return "TimeRange{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }

    public TimeRange(LocalDateTime start, LocalDateTime end) {
        this.start = start;
        this.end = end;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public static boolean overlaps(TimeRange timeRange1, TimeRange timeRange2) {
        return timeRange1.getStart().isBefore(timeRange2.getEnd())
                || timeRange2.getStart().isBefore(timeRange1.getEnd());
    }
}
