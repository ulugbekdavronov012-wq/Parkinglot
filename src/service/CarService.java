package service;

import entity.Car;
import storage.CarStorage;

public class CarService {
    private final CarStorage carStorage;
    public CarService(CarStorage carStorage) {
        this.carStorage = carStorage;
    }
    public void registerCar(Car car){
        carStorage.add(car);
    }

}
