package day7;

import java.util.Scanner;

public class WeeklyAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int attendance[] = new int[7];
        int present = 0;
        int absent;
        double percentage;

        System.out.println("Enter attendance for 7 days (1 = Present, 0 = Absent):");

        for (int i = 0; i < 7; i++) {

            while (true) {
                System.out.print("Day " + (i + 1) + ": ");
                attendance[i] = sc.nextInt();

                if (attendance[i] == 0 || attendance[i] == 1) {
                    break;
                } else {
                    System.out.println("Invalid input! Enter only 0 or 1.");
                }
            }
        }

        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                present++;
            }
        }

        absent = 7 - present;
        percentage = (present / 7.0) * 100;

        System.out.println("\nWEEKLY ATTENDANCE");

        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1)
                System.out.println("Day " + (i + 1) + ": Present");
            else
                System.out.println("Day " + (i + 1) + ": Absent");
        }

        System.out.println("Present Days: " + present);
        System.out.println("Absent Days: " + absent);
        System.out.printf("Attendance: %.2f%%", percentage);

        sc.close();
    }
}