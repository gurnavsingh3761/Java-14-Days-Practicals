package Day11;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int marks;
    int attendance;

  
    void assignData(int rollNo, String name, int marks, int attendance) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    
    String calculateResult() {
        if (marks >= 40 && attendance >= 75) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    
    void displayProfile() {
        System.out.println(rollNo + " - " + name + " - Marks: " + marks
                + " - Attendance: " + attendance + "% - " + calculateResult());
    }
}
public class StudentAcademicProfile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Number of Students: ");
	        int n = sc.nextInt();

	        Student[] students = new Student[n];

	        for (int i = 0; i < n; i++) {

	            students[i] = new Student();

	            System.out.println("\nEnter Details of Student " + (i + 1));

	            System.out.print("Roll Number: ");
	            int roll = sc.nextInt();

	            sc.nextLine();

	            System.out.print("Name: ");
	            String name = sc.nextLine();

	            System.out.print("Marks: ");
	            int marks = sc.nextInt();

	            System.out.print("Attendance: ");
	            int attendance = sc.nextInt();

	            students[i].assignData(roll, name, marks, attendance);
	        }

	        System.out.println("\nSTUDENT PROFILES");

	        for (int i = 0; i < n; i++) {
	            students[i].displayProfile();
	        }

	        sc.close();

	}

}