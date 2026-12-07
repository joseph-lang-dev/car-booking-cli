package com.joseph.booking;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class CarBooking {
    private UUID bookingId;
    private UUID userId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double price;
    private LocalDateTime bookedAt;
    private Status status;
    private UUID carId;

    public CarBooking(UUID bookingId, UUID userId, LocalDate startDate, LocalDate endDate, double price, LocalDateTime bookedAt, Status status, UUID carId) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.endDate = endDate;
        this.startDate = startDate;
        this.price = price;
        this.status = status;
        this.bookedAt = bookedAt;
        this.carId = carId;

    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public UUID getCarId() {
        return carId;
    }

    public Status getBookingStatus() {
        return status;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public double getBookingPrice() {
        return price;
    }

    public LocalDateTime getBookedAtTime() {
        return bookedAt;
    }

}
