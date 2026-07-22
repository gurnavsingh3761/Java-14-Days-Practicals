package Day7;

import java.util.Scanner;

public class DailyExpenseTracker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        double[] expenses = new double[7];
	        double total = 0;
	        double average;
	        double budget;
	        int daysAboveBudget = 0;

	        System.out.println("Enter expenses for 7 days:");

	        for (int i = 0; i < 7; i++) {

	            while (true) {
	                System.out.print("Day " + (i + 1) + ": ");
	                expenses[i] = sc.nextDouble();

	                if (expenses[i] >= 0) {
	                    break;
	                } else {
	                    System.out.println("Invalid expense! Enter a positive value.");
	                }
	            }
	        }

	        System.out.print("Daily Budget Limit: ");
	        budget = sc.nextDouble();

	        for (int i = 0; i < 7; i++) {
	            total = total + expenses[i];

	            if (expenses[i] > budget) {
	                daysAboveBudget++;
	            }
	        }

	        average = total / 7;

	        System.out.println("\nEXPENSE REPORT");
	        System.out.printf("Total Spending: Rs. %.2f\n", total);
	        System.out.printf("Average Daily Spending: Rs. %.2f\n", average);
	        System.out.println("Days Above Budget: " + daysAboveBudget);

	        sc.close();

	}

}