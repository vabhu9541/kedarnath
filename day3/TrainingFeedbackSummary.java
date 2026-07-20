package day3;

import java.util.Scanner;

public class TrainingFeedbackSummary {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);



        // Input section

        System.out.print("Student Name: ");
        String name = sc.nextLine();


        int content;
        int explanation;
        int practical;



        while(true) {

            System.out.print("Content rating: ");
            content = sc.nextInt();

            if(content >= 1 && content <= 5)
                break;

            else
                System.out.println("Rating must be between 1-5");
        }



        while(true) {

            System.out.print("Explanation rating: ");
            explanation = sc.nextInt();

            if(explanation >= 1 && explanation <= 5)
                break;

            else
                System.out.println("Rating must be between 1-5");
        }



        while(true) {

            System.out.print("Practical rating: ");
            practical = sc.nextInt();

            if(practical >= 1 && practical <= 5)
                break;

            else
                System.out.println("Rating must be between 1-5");
        }



        // Processing section

        int total = content + explanation + practical;


        double average = total / 3.0;



        // Output section

        System.out.println("\nTRAINING FEEDBACK");


        System.out.println("Student: " + name);


        System.out.println(
            "Content: " + content + "/5"
        );


        System.out.println(
            "Explanation: " + explanation + "/5"
        );


        System.out.println(
            "Practical Work: " + practical + "/5"
        );


        System.out.printf(
            "Average Rating: %.2f/5",
            average
        );



        sc.close();

    }
}