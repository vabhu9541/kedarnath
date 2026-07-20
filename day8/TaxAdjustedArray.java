package day8;

import java.util.Scanner;

public class TaxAdjustedArray {

    static Scanner sc = new Scanner(System.in);

    public static double[] addTax(double[] prices, double taxRate) {

        double adjusted[] = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {
            adjusted[i] = prices[i] + (prices[i] * taxRate / 100);
        }

        return adjusted;
    }

    public static void main(String[] args) {

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        double prices[] = new double[n];

        for (int i = 0; i < n; i++) {

            while (true) {
                System.out.print("Price of item " + (i + 1) + ": ");
                prices[i] = sc.nextDouble();

                if (prices[i] >= 0)
                    break;
                else
                    System.out.println("Price cannot be negative.");
            }
        }

        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        double adjusted[] = addTax(prices, gst);

        System.out.println("\nORIGINAL PRICES");

        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f ", prices[i]);
        }

        System.out.println("\nGST-ADJUSTED PRICES");

        for (int i = 0; i < adjusted.length; i++) {
            System.out.printf("%.2f ", adjusted[i]);
        }

        sc.close();
    }
}