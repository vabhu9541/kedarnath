package day6;

import java.util.Scanner;

public class CampusAreaUtility {



    static double area(double side) {

        return side * side;

    }



    static double area(double length, double width) {

        return length * width;

    }



    static double area(int radius) {

        return Math.PI * radius * radius;

    }





    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circle");


        System.out.print("Choice: ");
        int choice = sc.nextInt();



        double result = 0;


        String shape = "";



        switch(choice) {


            case 1:

                System.out.print("Side: ");
                double side = sc.nextDouble();


                if(side <= 0) {
                    System.out.println("Invalid side");
                    return;
                }


                result = area(side);
                shape = "Square";

                break;



            case 2:


                System.out.print("Length: ");
                double length = sc.nextDouble();


                System.out.print("Width: ");
                double width = sc.nextDouble();


                if(length <=0 || width<=0) {
                    System.out.println("Invalid value");
                    return;
                }


                result = area(length,width);
                shape = "Rectangle";

                break;



            case 3:


                System.out.print("Radius: ");
                int radius = sc.nextInt();


                if(radius <=0) {
                    System.out.println("Invalid radius");
                    return;
                }


                result = area(radius);
                shape = "Circle";

                break;



            default:

                System.out.println("Invalid choice");
                return;

        }




        System.out.println("\nAREA RESULT");

        System.out.println("Shape: " + shape);


        System.out.printf(
                "Area: %.2f square units",
                result
        );


        sc.close();

    }
}