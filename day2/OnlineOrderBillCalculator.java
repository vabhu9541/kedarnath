package day2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        double price;
        int quantity;
        double deliveryCharge;
        double discountPercentage;



        System.out.print("Item price: ");
        price = sc.nextDouble();


        System.out.print("Quantity: ");
        quantity = sc.nextInt();


        System.out.print("Delivery charge: ");
        deliveryCharge = sc.nextDouble();


        System.out.print("Discount percentage: ");
        discountPercentage = sc.nextDouble();



        if(price < 0 || quantity <= 0 ||
           deliveryCharge < 0 ||
           discountPercentage < 0 ||
           discountPercentage > 100) {

            System.out.println("Invalid input");
            sc.close();
            return;
        }



        double subtotal = price * quantity;


        double discountAmount =
                subtotal * discountPercentage / 100;


        double finalAmount =
                subtotal - discountAmount + deliveryCharge;



        System.out.println("\nORDER BILL");


        System.out.printf(
            "Subtotal: Rs. %.2f\n",
            subtotal
        );


        System.out.printf(
            "Discount: Rs. %.2f\n",
            discountAmount
        );


        System.out.printf(
            "Delivery Charge: Rs. %.2f\n",
            deliveryCharge
        );


        System.out.printf(
            "Final Payable Amount: Rs. %.2f\n",
            finalAmount
        );


        sc.close();

    }
}