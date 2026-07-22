package Day14;

import java.util.Scanner;

class Learner {

    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance;

    
    Learner(String learnerId, String name, double courseFee,
            double amountPaid, int[] attendance) {

        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    
    double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    
    double calculateAttendancePercentage() {

        int present = 0;

        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) {
                present++;
            }
        }

        return (present * 100.0) / attendance.length;
    }

    
    String isCertificateEligible() {

        if (calculatePendingFee() > 0) {
            return "Not Eligible (fee pending)";
        } else if (calculateAttendancePercentage() < 75) {
            return "Not Eligible (attendance shortage)";
        } else {
            return "Eligible";
        }
    }

   
    void displayReport() {

        System.out.println("\nLEARNER REPORT");
        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f\n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%\n", calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: " + isCertificateEligible());
    }
}

public class TrainingCentreFeeAndAttendanceSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Learner ID: ");
	        String id = sc.nextLine();

	        System.out.print("Name: ");
	        String name = sc.nextLine();

	        System.out.print("Course Fee: ");
	        double courseFee = sc.nextDouble();

	        System.out.print("Amount Paid: ");
	        double amountPaid = sc.nextDouble();

	        int[] attendance = new int[7];

	        System.out.println("Enter Attendance for 7 Sessions (1=Present, 0=Absent):");

	        for (int i = 0; i < 7; i++) {
	            attendance[i] = sc.nextInt();
	        }

	        Learner learner = new Learner(id, name, courseFee, amountPaid, attendance);

	        learner.displayReport();

	        sc.close();

	}

}