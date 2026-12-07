package com.joseph;

import com.joseph.booking.CarBooking;
import com.joseph.booking.CarBookingService;
import com.joseph.car.Car;
import com.joseph.car.CarService;
import com.joseph.user.User;
import com.joseph.user.UserService;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuePrompting = true;

        UserService userService = new UserService();
        CarService carService = new CarService();
        CarBookingService carBookingService = new CarBookingService();

        while (continuePrompting) {
            System.out.println("Choose a menu item (8 to quit) \n 1 - Book a car \n 2 - View all bookings \n 3 - View all user's bookings \n 4 - View available cars \n 5 - View all cars \n 6 - View all users \n 7 - Delete a booking \n 8 - Exit \n ");
            String input = scanner.nextLine();


            switch (input) {
                case "1" -> {
                    System.out.println("Book a car");
                    System.out.println("Enter user ID: ");
                    String userId = scanner.nextLine();
                    System.out.println("Enter car ID: ");
                    String carId = scanner.nextLine();
                    System.out.println("Enter startDate (yyyy-MM-dd): ");
                    String startDate = scanner.nextLine();
                    System.out.println("Enter endDate (yyyy-MM-dd): ");
                    String endDate = scanner.nextLine();

                    try {

                        CarBooking carBooking = carBookingService.bookCar(UUID.fromString(userId), UUID.fromString(carId), LocalDate.parse(startDate), LocalDate.parse(endDate));

                        System.out.println("Car booking details: \n" + "User ID: " + carBooking.getUserId() + "\n" + "Booking ID: " + carBooking.getBookingId() + "\n" + "Start date: " + carBooking.getStartDate() + "\n" + "End date: " + carBooking.getEndDate() + "\n" + "Price: " + carBooking.getBookingPrice() + "\n" + "Status: " + carBooking.getBookingStatus() + "\n" + "Book at: " + carBooking.getBookedAtTime() + "\n" + "Car ID: " + carBooking.getCarId());
                    } catch (IllegalArgumentException | DateTimeException e) {
                        System.out.println(e.getMessage());
                    }

                }
                case "2" -> {
                    System.out.println("View all bookings");
                    CarBooking[] bookings = carBookingService.fetchAllBookings();
                    for (CarBooking booking : bookings) {
                        System.out.println("Booking ID: " + booking.getBookingId());
                        System.out.println("User ID: " + booking.getUserId());
                        System.out.println("Start Date: " + booking.getStartDate());
                        System.out.println("End Date: " + booking.getEndDate());
                        System.out.println("Price: " + booking.getBookingPrice());
                        System.out.println("Booked At: " + booking.getBookedAtTime());
                        System.out.println("Status: " + booking.getBookingStatus());
                        System.out.println("Car ID:" + booking.getCarId());
                    }
                }
                case "3" -> {
                    System.out.println("View all user's bookings");
                    System.out.println("Enter user ID: ");
                    try {
                        String userInputId = scanner.nextLine();
                        UUID userId = UUID.fromString(userInputId);
                        CarBooking[] bookings = carBookingService.fetchUserBookings(userId);
                        for (CarBooking carBooking : bookings) {
                            System.out.println("Booking ID: " + carBooking.getBookingId() + ", User ID: " + carBooking.getUserId() + ", Start date: " + carBooking.getStartDate() + ", End date: " + carBooking.getEndDate() + ", Price: " + carBooking.getBookingPrice() + ", Booked at: " + carBooking.getBookedAtTime());
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "4" -> {
                    System.out.println("View available cars");
                    Car[] available = carBookingService.fetchAvailableCars();
                    for (Car car : available) {
                        System.out.println("Car ID: " + car.getCarId() + ", Brand: " + car.getBrand() + ", Price per day: " + car.getPricePerDay());
                    }
                }
                case "5" -> {
                    System.out.println("View all cars");
                    Car[] cars = carService.fetchAllCars();
                    for (Car car : cars) {
                        System.out.println("Car ID: " + car.getCarId() + ", Brand: " + car.getBrand() + ", Price per day: $" + String.format("%.2f", car.getPricePerDay()));
                    }
                }
                case "6" -> {
                    System.out.println("View all users");
                    User[] users = userService.getAllUsers();
                    for (User user : users) {
                        System.out.println("UserId: " + user.getUserId() + ", user name: " + user.getUserFirstname());
                    }
                }
                case "7" -> {
                    System.out.println("Delete a booking");
                    System.out.println("Enter booking ID");
                    String bookingIdString = scanner.nextLine();
                    try {
                        carBookingService.deleteCar(bookingIdString);

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                }
                case "8" -> {
                    System.out.println("Exited");
                    continuePrompting = false;
                }
                default -> System.out.println("Not a valid option");

            }

        }
    }
}