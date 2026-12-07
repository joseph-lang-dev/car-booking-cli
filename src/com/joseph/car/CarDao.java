package com.joseph.car;

import java.util.UUID;


public class CarDao {
    public static Car[] cars;

    static {
        cars = new Car[]{
                new Car(UUID.randomUUID(), 150.00, Brand.HONDA),
                new Car(UUID.randomUUID(), 250.00, Brand.BMW),
                new Car(UUID.randomUUID(), 300.00, Brand.TOYOTA)
        };
    }

    public Car findCar(UUID carId) {
        if (carId != null) {

            for (Car car : cars) {
                if (car.getCarId().equals(carId)) {
                    return car;
                }
            }
        }
        return null;
    }

    public Car[] getAllCars() {
        return cars;
    }
}
