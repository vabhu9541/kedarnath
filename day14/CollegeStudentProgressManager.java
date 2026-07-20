package day14;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int marks[];
    double attendance;


    Student(int rollNo, String name, int marks[], double attendance) {

        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }


    int calculateTotal() {

        int total = 0;

        for(int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total;
    }


    double calculateAverage() {

        return calculateTotal() / 5.0;
    }


    String calculateResult() {

        for(int i = 0; i < marks.length; i++) {

            if(marks[i] < 40)
                return "FAIL";
        }

        return "PASS";
    }


    String attendanceStatus() {

        if(attendance >= 75)
            return "Satisfactory";
        else
            return "Shortage";
    }


    void displayReport() {

        System.out.printf(
            "%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s%n",
            rollNo,
            name,
            calculateTotal(),
            calculateAverage(),
            calculateResult(),
            attendanceStatus()
        );
    }
}


public class CollegeStudentProgressManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Number of students: ");
        int n = sc.nextInt();


        Student students[] = new Student[n];


        for(int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i+1));


            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();


            int marks[] = new int[5];


            for(int j = 0; j < 5; j++) {

                while(true) {

                    System.out.print("Subject " + (j+1) + " Marks: ");
                    marks[j] = sc.nextInt();


                    if(marks[j] >= 0 && marks[j] <= 100)
                        break;

                    else
                        System.out.println("Enter marks between 0-100");
                }
            }


            double attendance;


            while(true) {

                System.out.print("Attendance: ");
                attendance = sc.nextDouble();


                if(attendance >= 0 && attendance <= 100)
                    break;

                else
                    System.out.println("Invalid attendance");
            }


            students[i] = new Student(
                    roll,
                    name,
                    marks,
                    attendance
            );
        }


        System.out.println("\nCLASS REPORT");


        for(int i = 0; i < n; i++) {

            students[i].displayReport();

        }


        sc.close();
    }
}