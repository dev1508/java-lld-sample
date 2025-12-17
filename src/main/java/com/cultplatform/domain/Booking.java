package com.cultplatform.domain;

import com.cultplatform.domain.enums.BookingStatus;

public class Booking {
    private final String id;
    private final String userId;
    private final String slotId;

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", slotId='" + slotId + '\'' +
                ", status=" + status +
                '}';
    }

    private BookingStatus status;

    public Booking(String id, String userId, String slotId) {
        this.id = id;
        this.userId = userId;
        this.slotId = slotId;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getSlotId() {
        return slotId;
    }

    public BookingStatus getStatus() {
        return status;
    }




}
