package Day4;

import java.util.Scanner;

public class StudentScholarshipEligibility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int percentage, attendance;
	        String grade;
	        String scholarship;

	        System.out.print("Percentage: ");
	        percentage = sc.nextInt();

	        System.out.print("Attendance: ");
	        attendance = sc.nextInt();

	        
	        if (percentage < 0 || percentage > 100 || attendance < 0 || attendance > 100) {
	            System.out.println("Validation: Invalid input");
	            sc.close();
	            return;
	        }

	        
	        if (percentage >= 85) {
	            grade = "A";
	        } else if (percentage >= 75) {
	            grade = "B";
	        } else if (percentage >= 60) {
	            grade = "C";
	        } else if (percentage >= 40) {
	            grade = "D";
	        } else {
	            grade = "F";
	        }

	       
	        if (percentage >= 85 && attendance >= 90) {
	            scholarship = "Eligible";
	        } else {
	            scholarship = "Not Eligible";
	        }

	        // Output
	        System.out.println("\nACADEMIC DECISION");
	        System.out.println("Grade: " + grade);
	        System.out.println("Scholarship: " + scholarship);
	        System.out.println("Validation: Input accepted");

	        sc.close();
        

	}

}