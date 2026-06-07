import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "bookings.txt";

    public static void main(String[] args) {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        while (true) {
            System.out.println("\n1. View Rooms\n2. Book Room\n3. Cancel Booking\n4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            System.out.println("Room " + r.roomNumber + " | " + r.type + " | " +
                    (r.isBooked ? "Booked" : "Available"));
        }
    }

    static void bookRoom() {
        System.out.print("Enter room number to book: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {
                r.isBooked = true;
                saveBooking(r);
                System.out.println("Payment Successful. Room Booked!");
                return;
            }
        }
        System.out.println("Room not available.");
    }

    static void cancelBooking() {
        System.out.print("Enter room number to cancel: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && r.isBooked) {
                r.isBooked = false;
                System.out.println("Booking Cancelled.");
                return;
            }
        }
        System.out.println("No booking found.");
    }

    static void saveBooking(Room room) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write("Room " + room.roomNumber + " booked (" + room.type + ")\n");
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}
