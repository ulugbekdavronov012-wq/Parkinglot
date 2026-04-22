package entity;


import util.ParkingTicketIdGenerator;

import java.time.LocalDateTime;

public class ParkingTicket {
    private final int id;
    private final Car car;
    private final int price;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingTicket(Car car, int price) {
        this.id= ParkingTicketIdGenerator.generateId();
        this.entryTime=LocalDateTime.now();
        this.car = car;
        this.price = price;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public int getId() {
        return id;
    }

    public Car getCar() {
        return car;
    }

    public int getPrice() {
        return price;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }
}
