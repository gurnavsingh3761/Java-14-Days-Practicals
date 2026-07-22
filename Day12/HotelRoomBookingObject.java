package Day12;

import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

    
    Room(int roomNumber, String roomType, double dailyRate, boolean available) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = available;
    }

    
    void bookRoom(int days) {

        if (available) {
            available = false;
            double amount = dailyRate * days;

            System.out.println("\nBOOKING DETAILS");
            System.out.println("Room: " + roomNumber + " - " + roomType);
            System.out.println("Days: " + days);
            System.out.printf("Total Amount: Rs. %.2f\n", amount);
            System.out.println("Status: Booked");
        } else {
            System.out.println("Room is not available.");
        }
    }
}

public class HotelRoomBookingObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Room Number: ");
	        int roomNumber = sc.nextInt();

	        sc.nextLine();

	        System.out.print("Room Type: ");
	        String roomType = sc.nextLine();

	        System.out.print("Daily Rate: ");
	        double dailyRate = sc.nextDouble();

	        System.out.print("Stay Days: ");
	        int days = sc.nextInt();

	        
	        Room room = new Room(roomNumber, roomType, dailyRate, true);

	        // Book Room
	        room.bookRoom(days);
	        sc.close();
	        

	}

}