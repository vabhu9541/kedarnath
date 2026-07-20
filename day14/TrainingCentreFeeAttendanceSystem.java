package day14;

import java.util.Scanner;

class Learner {

    String id;
    String name;
    double courseFee;
    double amountPaid;
    int attendance[];


    // Constructor
    Learner(String id, String name, double courseFee,
            double amountPaid, int attendance[]) {

        this.id = id;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }


    double calculatePendingFee() {

        return courseFee - amountPaid;
    }


    double calculateAttendancePercentage() {

        int present = 0;

        for(int i = 0; i < attendance.length; i++) {

            if(attendance[i] == 1)
                present++;
        }

        return (present / 7.0) * 100;
    }


    String isCertificateEligible() {

        if(calculatePendingFee() > 0) {

            return "Not Eligible (fee pending)";
        }

        else if(calculateAttendancePercentage() < 75) {

            return "Not Eligible (attendance shortage)";
        }

        else {

            return "Eligible";
        }
    }


    void displayReport() {

        System.out.println("\nLEARNER REPORT");

        System.out.println("ID: " + id);

        System.out.println("Name: " + name);

        System.out.printf(
            "Pending Fee: Rs. %.2f%n",
            calculatePendingFee()
        );

        System.out.printf(
            "Attendance: %.2f%%%n",
            calculateAttendancePercentage()
        );

        System.out.println(
            "Certificate Eligibility: " 
            + isCertificateEligible()
        );
    }
}



public class TrainingCentreFeeAttendanceSystem {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.print("Number of learners: ");
        int n = sc.nextInt();


        Learner learners[] = new Learner[n];


        for(int i = 0; i < n; i++) {


            System.out.println("\nLearner " + (i + 1));


            sc.nextLine();

            System.out.print("Learner ID: ");
            String id = sc.nextLine();


            System.out.print("Name: ");
            String name = sc.nextLine();



            double fee;

            while(true) {

                System.out.print("Course Fee: ");
                fee = sc.nextDouble();

                if(fee >= 0)
                    break;

                else
                    System.out.println("Invalid fee!");
            }



            double paid;

            while(true) {

                System.out.print("Amount Paid: ");
                paid = sc.nextDouble();

                if(paid >= 0 && paid <= fee)
                    break;

                else
                    System.out.println("Invalid payment!");
            }



            int attendance[] = new int[7];


            System.out.println(
                "Enter attendance (1 = Present, 0 = Absent)"
            );


            for(int j = 0; j < 7; j++) {


                while(true) {

                    System.out.print("Session " + (j+1) + ": ");

                    attendance[j] = sc.nextInt();


                    if(attendance[j] == 0 || attendance[j] == 1)
                        break;

                    else
                        System.out.println(
                            "Enter only 0 or 1"
                        );
                }
            }



            learners[i] = new Learner(
                    id,
                    name,
                    fee,
                    paid,
                    attendance
            );
        }



        for(int i = 0; i < n; i++) {

            learners[i].displayReport();

        }


        sc.close();

    }
}