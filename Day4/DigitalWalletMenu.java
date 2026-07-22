package Day4;

import java.util.Scanner;

public class DigitalWalletMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		double balance = 1000.0;
		double amount;
		int choice;

		System.out.println("Initial balance: Rs. " + balance);

		do {

			System.out.println("\nDIGITAL WALLET");
			System.out.println("1. Add Money");
			System.out.println("2. Make Payment");
			System.out.println("3. View Balance");
			System.out.println("4. Exit");

			System.out.print("Choice: ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.print("Amount: ");
				amount = sc.nextDouble();

				if (amount > 0) {
					balance = balance + amount;
					System.out.println("Money added successfully.");
				} else {
					System.out.println("Invalid amount.");
				}
				break;

			case 2:
				System.out.print("Amount: ");
				amount = sc.nextDouble();

				if (amount <= 0) {
					System.out.println("Invalid amount.");
				} else if (amount > balance) {
					System.out.println("Insufficient balance.");
				} else {
					balance = balance - amount;
					System.out.println("Payment completed.");
				}
				break;

			case 3:
				System.out.printf("Current Balance: Rs. %.2f\n", balance);
				break;

			case 4:
				System.out.println("Thank you.");
				break;

			default:
				System.out.println("Invalid choice.");
			}

		} while (choice != 4);

		sc.close();

	}

}