package com.cultplatform.repository;

import com.cultplatform.domain.Booking;
import com.cultplatform.domain.Center;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BookingRepository {


    private Map<String, Booking> bookingIds = new ConcurrentHashMap<>();

//    private Map<String, String> slotIdToBookingId = new ConcurrentHashMap<>();


    public void save(Booking booking) {
        bookingIds.put(booking.getId(), booking);
    }

    public Booking getBooking(String bookingId) {
        return Optional.ofNullable(bookingIds.get(bookingId))
                .orElseThrow(() -> new IllegalArgumentException("No Booking found with id: " + bookingId));
    }

    public List<String> getAllBookingIds() {
        return bookingIds.keySet().stream().toList();
    }

    public List<Booking> getAllBookings() {
        return bookingIds.values().stream().toList();
    }
}
