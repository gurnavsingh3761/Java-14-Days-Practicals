package Day6;

import java.util.Scanner;

public class CourierChargeCalculator {
	static double calculateCharge(double weight) {
        return 50 + (weight * 20);
    }

    
	static double calculateCharge(double weight, double distance) {
	    return (weight * 20) + (distance * 1.5) + 45;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int deliveryType;
        double weight, distance = 0;
        double charge;

        System.out.println("1. Local");
        System.out.println("2. Outstation");

        System.out.print("Delivery type: ");
        deliveryType = sc.nextInt();

        System.out.print("Weight: ");
        weight = sc.nextDouble();

        if (deliveryType == 1) {

            charge = calculateCharge(weight);

            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Local");
            System.out.println("Weight: " + weight + " kg");
            System.out.printf("Charge: Rs. %.2f\n", charge);

        } else if (deliveryType == 2) {

            System.out.print("Distance: ");
            distance = sc.nextDouble();

            charge = calculateCharge(weight, distance);

            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Outstation");
            System.out.println("Weight: " + weight + " kg");
            System.out.println("Distance: " + distance + " km");
            System.out.printf("Charge: Rs. %.2f\n", charge);

        } else {
            System.out.println("Invalid Delivery Type");
        }

        sc.close();
        

	}

}