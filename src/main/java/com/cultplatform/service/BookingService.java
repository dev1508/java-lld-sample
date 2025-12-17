package com.cultplatform.service;

import com.cultplatform.domain.ActivitySlot;
import com.cultplatform.domain.Booking;
import com.cultplatform.domain.User;
import com.cultplatform.domain.enums.BookingStatus;
import com.cultplatform.domain.value.TimeRange;
import com.cultplatform.repository.ActivitySlotRepository;
import com.cultplatform.repository.BookingRepository;
import com.cultplatform.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

import static com.cultplatform.utils.HelperMethods.generateRandomUUID;

public class BookingService {

    private final UserRepository userRepository;
    private final ActivitySlotRepository activitySlotRepository;
    private final BookingRepository bookingRepository;

    private NotificationService notificationService = new NotificationService();

    public BookingService(UserRepository userRepository, ActivitySlotRepository activitySlotRepository, BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.activitySlotRepository = activitySlotRepository;
        this.bookingRepository = bookingRepository;
    }

    // ---- BOOKING ----
    public Booking createBooking(String userId, String slotId) {
        Booking booking = new Booking(generateRandomUUID(), userId, slotId);

        ActivitySlot slot = activitySlotRepository.getActivitySlot(slotId);

        if (slot.isPause()) {
            throw new IllegalArgumentException("Slot is paused. No booking possible for now.");
        }

        List<Booking> bookingList = bookingRepository.getAllBookings();

        int currentSlotBookingCount = bookingList.stream()
                .filter(b ->
                        Objects.equals(slotId, b.getSlotId())
                                && Objects.equals(b.getStatus(), BookingStatus.CONFIRMED))
                .toList().size();

        if (currentSlotBookingCount < slot.getCapacity()) {
            if (checkUserBookingOverlap(userId, slot.getTimeRange())) {
                throw new IllegalArgumentException("An existing booking overlaps");
            }
            booking.setStatus(BookingStatus.CONFIRMED);
        } else {
            booking.setStatus(BookingStatus.WAITLISTED);
            slot.addToWaitlist(userId);
        }
        bookingRepository.save(booking);

        notificationService.sendNotification(userId, slotId);

        System.out.println("New Booking: " + booking);
        return booking;
    }

    public void cancelBooking(String bookingId) {

        Booking booking = bookingRepository.getBooking(bookingId);

        ActivitySlot slot = activitySlotRepository.getActivitySlot(booking.getSlotId());

        LocalDateTime now = LocalDateTime.now();

        LocalDateTime slotStartTime = slot.getTimeRange().getStart();

        if (now.isAfter(slotStartTime.minusMinutes(15))) {
            throw new IllegalArgumentException("Booking cannot be cancelled.");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        System.out.println("Booking with Id: " + bookingId + " cancelled.");

        promoteFromWaitlist(slot);
    }

    public void cancelAllBookingsForSlot(String slotId) {

        List<Booking> bookingList = bookingRepository.getAllBookings();

        for (Booking b : bookingList) {
            if (Objects.equals(b.getSlotId(), slotId) && Objects.equals(b.getStatus(), BookingStatus.CONFIRMED)) {
                b.setStatus(BookingStatus.CANCELLED);
            }
        }
    }

    private void promoteFromWaitlist(ActivitySlot slot) {
        if (slot.getWaitlistedUserIds().isEmpty()) {
            return;
        }

        String firstUserId = slot.getWaitlistedUserIds().poll();

        System.out.println("Promoting User with Id: " + firstUserId);

        List<Booking> bookingList = bookingRepository.getAllBookings();
        List<Booking> firstUserBookingIds = bookingList.stream()
                .filter(
                        b ->
                                Objects.equals(b.getUserId(), firstUserId) &&
                                        Objects.equals(b.getSlotId(), slot.getId()) &&
                                        Objects.equals(b.getStatus(), BookingStatus.WAITLISTED)
                )
                .toList();

        if (firstUserBookingIds.size() != 1) {
            throw new IllegalArgumentException("Cannot promote");
        }

        String bookingId = firstUserBookingIds.getFirst().getId();
        Booking booking = bookingRepository.getBooking(bookingId);

        booking.setStatus(BookingStatus.CONFIRMED);
    }

    private boolean checkUserBookingOverlap(String userId, TimeRange timeRange) {

        List<Booking> bookingListOfUser = bookingRepository.getAllBookings().stream()
                .filter(b -> Objects.equals(b.getUserId(), userId)
                        && Objects.equals(b.getStatus(), BookingStatus.CONFIRMED)).toList();


        for (Booking booking : bookingListOfUser) {
            ActivitySlot slot = activitySlotRepository.getActivitySlot(booking.getSlotId());

            if (TimeRange.overlaps(slot.getTimeRange(), timeRange)) {
                System.out.println("Booking: " + booking + " overlaps");
                return true;
            }
        }

        return false;
    }

}
