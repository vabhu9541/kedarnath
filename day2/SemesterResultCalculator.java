package day2;

import java.util.Scanner;

public class SemesterResultCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int mark1, mark2, mark3, mark4, mark5;


        while(true) {

            System.out.print("Enter marks of 5 subjects: ");

            mark1 = sc.nextInt();
            mark2 = sc.nextInt();
            mark3 = sc.nextInt();
            mark4 = sc.nextInt();
            mark5 = sc.nextInt();


            if(mark1>=0 && mark1<=100 &&
               mark2>=0 && mark2<=100 &&
               mark3>=0 && mark3<=100 &&
               mark4>=0 && mark4<=100 &&
               mark5>=0 && mark5<=100)
                break;

            else
                System.out.println("Marks should be between 0-100");
        }



        int total = mark1 + mark2 + mark3 + mark4 + mark5;

        double percentage = total / 5.0;


        boolean pass = percentage >= 40;


        System.out.println("\nSEMESTER RESULT");

        System.out.println("Total Marks: " + total + " / 500");

        System.out.printf("Percentage: %.2f%%\n", percentage);


        if(pass)
            System.out.println("Result: PASS");
        else
            System.out.println("Result: FAIL");


        sc.close();

    }
}