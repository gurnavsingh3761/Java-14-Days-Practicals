package Day11;

import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

   
    void assignData(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

   
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }

   
    void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", balance);
    }
}

public class BankAccountOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        BankAccount account1 = new BankAccount();

	        System.out.print("Account Number: ");
	        int accountNumber = sc.nextInt();

	        sc.nextLine();

	        System.out.print("Holder: ");
	        String holderName = sc.nextLine();

	        System.out.print("Opening Balance: ");
	        double openingBalance = sc.nextDouble();

	        account1.assignData(accountNumber, holderName, openingBalance);

	        System.out.print("Deposit: ");
	        double depositAmount = sc.nextDouble();
	        account1.deposit(depositAmount);

	        System.out.print("Withdrawal: ");
	        double withdrawAmount = sc.nextDouble();
	        account1.withdraw(withdrawAmount);

	        account1.displayAccount();

	        sc.close();

	}

}