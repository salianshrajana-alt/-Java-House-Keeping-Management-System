package com.housekeeping;

public class Room {
    private int roomNumber;
    private RoomStatus status;

    /**
     * Constructor for a new Room.
     * @param roomNumber The unique number of the room.
     */
    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        // Default status is DIRTY, assuming it needs cleaning before next check-in
        this.status = RoomStatus.DIRTY; 
    }

    // Getters
    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomStatus getStatus() {
        return status;
    }

    // Setter
    public void setStatus(RoomStatus newStatus) {
        this.status = newStatus;
    }

    /**
     * Overrides the default toString() method for a clean display in the terminal.
     */
    @Override
    public String toString() {
        // Use a simple formatting to align the output
        return String.format("Room %-4d | Status: %s", roomNumber, status.toString());
    }
}