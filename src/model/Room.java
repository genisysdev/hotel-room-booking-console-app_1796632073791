package model;

public class Room {

    private final int roomId;
    private final String roomType;
    private final double pricePerNight;
    private final int maximumCapacity;

    public Room(int roomId, String roomType, double pricePerNight, int maximumCapacity) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maximumCapacity = maximumCapacity;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getMaximumCapacity() {
        return maximumCapacity;
    }

    @Override
    public String toString() {
        return String.format(
                "Room %-4d | %-8s | Rs. %-8.2f/night | Capacity: %d",
                roomId,
                roomType,
                pricePerNight,
                maximumCapacity
        );
    }
}