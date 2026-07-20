package day9;

import java.util.Scanner;

public class QuizResponseEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Answer key
        char answerKey[] = {'A', 'B', 'C', 'D', 'A', 'B', 'C', 'D', 'A', 'B'};

        // Student responses
        char responses[] = new char[10];

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;
        int score;

        System.out.println("Enter student responses (A/B/C/D/X):");

        // Read responses with validation
        for (int i = 0; i < responses.length; i++) {

            while (true) {

                System.out.print("Question " + (i + 1) + ": ");
                responses[i] = Character.toUpperCase(sc.next().charAt(0));

                if (responses[i] == 'A' || responses[i] == 'B' ||
                    responses[i] == 'C' || responses[i] == 'D' ||
                    responses[i] == 'X') {
                    break;
                } else {
                    System.out.println("Invalid input! Enter A, B, C, D or X.");
                }
            }
        }

        // Compare responses with answer key
        for (int i = 0; i < answerKey.length; i++) {

            if (responses[i] == 'X') {
                unattempted++;
            }
            else if (responses[i] == answerKey[i]) {
                correct++;
            }
            else {
                incorrect++;
            }
        }

        // Marking Rule
        // +1 for correct
        // 0 for incorrect or unattempted
        score = correct;

        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);
        System.out.println("Score: " + score);

        sc.close();
    }
}