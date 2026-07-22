package Day8;

import java.util.Scanner;

public class ReturnTaxAdjustedArray {
	   static double[] addTax(double[] prices, double taxRate) {

	        double[] gstPrices = new double[prices.length];

	        for (int i = 0; i < prices.length; i++) {
	            gstPrices[i] = prices[i] + (prices[i] * taxRate / 100);
	        }

	        return gstPrices;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Number of Items: ");
        int n = sc.nextInt();

        double[] prices = new double[n];

        System.out.println("Enter Original Prices:");

        for (int i = 0; i < n; i++) {

            while (true) {
                System.out.print("Price " + (i + 1) + ": ");
                prices[i] = sc.nextDouble();

                if (prices[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid Price! Enter a positive value.");
                }
            }
        }

        System.out.print("GST Percentage: ");
        double gst = sc.nextDouble();

        double[] gstPrices = addTax(prices, gst);

        System.out.print("\nORIGINAL PRICES: ");
        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f ", prices[i]);
        }

        System.out.print("\nGST-ADJUSTED PRICES: ");
        for (int i = 0; i < gstPrices.length; i++) {
            System.out.printf("%.2f ", gstPrices[i]);
        }

        sc.close();


	}

}