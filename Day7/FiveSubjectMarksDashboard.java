package Day7;

import java.util.Scanner;

public class FiveSubjectMarksDashboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int[] marks = new int[5];
	        int total = 0;
	        int passed = 0;
	        int failed = 0;
	        double average;

	        System.out.println("Enter marks for 5 subjects:");

	        for (int i = 0; i < 5; i++) {

	            while (true) {
	                System.out.print("Subject " + (i + 1) + ": ");
	                marks[i] = sc.nextInt();

	                if (marks[i] >= 0 && marks[i] <= 100) {
	                    break;
	                } else {
	                    System.out.println("Invalid marks! Enter marks between 0 and 100.");
	                }
	            }
	        }

	        for (int i = 0; i < 5; i++) {
	            total = total + marks[i];

	            if (marks[i] >= 40) {
	                passed++;
	            } else {
	                failed++;
	            }
	        }

	        average = total / 5.0;

	        System.out.println("\nMARKS DASHBOARD");
	        System.out.println("Total: " + total);
	        System.out.printf("Average: %.2f\n", average);
	        System.out.println("Passed Subjects: " + passed);
	        System.out.println("Failed Subjects: " + failed);

	        sc.close();

	}

}