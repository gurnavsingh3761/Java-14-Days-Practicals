package Day2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        double itemPrice, deliveryCharge, discountPercentage;
        int quantity;
        double subtotal, discountAmount, finalPayable;

        System.out.print("Enter Item Price: ");
        itemPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Delivery Charge: ");
        deliveryCharge = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        discountPercentage = sc.nextDouble();

        subtotal = itemPrice * quantity;
        discountAmount = subtotal * discountPercentage / 100;
        finalPayable = subtotal - discountAmount + deliveryCharge;

        System.out.println("\nORDER BILL");
        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("Discount: Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f\n", finalPayable);
        sc.close();

	}

}