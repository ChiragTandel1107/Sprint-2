
package hotelmanagement;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class RoomNotFoundException extends Exception {
    public RoomNotFoundException(String message) {
        super(message);
    }
}

class DuplicateRoomException extends Exception {
    public DuplicateRoomException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Room {
    int roomId;
    String roomType;
    String customerName;
    int days;
    double price;

    Room(int roomId, String roomType,
         String customerName, int days, double price) {

        this.roomId = roomId;
        this.roomType = roomType;
        this.customerName = customerName;
        this.days = days;
        this.price = price;
    }

    void display() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Type: " + roomType);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Days: " + days);
        System.out.println("Price Per Day: " + price);
        System.out.println("Total Bill: " + (days * price));
        System.out.println("------------------------");
    }
}

public class HotelManagementSystem {

    static HashMap<Integer, Room> rooms = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // Add Room
    static void addRoom() throws DuplicateRoomException,
                                 InvalidPriceException {

        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (rooms.containsKey(id)) {
            throw new DuplicateRoomException(
                    "Room ID already exists!");
        }

        System.out.print("Enter Room Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        if (days <= 0) {
            throw new IllegalArgumentException(
                    "Days must be greater than zero!");
        }

        System.out.print("Enter Price Per Day: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Room price must be greater than zero!");
        }

        Room r = new Room(id, type, name, days, price);
        rooms.put(id, r);

        System.out.println("Room booked successfully!");
    }

    static void displayRooms() {

        if (rooms.isEmpty()) {
            System.out.println("No rooms booked!");
            return;
        }

        for (Map.Entry<Integer, Room> entry :
                rooms.entrySet()) {

            entry.getValue().display();
        }
    }

    static void searchRoom() throws RoomNotFoundException {

        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();

        if (!rooms.containsKey(id)) {
            throw new RoomNotFoundException(
                    "Room not found!");
        }

        rooms.get(id).display();
    }

    static void updateRoom() throws RoomNotFoundException,
                                    InvalidPriceException {

        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!rooms.containsKey(id)) {
            throw new RoomNotFoundException(
                    "Room not found!");
        }

        Room r = rooms.get(id);

        System.out.print("Enter New Room Type: ");
        r.roomType = sc.nextLine();

        System.out.print("Enter New Customer Name: ");
        r.customerName = sc.nextLine();

        System.out.print("Enter New Number of Days: ");
        int days = sc.nextInt();

        if (days <= 0) {
            throw new IllegalArgumentException(
                    "Days must be greater than zero!");
        }

        System.out.print("Enter New Price Per Day: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid room price!");
        }

        r.days = days;
        r.price = price;

        System.out.println("Room details updated successfully!");
    }

    static void deleteRoom() throws RoomNotFoundException {

        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();

        if (!rooms.containsKey(id)) {
            throw new RoomNotFoundException(
                    "Room not found!");
        }

        rooms.remove(id);

        System.out.println("Room booking deleted successfully!");
    }

    static void searchByType() {

        sc.nextLine();

        System.out.print("Enter Room Type: ");
        String type = sc.nextLine();

        boolean found = false;

        for (Room r : rooms.values()) {

            if (r.roomType.equalsIgnoreCase(type)) {
                r.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No rooms found for this type!");
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {

                System.out.println(
                        "\n===== HOTEL MANAGEMENT SYSTEM =====");

                System.out.println("1. Book Room");
                System.out.println("2. Display All Bookings");
                System.out.println("3. Search Booking");
                System.out.println("4. Update Booking");
                System.out.println("5. Delete Booking");
                System.out.println("6. Search By Room Type");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addRoom();
                        break;

                    case 2:
                        displayRooms();
                        break;

                    case 3:
                        searchRoom();
                        break;

                    case 4:
                        updateRoom();
                        break;

                    case 5:
                        deleteRoom();
                        break;

                    case 6:
                        searchByType();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (RoomNotFoundException |
                     DuplicateRoomException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
