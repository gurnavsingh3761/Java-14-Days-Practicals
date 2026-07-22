package Day9;

import java.util.Scanner;

public class QuizResponseEvaluation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        char[] answerKey = new char[10];
        char[] responses = new char[10];

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;

        System.out.println("Enter Answer Key (10 Answers):");

        for (int i = 0; i < 10; i++) {

            while (true) {
                System.out.print("Answer " + (i + 1) + ": ");
                answerKey[i] = Character.toUpperCase(sc.next().charAt(0));

                if (answerKey[i] == 'A' || answerKey[i] == 'B' ||
                    answerKey[i] == 'C' || answerKey[i] == 'D') {
                    break;
                } else {
                    System.out.println("Invalid Answer! Enter A, B, C or D.");
                }
            }
        }

        System.out.println("\nEnter Student Responses (Use X for Unattempted):");

        for (int i = 0; i < 10; i++) {

            while (true) {
                System.out.print("Response " + (i + 1) + ": ");
                responses[i] = Character.toUpperCase(sc.next().charAt(0));

                if (responses[i] == 'A' || responses[i] == 'B' ||
                    responses[i] == 'C' || responses[i] == 'D' ||
                    responses[i] == 'X') {
                    break;
                } else {
                    System.out.println("Invalid Response! Enter A, B, C, D or X.");
                }
            }
        }

        
        for (int i = 0; i < 10; i++) {

            if (responses[i] == 'X') {
                unattempted++;
            } else if (responses[i] == answerKey[i]) {
                correct++;
            } else {
                incorrect++;
            }
        }

        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);

        sc.close();

	}

}