import java.util.Scanner;
import java.util.ArrayList;

// Guest class to hold information about guests
class Guest {
    String name;
    int age;
    String roomType;

    // Constructor
    public Guest(String name, int age, String roomType) {
        this.name = name;
        this.age = age;
        this.roomType = roomType;
    }

    // Display guest details
    public void displayGuestDetails() {
        System.out.println("Guest Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Room Type: " + roomType);
    }
}

// Room class to hold information about a room
class Room {
    int roomNumber;
    boolean isAvailable;
    String roomType;

    // Constructor
    public Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isAvailable = true;  // All rooms are available initially
    }

    // Book the room
    public void bookRoom() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Room " + roomNumber + " has been booked successfully.");
        } else {
            System.out.println("Room " + roomNumber + " is not available.");
        }
    }

    // Release the room
    public void releaseRoom() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Room " + roomNumber + " is now available.");
        } else {
            System.out.println("Room " + roomNumber + " is already available.");
        }
    }

    // Display room details
    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Availability: " + (isAvailable ? "Available" : "Booked"));
    }
}

// HotelManagementSystem class to manage the hotel
public class HotelManagementSystem {

    static ArrayList<Guest> guests = new ArrayList<>();
    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize some rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(103, "Suite"));
        
        // Menu for the system
        while (true) {
            System.out.println("\nHotel Management System");
            System.out.println("1. Add Guest");
            System.out.println("2. Display All Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Release Room");
            System.out.println("5. Display All Guests");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addGuest();
                    break;
                case 2:
                    displayRooms();
                    break;
                case 3:
                    bookRoom();
                    break;
                case 4:
                    releaseRoom();
                    break;
                case 5:
                    displayGuests();
                    break;
                case 6:
                    System.out.println("Exiting the system...");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Method to add a guest
    public static void addGuest() {
        scanner.nextLine();  // Consume newline left-over
        System.out.print("Enter guest name: ");
        String name = scanner.nextLine();
        System.out.print("Enter guest age: ");
        int age = scanner.nextInt();
        scanner.nextLine();  // Consume newline left-over
        System.out.print("Enter room type (Single/Double/Suite): ");
        String roomType = scanner.nextLine();

        Guest guest = new Guest(name, age, roomType);
        guests.add(guest);
        System.out.println("Guest " + name + " has been added.");
    }

    // Method to display all rooms
    public static void displayRooms() {
        System.out.println("\nAll Rooms:");
        for (Room room : rooms) {
            room.displayRoomDetails();
        }
    }

    // Method to book a room
    public static void bookRoom() {
        System.out.print("Enter room number to book: ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine();  // Consume newline left-over
        boolean roomFound = false;

        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                roomFound = true;
                room.bookRoom();
                break;
            }
        }

        if (!roomFound) {
            System.out.println("Room number not found.");
        }
    }

    // Method to release a room
    public static void releaseRoom() {
        System.out.print("Enter room number to release: ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine();  // Consume newline left-over
        boolean roomFound = false;

        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                roomFound = true;
                room.releaseRoom();
                break;
            }
        }

        if (!roomFound) {
            System.out.println("Room number not found.");
        }
    }

    // Method to display all guests
    public static void displayGuests() {
        System.out.println("\nAll Guests:");
        for (Guest guest : guests) {
            guest.displayGuestDetails();
        }
    }
}
