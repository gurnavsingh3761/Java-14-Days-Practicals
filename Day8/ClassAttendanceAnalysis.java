package Day8;

import java.util.Scanner;

public class ClassAttendanceAnalysis {
	static void readAttendance(double[] attendance, Scanner sc) {

        for (int i = 0; i < attendance.length; i++) {

            while (true) {
                System.out.print("Attendance of Student " + (i + 1) + ": ");
                attendance[i] = sc.nextDouble();

                if (attendance[i] >= 0 && attendance[i] <= 100) {
                    break;
                } else {
                    System.out.println("Invalid Attendance! Enter value between 0 and 100.");
                }
            }
        }
    }

  
    static double calculateAverage(double[] attendance) {

        double total = 0;

        for (int i = 0; i < attendance.length; i++) {
            total += attendance[i];
        }

        return total / attendance.length;
    }

    
    static int countShortage(double[] attendance, double limit) {

        int count = 0;

        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] < limit) {
                count++;
            }
        }

        return count;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int n;

	        System.out.print("Number of Students: ");
	        n = sc.nextInt();

	        double[] attendance = new double[n];

	        readAttendance(attendance, sc);

	        double average = calculateAverage(attendance);

	        int shortage = countShortage(attendance, 75);

	        System.out.println("\nCLASS ATTENDANCE");
	        System.out.printf("Class Average: %.2f%%\n", average);
	        System.out.println("Students Below 75%: " + shortage);

	        sc.close();

	}

}