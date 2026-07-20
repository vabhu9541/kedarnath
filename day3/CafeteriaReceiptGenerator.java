package day3;

import java.util.Scanner;

public class CafeteriaReceiptGenerator {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.print("Item name: ");
        String itemName = sc.nextLine();


        System.out.print("Unit price: ");
        double price = sc.nextDouble();


        System.out.print("Quantity: ");
        int quantity = sc.nextInt();


        System.out.print("GST rate: ");
        double gstRate = sc.nextDouble();



        if(price < 0 || quantity <= 0 || gstRate < 0) {

            System.out.println("Invalid input");

            sc.close();
            return;
        }



        double subtotal = price * quantity;


        double gstAmount = subtotal * gstRate / 100;


        double grandTotal = subtotal + gstAmount;



        System.out.println("\n----------------------");

        System.out.println("CAFETERIA RECEIPT");

        System.out.println("----------------------");


        System.out.println("Item: " + itemName);


        System.out.printf(
            "Subtotal: Rs. %.2f\n",
            subtotal
        );


        System.out.printf(
            "GST: Rs. %.2f\n",
            gstAmount
        );


        System.out.printf(
            "Grand Total: Rs. %.2f\n",
            grandTotal
        );



        sc.close();

    }
}