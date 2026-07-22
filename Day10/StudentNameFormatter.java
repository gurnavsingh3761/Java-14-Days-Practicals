package Day10;

import java.util.Scanner;

public class StudentNameFormatter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("First name: ");
	        String first = sc.nextLine().trim();

	        System.out.print("Middle name: ");
	        String middle = sc.nextLine().trim();

	        System.out.print("Last name: ");
	        String last = sc.nextLine().trim();

	        // Capitalize first letter of each name
	        first = first.substring(0, 1).toUpperCase() + first.substring(1).toLowerCase();
	        middle = middle.substring(0, 1).toUpperCase() + middle.substring(1).toLowerCase();
	        last = last.substring(0, 1).toUpperCase() + last.substring(1).toLowerCase();

	        // Full formatted name
	        String fullName = first + " " + middle + " " + last;

	        // Initial format
	        String initials = first.charAt(0) + ". " + middle.charAt(0) + ". " + last;

	        // Output
	        System.out.println("\nSTUDENT NAME FORMATTER");
	        System.out.println("Formatted Name: " + fullName);
	        System.out.println("Initial Format: " + initials);

	        sc.close();

	}

}