package entity;

import util.CarIdGenerator;

public class Car {
        private final int id;
        private final String plateNumber;

        public Car(String plateNumber) {
            id = CarIdGenerator.generateId();
            this.plateNumber = plateNumber;
        }

        public int getId() {
            return id;
        }

        public String getPlateNumber() {
            return plateNumber;
        }
    }

