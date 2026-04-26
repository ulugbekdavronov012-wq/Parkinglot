package service;

import entity.Car;
import entity.ParkingTicket;
import storage.ParkingTicketStorage;

public class ParkingTicketService {
    private final ParkingTicketStorage ticketStorage;

    public ParkingTicketService(ParkingTicketStorage ticketStorage) {
        this.ticketStorage = ticketStorage;
    }
    public void createTicket(Car car){
        ParkingTicket ticket=new ParkingTicket(car,5000);
        ticketStorage.add(ticket);
        System.out.println("Mashina kiritildi Tickey Id:"+ticket.getId());

    }
    public void exitParking(String plateNumber){
        for (ParkingTicket:ticketStorage.getAll()){
            if (ticket.getCar().getPlateNumber.equals(plateNumber)&&ticket.getExitTime()==null){
                ticket.setExitTime(new localDateTime.now());
                System.out.println(plateNumber+" mashina chiqdi");
                return;
            }
        }
        System.out.println("Xato! bu raqamli mashina yuq!");
    }
}
