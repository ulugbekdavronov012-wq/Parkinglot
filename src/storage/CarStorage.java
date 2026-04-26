package storage;


import entity.Car;

import java.util.ArrayList;
import java.util.List;

public class CarStorage {
    private final List<Car>cars=new ArrayList<>();
    public void add(Car car){
        cars.add(car);

    }
    public List<Car> getAll(){
        return cars;
    }

}
