package day8;



import java.util.Scanner;

public class ClassAttendanceAnalysis {

    static Scanner sc = new Scanner(System.in);

    public static void readAttendance(double[] values) {
        for (int i = 0; i < values.length; i++) {
            while (true) {
                System.out.print("Enter attendance of student " + (i + 1) + ": ");
                values[i] = sc.nextDouble();

                if (values[i] >= 0 && values[i] <= 100) {
                    break;
                } else {
                    System.out.println("Attendance must be between 0 and 100.");
                }
            }
        }
    }

    public static double calculateAverage(double[] values) {
        double total = 0;

        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }

        return total / values.length;
    }

    public static int countShortage(double[] values, double limit) {
        int count = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] < limit) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        double attendance[] = new double[n];

        readAttendance(attendance);

        double average = calculateAverage(attendance);
        int shortage = countShortage(attendance, 75);

        System.out.println("\nCLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%\n", average);
        System.out.println("Students Below 75%: " + shortage);

        sc.close();
    }
}