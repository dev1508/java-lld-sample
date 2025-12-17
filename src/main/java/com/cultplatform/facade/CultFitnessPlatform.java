package com.cultplatform.facade;

import com.cultplatform.domain.Activity;
import com.cultplatform.domain.ActivitySlot;
import com.cultplatform.domain.Booking;
import com.cultplatform.domain.Center;
import com.cultplatform.domain.User;
import com.cultplatform.domain.enums.ActivityType;
import com.cultplatform.domain.value.Location;
import com.cultplatform.domain.value.TimeRange;
import com.cultplatform.repository.ActivityRepository;
import com.cultplatform.repository.ActivitySlotRepository;
import com.cultplatform.repository.BookingRepository;
import com.cultplatform.repository.CenterRepository;
import com.cultplatform.repository.UserRepository;
import com.cultplatform.service.BookingService;
import com.cultplatform.service.CenterService;

import java.time.LocalDateTime;
import java.util.List;

public class CultFitnessPlatform {

    private UserRepository userRepository = new UserRepository();
    private CenterRepository centerRepository = new CenterRepository();
    private ActivityRepository activityRepository = new ActivityRepository();
    private BookingRepository bookingRepository = new BookingRepository();
    private ActivitySlotRepository activitySlotRepository = new ActivitySlotRepository();

    private BookingService bookingService = new BookingService(userRepository, activitySlotRepository, bookingRepository);
    private CenterService centerService = new CenterService(userRepository, centerRepository, activityRepository, activitySlotRepository, bookingService);

    public User createUser(String name) {
        return centerService.createUser(name);
    }

    public Center createCenter(String name, Location location) {
        return centerService.createCenter(name, location);
    }

    public List<Center> getAllCenters(Location userLocation, ActivityType type, LocalDateTime dateTime) {
        return centerService.getCenters(userLocation, type, dateTime);
    }

    public Activity createActivity(String name, String centerId, ActivityType type) {
        return centerService.createActivity(name, centerId, type);
    }

    public ActivitySlot createActivitySlot(String activityId, TimeRange timeRange, int capacity) {
        return centerService.createActivitySlot(activityId, timeRange, capacity);
    }

    public Booking createBooking(String userId, String slotId) {
        return bookingService.createBooking(userId, slotId);
    }

    public void cancelBooking(String bookingId) {
        bookingService.cancelBooking(bookingId);
    }

    public void pauseActivitySlot(String activitySlotId) {
        centerService.pauseActivitySlot(activitySlotId);
    }

    public void resumeActivitySlot(String activitySlotId) {
        centerService.resumeActivitySlot(activitySlotId);
    }

    public void getAllBookings() {
        List<Booking> bookingList = bookingRepository.getAllBookings();
        System.out.println("All bookings: " + bookingList);
    }

    public void getAllCenters() {
        List<Center> centerList = centerRepository.getAllCenters();
        System.out.println("All centers: " + centerList);
    }






}
