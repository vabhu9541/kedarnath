package day5;

import java.util.Scanner;

public class ModularStudentResultService {


    static int calculateTotal(int a, int b, int c, int d, int e) {

        return a + b + c + d + e;
    }


    static double calculatePercentage(int total, int maximumMarks) {

        return (total * 100.0) / maximumMarks;
    }


    static boolean isPassed(double percentage) {

        return percentage >= 40;
    }



    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        int marks[] = new int[5];


        for(int i = 0; i < 5; i++) {


            while(true) {

                System.out.print("Enter marks: ");
                marks[i] = sc.nextInt();


                if(marks[i] >= 0 && marks[i] <= 100)
                    break;

                else
                    System.out.println("Marks should be 0-100");
            }
        }



        int total = calculateTotal(
                marks[0],
                marks[1],
                marks[2],
                marks[3],
                marks[4]
        );


        double percentage =
                calculatePercentage(total,500);



        boolean result = isPassed(percentage);



        System.out.println("\nSTUDENT RESULT");


        System.out.println("Total: " + total);


        System.out.printf(
                "Percentage: %.2f%%\n",
                percentage
        );


        if(result)
            System.out.println("Status: PASS");

        else
            System.out.println("Status: FAIL");



        sc.close();

    }
}