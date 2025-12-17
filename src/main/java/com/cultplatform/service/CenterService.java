package com.cultplatform.service;

import com.cultplatform.domain.Activity;
import com.cultplatform.domain.ActivitySlot;
import com.cultplatform.domain.Booking;
import com.cultplatform.domain.Center;
import com.cultplatform.domain.User;
import com.cultplatform.domain.enums.ActivityType;
import com.cultplatform.domain.enums.TimeOfDay;
import com.cultplatform.domain.value.Location;
import com.cultplatform.domain.value.TimeRange;
import com.cultplatform.repository.ActivityRepository;
import com.cultplatform.repository.ActivitySlotRepository;
import com.cultplatform.repository.CenterRepository;
import com.cultplatform.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static com.cultplatform.utils.HelperMethods.generateRandomUUID;

public class CenterService {

    private final UserRepository userRepository;
    private final CenterRepository centerRepository;
    private final ActivityRepository activityRepository;
    private final ActivitySlotRepository activitySlotRepository;

    private final BookingService bookingService;

    public CenterService(
            UserRepository userRepository,
            CenterRepository centerRepository,
            ActivityRepository activityRepository,
            ActivitySlotRepository activitySlotRepository, BookingService bookingService
    ) {
        this.userRepository = userRepository;
        this.centerRepository = centerRepository;
        this.activityRepository = activityRepository;
        this.activitySlotRepository = activitySlotRepository;
        this.bookingService = bookingService;
    }


    // ---- USER ----
    public User createUser(String name) {
        User user = new User(generateRandomUUID(), name);
        userRepository.save(user);
        System.out.println("New User: " + user);
        return user;
    }

    // ---- CENTER ----
    public Center createCenter(String name, Location location) {
        Center center = new Center(generateRandomUUID(), name, location);
        centerRepository.save(center);
        System.out.println("New Center: " + center);
        return center;
    }

    public List<Center> getCenters(Location userLocation, ActivityType type, LocalDateTime dateTime) {

        List<Center> allCenters = centerRepository.getAllCenters();

        return allCenters.stream()
                .filter(center -> Location.distance(userLocation, center.getLocation()) < 5)
                .filter(center -> filterCenterWithType(center, type))
                .filter(center -> filterCenterWithTimeOfDay(center, dateTime))
                .toList();
    }

    // ---- ACTIVITY ----
    public Activity createActivity(String name, String centerId, ActivityType type) {
        Center center = centerRepository.getCenter(centerId);

        Activity activity = new Activity(generateRandomUUID(), name, centerId, type);
        activityRepository.save(activity);

        center.addActivity(activity.getId());

        System.out.println("New Activity: " + activity + " added in Center: " + center);
        return activity;
    }

    // ---- ACTIVITY SLOT ----
    public ActivitySlot createActivitySlot(String activityId, TimeRange timeRange, int capacity) {
        Activity activity = activityRepository.getActivity(activityId);

        ActivitySlot activitySlot = new ActivitySlot(generateRandomUUID(), activityId, timeRange, capacity);
        activitySlotRepository.save(activitySlot);

        activity.addSlot(activitySlot.getId());

        System.out.println("New Activity Time Slot: " + activitySlot + " added for Activity: " + activity);
        return activitySlot;
    }

    public void pauseActivitySlot(String activitySlotId) {
        ActivitySlot activitySlot = activitySlotRepository.getActivitySlot(activitySlotId);

        activitySlot.pauseSlot();

        bookingService.cancelAllBookingsForSlot(activitySlotId);
    }

    public void resumeActivitySlot(String activitySlotId) {
        ActivitySlot activitySlot = activitySlotRepository.getActivitySlot(activitySlotId);

        activitySlot.resumeSlot();

//        bookingService.cancelAllBookingsForSlot(activitySlotId);
    }


    // ---- HELPERS ----
    private boolean filterCenterWithType(Center center, ActivityType type) {
        List<String> activityIds = center.getActivityIds();

        for (String activityId: activityIds) {
            Activity activity;
            try {
                activity = activityRepository.getActivity(activityId);
            } catch (Exception e) {
                return false;
            }

            if (Objects.equals(type, activity.getType())) {
                return true;
            }
        }

        return false;
    }

    private boolean filterCenterWithTimeOfDay(Center center, LocalDateTime dateTime) {
        List<String> activityIds = center.getActivityIds();

        for (String activityId: activityIds) {
            Activity activity;
            try {
                activity = activityRepository.getActivity(activityId);
            } catch (Exception e) {
                return false;
            }

            for (String slotId : activity.getSlotIds()) {
                ActivitySlot slot;
                try {
                    slot = activitySlotRepository.getActivitySlot(slotId);
                } catch (Exception e) {
                    return false;
                }

                TimeOfDay queriedTimeSlot = TimeOfDay.of(dateTime.toLocalTime());
                TimeOfDay slotTime = TimeOfDay.of(slot.getTimeRange().getStart().toLocalTime());

                if (Objects.equals(queriedTimeSlot, slotTime)) {
                    return true;
                }
            }
        }
        return false;
    }


}
