package Day3;

import java.util.Scanner;

public class CafeteriaReceiptGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        String itemName;
	        double unitPrice;
	        int quantity;
	        double gstRate;
	        double subtotal, gstAmount, grandTotal;

	        System.out.print("Enter Item Name: ");
	        itemName = sc.nextLine();

	        System.out.print("Enter Unit Price: ");
	        unitPrice = sc.nextDouble();

	        System.out.print("Enter Quantity: ");
	        quantity = sc.nextInt();

	        System.out.print("Enter GST Rate (%): ");
	        gstRate = sc.nextDouble();

	        subtotal = unitPrice * quantity;
	        gstAmount = subtotal * gstRate / 100;
	        grandTotal = subtotal + gstAmount;

	        System.out.println("\n==============================");
	        System.out.println("     CAFETERIA RECEIPT");
	        System.out.println("==============================");
	        System.out.println("Item: " + itemName);
	        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
	        System.out.printf("GST: Rs. %.2f\n", gstAmount);
	        System.out.printf("Grand Total: Rs. %.2f\n", grandTotal);
	        System.out.println("==============================");

	        sc.close();
	        

	}

}