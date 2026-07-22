package Day5;

import java.util.Scanner;

public class FitnessCalorieRecommendation {
	static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    
    static String getBMICategory(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        double weight, height;

	        System.out.print("Weight in kg: ");
	        weight = sc.nextDouble();

	        System.out.print("Height in metres: ");
	        height = sc.nextDouble();

	        double bmi = calculateBMI(weight, height);
	        String category = getBMICategory(bmi);

	        System.out.println("\nFITNESS REPORT");
	        System.out.printf("BMI: %.2f\n", bmi);
	        System.out.println("Category: " + category);

	        if (category.equals("Underweight")) {
	            System.out.println("Recommendation: Increase calorie intake and exercise regularly.");
	        } else if (category.equals("Normal")) {
	            System.out.println("Recommendation: Maintain regular exercise and balanced diet.");
	        } else if (category.equals("Overweight")) {
	            System.out.println("Recommendation: Reduce calorie intake and increase physical activity.");
	        } else {
	            System.out.println("Recommendation: Consult a doctor and follow a healthy diet plan.");
	        }

	        sc.close();

	}

}