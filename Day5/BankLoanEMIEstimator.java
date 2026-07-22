package Day5;

import java.util.Scanner;

public class BankLoanEMIEstimator {
    static double calculateInterest(double principal, double rate, int years) {
        return (principal * rate * years) / 100;
    }

    
    static double calculateTotalPayable(double principal, double interest) {
        return principal + interest;
    }

   
    static double calculateMonthlyInstallment(double totalPayable, int months) {
        return totalPayable / months;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        double principal, rate;
        int years, months;

        System.out.print("Principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Annual interest rate: ");
        rate = sc.nextDouble();

        System.out.print("Loan period in years: ");
        years = sc.nextInt();

        System.out.print("Number of months: ");
        months = sc.nextInt();

        double interest = calculateInterest(principal, rate, years);
        double totalPayable = calculateTotalPayable(principal, interest);
        double monthlyInstallment = calculateMonthlyInstallment(totalPayable, months);

        System.out.println("\nLOAN ESTIMATE");
        System.out.printf("Simple Interest: Rs. %.2f\n", interest);
        System.out.printf("Total Payable: Rs. %.2f\n", totalPayable);
        System.out.printf("Monthly Installment: Rs. %.2f\n", monthlyInstallment);

        sc.close();

	}

}