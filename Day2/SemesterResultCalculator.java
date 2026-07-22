package Day2;

import java.util.Scanner;

public class SemesterResultCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method
		 Scanner sc = new Scanner(System.in);

	        int m1, m2, m3, m4, m5;
	        int total;
	        double percentage;
	        boolean pass;

	        System.out.print("Enter marks of Subject 1: ");
	        m1 = sc.nextInt();

	        System.out.print("Enter marks of Subject 2: ");
	        m2 = sc.nextInt();

	        System.out.print("Enter marks of Subject 3: ");
	        m3 = sc.nextInt();

	        System.out.print("Enter marks of Subject 4: ");
	        m4 = sc.nextInt();

	        System.out.print("Enter marks of Subject 5: ");
	        m5 = sc.nextInt();

	        total = m1 + m2 + m3 + m4 + m5;
	        percentage = total / 5.0;

	        pass = percentage >= 40;

	        System.out.println("\nSEMESTER RESULT");
	        System.out.println("Total Marks: " + total + " / 500");
	        System.out.printf("Percentage: %.2f%%\n", percentage);

	        if (pass) {
	            System.out.println("Result: PASS");
	        } else {
	            System.out.println("Result: FAIL");
	        }
	        sc.close();


	}

}