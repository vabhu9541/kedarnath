package day3;

import java.util.Scanner;

public class CollegeAdmissionProfile {

    public static void main(String[] args) {

        // Creating Scanner object for input
        Scanner sc = new Scanner(System.in);


        // Taking student details

        System.out.print("Name: ");
        String name = sc.nextLine();


        System.out.print("Roll Number: ");
        int rollNumber = sc.nextInt();


        sc.nextLine(); // clearing buffer


        System.out.print("Programme: ");
        String programme = sc.nextLine();


        System.out.print("Semester: ");
        int semester = sc.nextInt();


        sc.nextLine();


        System.out.print("Email: ");
        String email = sc.nextLine();


        System.out.print("City: ");
        String city = sc.nextLine();



        // Displaying admission profile

        System.out.println("\nADMISSION PROFILE");

        System.out.println("Name: " + name);

        System.out.println("Roll Number: " + rollNumber);

        System.out.println("Programme: " + programme);

        System.out.println("Semester: " + semester);

        System.out.println("Email: " + email);

        System.out.println("City: " + city);



        sc.close();
    }
}