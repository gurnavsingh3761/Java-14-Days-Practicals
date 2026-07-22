package Day14;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int[] marks;
    int attendance;

    Student(int rollNo, String name, int[] marks, int attendance) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    int calculateTotal() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }
        return total;
    }

    double calculateAverage() {
        return calculateTotal() / 5.0;
    }

    String getResult() {
        int passCount = 0;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 40) {
                passCount++;
            }
        }

        if (passCount == 5)
            return "PASS";
        else
            return "FAIL";
    }

    String getAttendanceStatus() {
        if (attendance >= 75)
            return "Satisfactory";
        else
            return "Shortage";
    }

    void displayReport() {
        System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s%n",
                rollNo, name, calculateTotal(), calculateAverage(),
                getResult(), getAttendanceStatus());
    }
}

public class CollegeStudentProgressManager {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Number of Students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];

            System.out.println("Enter 5 Subject Marks:");

            for (int j = 0; j < 5; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                marks[j] = sc.nextInt();
            }

            System.out.print("Attendance (%): ");
            int attendance = sc.nextInt();

            students[i] = new Student(roll, name, marks, attendance);
        }

        System.out.println("\nCLASS REPORT");

        for (int i = 0; i < n; i++) {
            students[i].displayReport();
        }

        sc.close();

	}

}