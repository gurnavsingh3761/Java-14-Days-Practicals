package Day4;

import java.util.Scanner;

public class UniversityParkingFeeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int vehicleType, parkingHours;
	        int fee = 0;
	        String vehicleName = "";

	        
	        System.out.println("Vehicle Types");
	        System.out.println("1. Two-Wheeler");
	        System.out.println("2. Car");

	       
	        System.out.print("Vehicle type: ");
	        vehicleType = sc.nextInt();

	        System.out.print("Parking hours: ");
	        parkingHours = sc.nextInt();

	       
	        if (parkingHours < 1 || parkingHours > 12) {
	            System.out.println("Hours must be between 1 and 12.");
	            sc.close();
	            return;
	        }

	        
	        switch (vehicleType) {

	        case 1:
	            vehicleName = "Two-Wheeler";
	            if (parkingHours == 1) {
	                fee = 10;
	            } else {
	                fee = 10 + (parkingHours - 1) * 5;
	            }
	            break;

	        case 2:
	            vehicleName = "Car";
	            if (parkingHours == 1) {
	                fee = 20;
	            } else {
	                fee = 20 + (parkingHours - 1) * 10;
	            }
	            break;

	        default:
	            System.out.println("Invalid Vehicle Type.");
	            sc.close();
	            return;
	        }

	        
	        System.out.println();
	        System.out.println("PARKING FEE");
	        System.out.println("Vehicle: " + vehicleName);
	        System.out.println("Hours: " + parkingHours);
	        System.out.println("Fee: Rs. " + fee);

	        sc.close();

	}

}