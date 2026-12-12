package com.joseph.car;

import java.math.BigDecimal;
import java.util.UUID;

public class CarArrayDataAccessService implements CarDao {
    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(UUID.randomUUID(),
                        new BigDecimal("150.00"),
                        Brand.HONDA,
                        "jfkdsjfkf",
                        false),
                new Car(UUID.randomUUID(),
                        new BigDecimal("250.00"),
                        Brand.BMW,
                        "jfkdsjfkdsjkd343",
                        false),
                new Car(UUID.randomUUID(),
                        new BigDecimal("300.00"),
                        Brand.TOYOTA,
                        "jfksdj3i2fjsnfds",
                        true)
        };
    }

    @Override
    public Car[] fetchAllCars() {
        return cars.clone();
    }

    @Override
    public Car findCar(UUID carID) {
        for (Car car : cars) {
            if (car.getCarId().equals(carID)) {
                return car;
            }
        }
        return null;
    }


}
