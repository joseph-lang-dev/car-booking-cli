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
            System.out.println("Choose a menu item (8 to quit) \n " +
                    "1 - Book Car \n " +
                    "2 - Delete Booking \n " +
                    "3 - View All User Booked Cars \n " +
                    "4 - View All Bookings \n " +
                    "5 - View Available Cars \n " +
                    "6 - View Available Electric Cars \n " +
                    "7 - View All Users \n " +
                    "8 - Exit \n ");
            String input = scanner.nextLine();


            switch (input) {
                case "1" -> {
                    try {
                        System.out.println("Book Car");
                        System.out.println("Enter a user ID: ");
                        String userID = scanner.nextLine();
                        System.out.println("Enter car ID: ");
                        String carID = scanner.nextLine();
                        System.out.println("Enter startDate (yyyy-MM-dd): ");
                        String startDate = scanner.nextLine();
                        System.out.println("Enter endDate (yyyy-MM-dd): ");
                        String endDate = scanner.nextLine();
                        UUID formattedUserId = UUID.fromString(userID);
                        UUID formattedCarID = UUID.fromString(carID);

                        CarBooking carBooking = carBookingService.bookCar(formattedUserId, formattedCarID, LocalDate.parse(startDate), LocalDate.parse(endDate));

                        System.out.println("Car booking details: \n" + "User ID: " + carBooking.getUserId() + "\n" + "Booking ID: " + carBooking.getBookingId() + "\n" + "Start date: " + carBooking.getStartDate() + "\n" + "End date: " + carBooking.getEndDate() + "\n" + "Price: " + carBooking.getBookingPrice() + "\n" + "Status: " + carBooking.getBookingStatus() + "\n" + "Book at: " + carBooking.getBookedAtTime() + "\n" + "Car ID: " + carBooking.getCarId());
                    } catch (IllegalArgumentException | DateTimeException e) {
                        System.out.println(e.getMessage());
                    }

                }
                case "2" -> {
                    System.out.println("Delete Booking");
                    System.out.println("Enter booking ID");
                    String bookingIdString = scanner.nextLine();
                    try {
                        carBookingService.cancelBooking(bookingIdString);
                        System.out.println("Booking deleted successfully");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> {
                    System.out.println("View All User Booked Cars");
                    System.out.println("Enter user: ");
                    try {
                        String userInputId = scanner.nextLine();
                        UUID userID = UUID.fromString(userInputId);
                        CarBooking[] bookings = carBookingService.fetchUserBookings(userID);
                        if (bookings.length != 0) {
                            for (CarBooking carBooking : bookings) {
                                System.out.println("Booking ID: " + carBooking.getBookingId() + ", User ID: " + carBooking.getUserId() + ", Start date: " + carBooking.getStartDate() + ", End date: " + carBooking.getEndDate() + ", Price: " + carBooking.getBookingPrice() + ", Booked at: " + carBooking.getBookedAtTime());
                            }
                        } else {
                            System.out.println("No bookings found for userID: " + userInputId);
                        }


                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "4" -> {

                    System.out.println("View All Bookings");
                    CarBooking[] bookings = carBookingService.fetchAllBookings();
                    if (bookings.length > 0) {
                        for (CarBooking booking : bookings) {
                            System.out.println("Booking ID: " + booking.getBookingId());
                            System.out.println("User: " + booking.getUserId());
                            System.out.println("Start Date: " + booking.getStartDate());
                            System.out.println("End Date: " + booking.getEndDate());
                            System.out.println("Price: " + booking.getBookingPrice());
                            System.out.println("Booked At: " + booking.getBookedAtTime());
                            System.out.println("Status: " + booking.getBookingStatus());
                            System.out.println("Car ID:" + booking.getCarId());
                        }
                    } else {
                        System.out.println("No bookings found");

                    }

                }
                case "5" -> {
                    System.out.println("View All Available Cars");
                    Car[] available = carBookingService.getAvailableCars();
                    if (available.length != 0) {
                        for (Car car : available) {
                            System.out.println("Car ID: " + car.getCarId() + ", Brand: " + car.getBrand() + ", Price per day: " + car.getPricePerDay());
                        }
                    } else {
                        System.out.println("No cars are available");
                    }

                }
                case "6" -> {
                    System.out.println("View All Available Electric Cars");
                    Car[] electricCars = carBookingService.getAllAvailableElectricCars();
                    if (electricCars.length != 0) {
                        for (Car electricCar : electricCars) {
                            System.out.println("Car ID: " + electricCar.getCarId() + ", Brand: " + electricCar.getBrand() + ", Price per day: " + electricCar.getPricePerDay());
                        }
                    } else {
                        System.out.println("No electric cars found");
                    }

                }
                case "7" -> {
                    System.out.println("View All Users");
                    User[] users = userService.getAllUsers();
                    if (users.length != 0) {
                        for (User user : users) {
                            System.out.println("UserId: " + user.getUserId() + ", user name: " + user.getName());
                        }
                    } else {
                        System.out.println("No users found");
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