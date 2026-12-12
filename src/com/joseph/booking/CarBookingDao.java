package com.joseph.booking;

import java.util.UUID;

public interface CarBookingDao {
    CarBooking[] fetchCarBookings();

    CarBooking cancelCarBooking(UUID bookingID);

    CarBooking createCarBooking(CarBooking carBooking);
}
