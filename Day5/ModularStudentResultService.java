package Day5;

import java.util.Scanner;

public class ModularStudentResultService {
    static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    
    static double calculatePercentage(int total, int maxMarks) {
        return (total * 100.0) / maxMarks;
    }


    static boolean isPassed(double percentage) {
        return percentage >= 40;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int m1, m2, m3, m4, m5;

        System.out.print("Enter Marks 1: ");
        m1 = sc.nextInt();

        System.out.print("Enter Marks 2: ");
        m2 = sc.nextInt();

        System.out.print("Enter Marks 3: ");
        m3 = sc.nextInt();

        System.out.print("Enter Marks 4: ");
        m4 = sc.nextInt();

        System.out.print("Enter Marks 5: ");
        m5 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3, m4, m5);

        double percentage = calculatePercentage(total, 500);

        boolean result = isPassed(percentage);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (result) {
            System.out.println("Status: PASS");
        } else {
            System.out.println("Status: FAIL");
        }

        sc.close();

		

	}

}