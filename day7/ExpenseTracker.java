package day7;

import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double expense[] = new double[7];

        double total = 0;
        double average;
        double budget;
        int overBudget = 0;

        System.out.println("Enter expenses for 7 days:");

        for (int i = 0; i < 7; i++) {

            while (true) {
                System.out.print("Day " + (i + 1) + ": ");
                expense[i] = sc.nextDouble();

                if (expense[i] >= 0) {
                    break;
                } else {
                    System.out.println("Expense cannot be negative.");
                }
            }
        }

        System.out.print("Enter daily budget limit: ");
        budget = sc.nextDouble();

        for (int i = 0; i < 7; i++) {

            total += expense[i];

            if (expense[i] > budget)
                overBudget++;
        }

        average = total / 7;

        System.out.println("\nEXPENSE REPORT");

        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d: Rs. %.2f\n", (i + 1), expense[i]);
        }

        System.out.printf("Total Spending: Rs. %.2f\n", total);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", average);
        System.out.println("Days Above Budget: " + overBudget);

        sc.close();
    }
}