package com.joseph.car;

import java.util.UUID;

public interface CarDao {
    Car findCar(UUID carID);

    Car[] fetchAllCars();

}
