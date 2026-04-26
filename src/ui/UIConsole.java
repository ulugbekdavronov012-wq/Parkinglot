package ui;

import entity.Car;
import service.ParkingTicketService;
import storage.ParkingTicketStorage;

import java.util.Scanner;

public class UIConsole {
    public static void main(String[] args) {
        ParkingTicketStorage ParkingTicketStorage = new ParkingTicketStorage();
        ParkingTicketService parkingTicketService = new ParkingTicketService(ParkingTicketStorage);
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Parking Menu");
            System.out.println("1.Kiritish");
            System.out.println("2.Chiqarish");
            System.out.println("0.Chiqish");
            System.out.println("Quyidagilardan birini tanlang: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 0) {
                System.out.println("Mashina raqamini kiriting:");
                String plate = scanner.nextLine();
                Car car = new Car(plate);

                parkingTicketService.createTicket(car);

            } else if (choice == 2) {
                System.out.println("Mashina raqamini kiriting:");
                String plate = scanner.nextLine();
                parkingTicketService.exitParking(plate):
            } else if (choice == 0) {
                break;
            }
        }
    }
}