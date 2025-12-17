package com.cultplatform.demo;

import com.cultplatform.domain.Activity;
import com.cultplatform.domain.ActivitySlot;
import com.cultplatform.domain.Booking;
import com.cultplatform.domain.Center;
import com.cultplatform.domain.User;
import com.cultplatform.domain.enums.ActivityType;
import com.cultplatform.domain.value.Location;
import com.cultplatform.domain.value.TimeRange;
import com.cultplatform.facade.CultFitnessPlatform;

import java.time.LocalDateTime;

public class TestCase1 {

    public static void run(CultFitnessPlatform platform) {
        User u1 = platform.createUser("u1");
        User u2 = platform.createUser("u2");
        User u3 = platform.createUser("u3");

        Center c1 = platform.createCenter("c1", new Location(10, 20));

        Activity a1 = platform.createActivity("a1", c1.getId(), ActivityType.YOGA);
//        Activity a2 = platform.createActivity("a2", c1.getId(), ActivityType.HRX);

        ActivitySlot s1 = platform.createActivitySlot(
                a1.getId(),
                new TimeRange(
                        LocalDateTime.now().plusDays(10),
                        LocalDateTime.now().plusDays(10).plusHours(1)
                ),
                2
        );
//        ActivitySlot s2 = platform.createActivitySlot(
//                a1.getId(),
//                new TimeRange(
//                        LocalDateTime.now().plusDays(11).plusHours(1),
//                        LocalDateTime.now().plusDays(11).plusHours(2)
//                ),
//                3
//        );

        Booking b1 = platform.createBooking(u1.getId(), s1.getId());
        Booking b2 = platform.createBooking(u2.getId(), s1.getId());
        Booking b3 = platform.createBooking(u3.getId(), s1.getId());

        platform.cancelBooking(b1.getId());

        platform.getAllBookings();

        platform.pauseActivitySlot(s1.getId());

        platform.getAllBookings();








    }
}
