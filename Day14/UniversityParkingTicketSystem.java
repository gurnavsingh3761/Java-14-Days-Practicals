package Day14;

import java.util.Scanner;

class Vehicle {

    String vehicleNumber;
    int vehicleType;
    int hours;

    Vehicle(String vehicleNumber, int vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;
    }
}

class ParkingTicket {

    Vehicle vehicle;
    int fee;

    ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;
        calculateFee();
    }

    void calculateFee() {

        if (vehicle.vehicleType == 1) { 
            fee = 10 + (vehicle.hours - 1) * 5;
        } else { // Car
            fee = 20 + (vehicle.hours - 1) * 10;
        }
    }

    void displayTicket(int ticketNo) {

        String type;

        if (vehicle.vehicleType == 1)
            type = "Two-Wheeler";
        else
            type = "Car";

        System.out.println("TICKET " + ticketNo + ": "
                + vehicle.vehicleNumber + ", "
                + type + ", "
                + vehicle.hours + " hours, Fee Rs. " + fee);
    }

    int getFee() {
        return fee;
    }
}

public class UniversityParkingTicketSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Number of Vehicles: ");
        int n = sc.nextInt();

        ParkingTicket[] tickets = new ParkingTicket[n];

        int totalRevenue = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nVehicle " + (i + 1));

            System.out.print("Vehicle Number: ");
            String number = sc.next();

            System.out.print("Vehicle Type (1-Two Wheeler, 2-Car): ");
            int type = sc.nextInt();

            System.out.print("Parking Hours: ");
            int hours = sc.nextInt();

            Vehicle v = new Vehicle(number, type, hours);

            tickets[i] = new ParkingTicket(v);

            totalRevenue += tickets[i].getFee();
        }

        System.out.println("\nPARKING TICKETS");

        for (int i = 0; i < n; i++) {
            tickets[i].displayTicket(i + 1);
        }

        System.out.println("Total Revenue: Rs. " + totalRevenue);

        sc.close();
        

	}

}