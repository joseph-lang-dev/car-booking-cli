package com.joseph.booking;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingDao {
    private static CarBooking[] carBookings = new CarBooking[50];
    private static int nextAvailableIndex = 0;


    public CarBooking[] getCarBookings() {
        int nonNullBookingsCount = 0;

        for (CarBooking booking : carBookings) {
            if (booking != null) {
                nonNullBookingsCount++;
            }
        }

        CarBooking[] bookings = new CarBooking[nonNullBookingsCount];
        int curIndex = 0;

        for (CarBooking booking : carBookings) {
            if (booking == null) {
                break;
            }
            bookings[curIndex] = booking;
            curIndex++;
        }
        return bookings;
    }

    public CarBooking cancelCarBooking(UUID bookingId) {
        int indexToUpdate = -1;
        int carBookingsLength = getCarBookings().length;
        for (int i = 0; i < carBookingsLength; i++) {
            if (carBookings[i].getBookingId().equals(bookingId)) {
                indexToUpdate = i;
                break;
            }
        }

        if (indexToUpdate == -1) {
            throw new IllegalArgumentException("Booking ID does not exist");
        }

        carBookings[indexToUpdate].setStatus(BookingStatus.CANCELLED);

        return carBookings[indexToUpdate];

    }

    public CarBooking createCarBooking(CarBooking booking) {
        if (nextAvailableIndex == carBookings.length) {
            CarBooking[] res = Arrays.copyOf(carBookings, carBookings.length * 2);
            carBookings = res;
        }
        carBookings[nextAvailableIndex] = booking;
        nextAvailableIndex++;


        return booking;


    }


}
