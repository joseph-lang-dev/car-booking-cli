package com.joseph.booking;

import com.joseph.car.Car;
import com.joseph.car.CarDao;
import com.joseph.user.User;
import com.joseph.user.UserDao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class CarBookingService {
    private CarDao carDao = new CarDao();
    private CarBookingDao carBookingDao = new CarBookingDao();

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        User user = UserDao.findUser(userId);
        if (user == null) throw new IllegalArgumentException("User is required");

        Car car = carDao.findCar(carId);
        if (car == null) throw new IllegalArgumentException("Car not found");

        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("Start date needs to be before end date");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date cannot be before today");

        }


        // get all current bookings
        CarBooking[] currentBookings = carBookingDao.getBookings();

        // check if active booking holds this car
        for (CarBooking carBooking : currentBookings) {
            if (carBooking.getCarId().equals(carId) && carBooking.getBookingStatus() == Status.ACTIVE) {
                throw new IllegalArgumentException("Car is not available");
            }
        }

        // count days
        long numOfDays = ChronoUnit.DAYS.between(startDate, endDate);

        // calc price
        double price = car.getPricePerDay() * numOfDays;

        CarBooking newBooking = new CarBooking(UUID.randomUUID(), userId, startDate, endDate, price, LocalDateTime.now(), Status.ACTIVE, carId);

        CarBooking savedBooking = carBookingDao.createCarBooking(newBooking);

        return savedBooking;

    }

    public Car[] fetchAvailableCars() {
        return carBookingDao.getAvailableCars();
    }

    public CarBooking[] fetchUserBookings(UUID userId) {
        return carBookingDao.getUserBookings(userId);
    }

    public CarBooking[] fetchAllBookings() {
        return carBookingDao.getCarBookings();
    }

    public CarBooking deleteCar(String bookingId) {
        CarBooking res = carBookingDao.deleteCarBooking(UUID.fromString(bookingId));
        return res;
    }


}
