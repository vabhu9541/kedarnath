package day8;

import java.util.Scanner;

public class MonthlySalesPerformance {

    static Scanner sc = new Scanner(System.in);

    public static void readSales(double[] sales) {

        for (int i = 0; i < sales.length; i++) {

            while (true) {
                System.out.print("Month " + (i + 1) + ": ");
                sales[i] = sc.nextDouble();

                if (sales[i] >= 0)
                    break;
                else
                    System.out.println("Sales cannot be negative.");
            }
        }
    }

    public static double calculateTotal(double[] sales) {

        double total = 0;

        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }

        return total;
    }

    public static double calculateAverage(double[] sales) {
        return calculateTotal(sales) / sales.length;
    }

    public static int countTargetMonths(double[] sales, double target) {

        int count = 0;

        for (int i = 0; i < sales.length; i++) {

            if (sales[i] >= target)
                count++;
        }

        return count;
    }

    public static void main(String[] args) {

        double sales[] = new double[12];

        System.out.println("Enter sales for 12 months:");
        readSales(sales);

        System.out.print("Enter target: ");
        double target = sc.nextDouble();

        System.out.println("\nSALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f\n", calculateTotal(sales));
        System.out.printf("Average Monthly Sales: Rs. %.2f\n", calculateAverage(sales));
        System.out.println("Months Achieving Target: " + countTargetMonths(sales, target));

        sc.close();
    }
}