package com.housekeeping;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HousekeepingManager {
    
    // List to store all Room objects
    private List<Room> rooms;
    private Scanner scanner;

    public HousekeepingManager() {
        rooms = new ArrayList<>();
        scanner = new Scanner(System.in);
        initializeRooms(); // Setup initial rooms for testing
    }

    //Sets up a few rooms with different initial statuses.
     
    private void initializeRooms() {
        rooms.add(new Room(101));
        rooms.add(new Room(102));
        rooms.add(new Room(103)); // Will be CLEAN
        rooms.add(new Room(201)); // Will be SERVICING
        rooms.add(new Room(202));
        
        // Setting up initial variations
        rooms.get(2).setStatus(RoomStatus.CLEAN); 
        rooms.get(3).setStatus(RoomStatus.SERVICING); 
        
        System.out.println("System Initialized with " + rooms.size() + " rooms.");
    }

    // Utility Methods
    
    //Finds a room by its number. Returns null if not found.
    private Room findRoom(int number) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == number) {
                return room;
            }
        }
        return null;
    }
    
    // Handles safe integer input from the user
    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("❌ Invalid input. Please enter a number.");
            System.out.print("Enter choice: ");
            scanner.next(); // Consume the invalid input
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline left by nextInt()
        return input;
    }

    // Management Features 

    // Displays all rooms and their status. 
    private void displayAllRooms() {
        System.out.println("\n--- 🏠 All Room Statuses ---");
        if (rooms.isEmpty()) {
            System.out.println("No rooms registered.");
            return;
        }
        for (Room room : rooms) {
            System.out.println(room);
        }
        System.out.println("-----------------------------\n");
    }
    
    /** Displays rooms filtered by a specific status. */
    private void displayFilteredRooms(RoomStatus filterStatus) {
        System.out.println("\n--- 🔎 Rooms with Status: " + filterStatus + " ---");
        boolean found = false;
        for (Room room : rooms) {
            if (room.getStatus() == filterStatus) {
                System.out.println(room);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms found with status: " + filterStatus + ".");
        }
        System.out.println("----------------------------------------\n");
    }

    /** Handles the process of updating a room's status. */
    private void updateRoomStatus() {
        System.out.print("Enter room number to update: ");
        int roomNum = getIntInput();
        Room room = findRoom(roomNum);

        if (room == null) {
            System.out.println("❌ Error: Room " + roomNum + " not found.");
            return;
        }

        System.out.println("\nCurrent Status for Room " + roomNum + ": " + room.getStatus());
        System.out.println("Select New Status:");
        System.out.println("1. " + RoomStatus.CLEAN + " (Ready for new guest)");
        System.out.println("2. " + RoomStatus.DIRTY + " (Needs cleaning)");
        System.out.println("3. " + RoomStatus.SERVICING + " (Maintenance needed)");
        System.out.print("Enter choice (1-3): ");

        int choice = getIntInput();
        RoomStatus newStatus = null;

        switch (choice) {
            case 1: newStatus = RoomStatus.CLEAN; break;
            case 2: newStatus = RoomStatus.DIRTY; break;
            case 3: newStatus = RoomStatus.SERVICING; break;
            default: 
                System.out.println("❌ Invalid choice. Status not changed.");
                return;
        }

        room.setStatus(newStatus);
        System.out.println("\n✅ Success! Room " + roomNum + " status updated to **" + newStatus + "**.");
    }
    
    // --- Main Menu and Execution ---

    public void run() {
        int choice;
        do {
            System.out.println("\n===== 🛎️  Housekeeping Management System =====");
            System.out.println("1. Display All Room Statuses");
            System.out.println("2. Display DIRTY Rooms (Priority List)");
            System.out.println("3. Display SERVICING Rooms");
            System.out.println("4. Update Room Status");
            System.out.println("5. Exit System");
            System.out.print("Enter your choice: ");

            choice = getIntInput();

            switch (choice) {
                case 1:
                    displayAllRooms();
                    break;
                case 2:
                    displayFilteredRooms(RoomStatus.DIRTY);
                    break;
                case 3:
                    displayFilteredRooms(RoomStatus.SERVICING);
                    break;
                case 4:
                    updateRoomStatus();
                    break;
                case 5:
                    System.out.println("\n--- Exiting System. Goodbye! ---");
                    break;
                default:
                    System.out.println("❌ Invalid option. Please try again.");
            }
        } while (choice != 5);
        scanner.close();
    }

    //The entry point of the application. 
    public static void main(String[] args) {
        HousekeepingManager manager = new HousekeepingManager();
        manager.run();
    }
}