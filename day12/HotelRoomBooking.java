package day12;

class Room {

    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

    Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        available = true;
    }

    void bookRoom(int days) {

        if (!available) {
            System.out.println("Room already booked.");
            return;
        }

        available = false;

        double amount = dailyRate * days;

        System.out.println("\nBOOKING DETAILS");
        System.out.println("Room: " + roomNumber + " - " + roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f%n", amount);
        System.out.println("Status: Booked");
    }
}

public class HotelRoomBooking {

    public static void main(String[] args) {

        Room room1 = new Room(305, "Deluxe", 2500);
        Room room2 = new Room(201, "Standard", 1800);

        room1.bookRoom(3);
        room1.bookRoom(2);

        room2.bookRoom(2);
    }
}