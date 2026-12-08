package com.joseph.booking;

import com.joseph.car.Car;
import com.joseph.user.User;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class CarBooking {
    private UUID bookingId;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal price;
    private LocalDateTime bookedAt;
    private BookingStatus status;
    private Car car;


    public CarBooking(UUID bookingId, User user, LocalDate startDate, LocalDate endDate, BigDecimal price, LocalDateTime bookedAt, BookingStatus status, Car car) {
        this.bookingId = bookingId;
        this.user = user;
        this.endDate = endDate;
        this.startDate = startDate;
        this.price = price;
        this.status = status;
        this.bookedAt = bookedAt;
        this.car = car;


    }


    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public UUID getCarId() {
        return car.getCarId();
    }

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
    }

    public BookingStatus getBookingStatus() {
        return status;
    }

    public UUID getUserId() {
        return user.getUserId();
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public BigDecimal getBookingPrice() {
        return price;
    }

    public LocalDateTime getBookedAtTime() {
        return bookedAt;
    }

    public void setStatus(BookingStatus newStatus) {
        this.status = newStatus;
    }

}
