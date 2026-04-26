package storage;

import entity.ParkingTicket;

import java.util.ArrayList;
import java.util.List;

public class ParkingTicketStorage {
    private final List<ParkingTicket>tickets=new ArrayList<>();
    public void add(ParkingTicket ticket){
        tickets.add(ticket);

    }
    public List<ParkingTicket>getAll(){
        return tickets;
    }
}
