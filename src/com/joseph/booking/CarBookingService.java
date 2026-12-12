package com.joseph.booking;

import com.joseph.car.Car;
import com.joseph.car.CarService;
import com.joseph.user.User;
import com.joseph.user.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

//import com.joseph.user.UserDao;

public class CarBookingService {
    private CarBookingDao carBookingDao = new CarBookingDataAccessService();
    private UserService userService = new UserService();
    private CarService carService = new CarService();

    public CarBooking bookCar(UUID userID, UUID carID, LocalDate startDate, LocalDate endDate) {
        User searchedUser = userService.findUser(userID);
        if (searchedUser == null) throw new IllegalArgumentException("User is required");

        Car searchedCar = carService.findCar(carID);
        if (searchedCar == null) throw new IllegalArgumentException("Car not found");

        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("Start date needs to be before end date");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date cannot be before today");

        }


        // get all current bookings
        CarBooking[] currentBookings = carBookingDao.fetchCarBookings();

        // check if active booking holds this car
        for (CarBooking carBooking : currentBookings) {
            if (carBooking.getCarId().equals(searchedCar.getCarId()) && carBooking.getBookingStatus().equals(BookingStatus.ACTIVE)) {
                throw new IllegalArgumentException("Car is not available");
            }
        }

        // count days
        long numOfDays = ChronoUnit.DAYS.between(startDate, endDate);

        // calc price
        BigDecimal price = searchedCar.getPricePerDay().multiply(BigDecimal.valueOf(numOfDays));


        CarBooking newBooking = new CarBooking(UUID.randomUUID(), searchedUser, startDate, endDate, price, LocalDateTime.now(), BookingStatus.ACTIVE, searchedCar);

        CarBooking savedBooking = carBookingDao.createCarBooking(newBooking);

        return savedBooking;

    }

    public Car[] getAvailableCars() {
        Car[] cars = carService.fetchAllCars();

        int availableCount = 0;
        for (Car car : cars) {
            if (!isCarBooked(car)) {
                availableCount++;
            }
        }

        Car[] available = new Car[availableCount];
        int curIndex = 0;
        for (Car car : cars) {
            if (!isCarBooked(car)) {
                available[curIndex] = car;
                curIndex++;
            }
        }

        return available;

    }

    public Car[] getAllAvailableElectricCars() {
        Car[] cars = carService.fetchAllCars();

        int electricCarCount = 0;
        for (Car car : cars) {
            if (car.isElectric() && !isCarBooked(car)) {
                electricCarCount++;
            }
        }

        Car[] electricCars = new Car[electricCarCount];
        int curIndex = 0;
        for (Car car : cars) {
            if (car.isElectric() && !isCarBooked(car)) {
                electricCars[curIndex] = car;
                curIndex++;
            }
        }

        return electricCars;
    }

    public CarBooking[] fetchUserBookings(UUID userID) {
        User user = userService.findUser(userID);


        if (user == null) {
            throw new IllegalArgumentException("User does not exist");
        }


        return getUserBookings(userID);
    }

    public CarBooking[] fetchAllBookings() {
        CarBooking[] bookings = carBookingDao.fetchCarBookings();
        return bookings;
    }

    public CarBooking cancelBooking(String bookingId) {
        CarBooking res = carBookingDao.cancelCarBooking(UUID.fromString(bookingId));
        return res;
    }

    private CarBooking[] getUserBookings(UUID userID) {
        CarBooking[] carBookings = fetchAllBookings();
        boolean userHasBookings = false;
        int bookingCount = 0;

        for (CarBooking booking : carBookings) {
            if (booking.getUserId().equals(userID)) {
                userHasBookings = true;
                break;
            }
        }

        if (!userHasBookings) {
            return new CarBooking[0];
        }

        for (CarBooking booking : carBookings) {
            boolean isRegisteredToUser = false;
            if (booking.getUserId().equals(userID)) {
                isRegisteredToUser = true;
            }
            if (isRegisteredToUser) {
                bookingCount++;
            }
        }

        CarBooking[] bookings = new CarBooking[bookingCount];
        int curIndex = 0;
        for (CarBooking booking : carBookings) {
            boolean isRegisteredToUser = false;
            if (booking.getUserId().equals(userID)) {
                isRegisteredToUser = true;
            }
            if (isRegisteredToUser) {
                bookings[curIndex] = booking;
                curIndex++;
            }
        }


        return bookings;

    }

    private boolean isCarBooked(Car car) {
        for (CarBooking carBooking : carBookingDao.fetchCarBookings()) {
            if (car.getCarId().equals(carBooking.getCarId()) && carBooking.getBookingStatus().equals(BookingStatus.ACTIVE)) {
                return true;
            }
        }
        return false;
    }


}
