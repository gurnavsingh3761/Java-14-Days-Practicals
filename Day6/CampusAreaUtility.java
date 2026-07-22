package Day6;

import java.util.Scanner;

public class CampusAreaUtility {
	
    static double area(double side) {
        return side * side;
    }

    
    static double area(double length, double width) {
        return length * width;
    }

    
    static double area(int radius) {
        return 3.14 * radius * radius;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("AREA CALCULATOR");
        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circle");

        System.out.print("Enter Choice: ");
        choice = sc.nextInt();

        double result = 0;
        String shape = "";

        switch (choice) {

        case 1:
            System.out.print("Enter Side: ");
            double side = sc.nextDouble();
            result = area(side);
            shape = "Square";
            break;

        case 2:
            System.out.print("Enter Length: ");
            double length = sc.nextDouble();

            System.out.print("Enter Width: ");
            double width = sc.nextDouble();

            result = area(length, width);
            shape = "Rectangle";
            break;

        case 3:
            System.out.print("Enter Radius: ");
            int radius = sc.nextInt();

            result = area(radius);
            shape = "Circle";
            break;

        default:
            System.out.println("Invalid Choice");
            sc.close();
            return;
        }

        System.out.println("\nAREA RESULT");
        System.out.println("Shape: " + shape);
        System.out.printf("Area: %.2f square units\n", result);

        sc.close();

	}

}