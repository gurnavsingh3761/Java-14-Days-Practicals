package Day12;

import java.util.Scanner;

class Enrollment {

    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    
    Enrollment(String enrollmentId, String learnerName, String courseName,
               double fee, String paymentStatus) {

        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

   
    Enrollment(String enrollmentId, String learnerName,
               String courseName, double fee) {

        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    
    void displayEnrollment() {

        System.out.println("\nENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f\n", fee);
        System.out.println("Payment Status: " + paymentStatus);
    }
}


public class CourseEnrollmentRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enrollment ID: ");
	        String id = sc.nextLine();

	        System.out.print("Learner: ");
	        String learner = sc.nextLine();

	        System.out.print("Course: ");
	        String course = sc.nextLine();

	        System.out.print("Fee: ");
	        double fee = sc.nextDouble();

	        // Uses constructor chaining (Payment Status = Pending)
	        Enrollment e1 = new Enrollment(id, learner, course, fee);

	        e1.displayEnrollment();

	        sc.close();
		

	}

}