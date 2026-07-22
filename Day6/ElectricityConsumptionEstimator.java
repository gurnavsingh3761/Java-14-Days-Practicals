package Day6;

import java.util.Scanner;

public class ElectricityConsumptionEstimator {
	
    static double calculateBill(int units) {
        return units * 6;
    }

    
    static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int choice;
	        int units;
	        double equipmentCharge = 0;
	        double energyCharge;
	        double totalBill;

	        System.out.println("1. Room");
	        System.out.println("2. Laboratory");

	        System.out.print("Consumer type: ");
	        choice = sc.nextInt();

	        System.out.print("Units: ");
	        units = sc.nextInt();

	        if (choice == 1) {

	            totalBill = calculateBill(units);

	            System.out.println("\nELECTRICITY ESTIMATE");
	            System.out.println("Type: Room");
	            System.out.printf("Energy Charge: Rs. %.2f\n", totalBill);
	            System.out.printf("Total Cost: Rs. %.2f\n", totalBill);

	        } else if (choice == 2) {

	            System.out.print("Fixed equipment charge: ");
	            equipmentCharge = sc.nextDouble();

	            energyCharge = units * 6;
	            totalBill = calculateBill(units, equipmentCharge);

	            System.out.println("\nELECTRICITY ESTIMATE");
	            System.out.println("Type: Laboratory");
	            System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
	            System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
	            System.out.printf("Total Cost: Rs. %.2f\n", totalBill);

	        } else {
	            System.out.println("Invalid Consumer Type");
	        }

	        sc.close();

	}

}