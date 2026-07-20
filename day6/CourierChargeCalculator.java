package day6;

import java.util.Scanner;

public class CourierChargeCalculator {


    static double calculateCharge(double weight) {

        return weight * 50;   // Local delivery

    }


    static double calculateCharge(double weight, double distance) {

        return (weight * 50) + (distance * 1.5); // Outstation

    }



    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println("1. Local");
        System.out.println("2. Outstation");

        System.out.print("Delivery type: ");
        int type = sc.nextInt();


        System.out.print("Weight: ");
        double weight = sc.nextDouble();



        if(weight <= 0) {

            System.out.println("Invalid weight");
            return;

        }


        double charge;



        if(type == 1) {


            charge = calculateCharge(weight);


            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Local");


        }

        else if(type == 2) {


            System.out.print("Distance: ");
            double distance = sc.nextDouble();


            if(distance <= 0) {

                System.out.println("Invalid distance");
                return;

            }


            charge = calculateCharge(weight, distance);


            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Outstation");
            System.out.println("Distance: " + distance + " km");


        }

        else {

            System.out.println("Invalid delivery type");
            return;

        }



        System.out.println("Weight: " + weight + " kg");


        System.out.printf(
                "Charge: Rs. %.2f",
                charge
        );


        sc.close();

    }
}