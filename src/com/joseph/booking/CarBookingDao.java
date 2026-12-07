package com.joseph.booking;

import com.joseph.car.Car;
import com.joseph.car.CarDao;

import java.util.Arrays;
import java.util.UUID;

public class CarBookingDao {
    private static CarBooking[] carBookings = {};
    private CarDao carDao = new CarDao();


    public CarBooking[] getBookings() {
        return carBookings;
    }

    public Car[] getAvailableCars() {
        Car[] available = {};
        for (Car car : carDao.getAllCars()) {
            boolean isBooked = false;
            for (CarBooking carBooking : carBookings) {
                if (car.getCarId().equals(carBooking.getCarId()) && carBooking.getBookingStatus() == Status.ACTIVE) {
                    isBooked = true;
                }
            }
            if (!isBooked) {
                available = Arrays.copyOf(available, available.length + 1);
                available[available.length - 1] = car;
            }
        }
        return available;
    }

    public CarBooking[] getUserBookings(UUID userId) {
        CarBooking[] bookings = {};
        boolean userHasBookings = false;

        for (CarBooking booking : carBookings) {
            if (booking.getUserId().equals(userId)) {
                userHasBookings = true;
                break;
            }
        }

        if (!userHasBookings) {
            throw new IllegalArgumentException("User has no bookings");
        }

        for (CarBooking booking : carBookings) {
            boolean isRegisteredToUser = false;
            if (booking.getUserId().equals(userId)) {
                isRegisteredToUser = true;
            }
            if (isRegisteredToUser) {
                bookings = Arrays.copyOf(bookings, bookings.length + 1);
                bookings[bookings.length - 1] = booking;
            }
        }
        return bookings;

    }

    public CarBooking[] getCarBookings() {
        return carBookings;
    }

    public CarBooking deleteCarBooking(UUID bookingId) {
        int indexToRemove = -1;
        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i].getBookingId().equals(bookingId)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            throw new IllegalArgumentException("Booking ID does not exist");
        }

        CarBooking[] res = Arrays.copyOf(carBookings, carBookings.length - 1);


        CarBooking bookingRemoved = carBookings[indexToRemove];


        int next = 0;
        for (int i = 0; i < carBookings.length; i++) {
            if (i != indexToRemove) {
                res[next] = carBookings[i];
                next++;
            }
        }

        carBookings = res;
        return bookingRemoved;


    }

    public CarBooking createCarBooking(CarBooking booking) {


        CarBooking[] res = Arrays.copyOf(carBookings, carBookings.length + 1);
        res[carBookings.length] = booking;

        carBookings = res;

        return booking;


    }


}
