package day6;

import java.util.Scanner;

public class ElectricityConsumptionEstimator {



    static double calculateBill(int units) {

        return units * 6;

    }



    static double calculateBill(int units, double equipmentCharge) {

        return (units * 6) + equipmentCharge;

    }




    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println("1. Room");
        System.out.println("2. Laboratory");


        System.out.print("Consumer type: ");
        int type = sc.nextInt();



        System.out.print("Units: ");
        int units = sc.nextInt();



        if(units < 0) {

            System.out.println("Invalid units");
            return;

        }



        double total;



        System.out.println("\nELECTRICITY ESTIMATE");



        if(type == 1) {


            total = calculateBill(units);


            System.out.println("Type: Room");


            System.out.printf(
                    "Energy Charge: Rs. %.2f\n",
                    total
            );


        }


        else if(type == 2) {


            System.out.print("Fixed equipment charge: ");
            double charge = sc.nextDouble();



            total = calculateBill(units,charge);



            System.out.println("Type: Laboratory");


            System.out.printf(
                    "Energy Charge: Rs. %.2f\n",
                    units * 6.0
            );


            System.out.printf(
                    "Equipment Charge: Rs. %.2f\n",
                    charge
            );


            System.out.printf(
                    "Total Cost: Rs. %.2f",
                    total
            );


        }


        else {

            System.out.println("Invalid type");

        }



        sc.close();

    }
}