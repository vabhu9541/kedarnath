package day14;

import java.util.Scanner;


class Vehicle {

    String vehicleNumber;
    int type;
    int hours;


    Vehicle(String vehicleNumber, int type, int hours) {

        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.hours = hours;
    }
}



class ParkingTicket {

    Vehicle vehicle;
    double fee;


    ParkingTicket(Vehicle vehicle) {

        this.vehicle = vehicle;
        calculateFee();
    }


    void calculateFee() {


        if(vehicle.type == 1) {

            // Two wheeler
            fee = vehicle.hours * 10;

        }

        else if(vehicle.type == 2) {

            // Car
            fee = vehicle.hours * 15;

        }

        else {

            fee = vehicle.hours * 20;
        }
    }


    String getVehicleType() {

        if(vehicle.type == 1)
            return "Two-wheeler";

        else if(vehicle.type == 2)
            return "Car";

        else
            return "Other";
    }


    void displayTicket(int number) {

        System.out.println(
            "TICKET " + number + ": " +
            vehicle.vehicleNumber +
            ", " +
            getVehicleType() +
            ", " +
            vehicle.hours +
            " hours, Fee Rs. " +
            (int)fee
        );
    }
}



public class UniversityParkingTicketSystem {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.print("Number of vehicles: ");
        int n = sc.nextInt();


        ParkingTicket tickets[] = new ParkingTicket[n];


        double totalRevenue = 0;


        for(int i = 0; i < n; i++) {


            System.out.println("\nVehicle " + (i+1));


            sc.nextLine();

            System.out.print("Vehicle Number: ");
            String number = sc.nextLine();


            int type;


            while(true) {

                System.out.print("Type (1-Two Wheeler, 2-Car): ");
                type = sc.nextInt();


                if(type == 1 || type == 2)
                    break;

                else
                    System.out.println("Invalid type");
            }



            System.out.print("Hours: ");
            int hours = sc.nextInt();


            while(hours <= 0) {

                System.out.println("Hours must be positive");
                System.out.print("Hours: ");
                hours = sc.nextInt();
            }



            Vehicle v = new Vehicle(
                    number,
                    type,
                    hours
            );


            tickets[i] = new ParkingTicket(v);


            totalRevenue += tickets[i].fee;

        }



        System.out.println();


        for(int i = 0; i < n; i++) {

            tickets[i].displayTicket(i+1);

        }


        System.out.println(
            "Total Revenue: Rs. " +
            (int)totalRevenue
        );


        sc.close();

    }
}