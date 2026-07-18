package model;

import java.time.LocalDate;

public class Booking {

    private final String bookingId;
    private final Guest guest;
    private final Room room;
    private final LocalDate checkInDate;
    private final LocalDate checkOutDate;
    private final long numberOfNights;
    private final int numberOfGuests;
    private final double totalAmount;
    private String bookingStatus;

    public Booking(
            String bookingId,
            Guest guest,
            Room room,
            LocalDate checkInDate,
            LocalDate checkOutDate,
            long numberOfNights,
            int numberOfGuests,
            double totalAmount,
            String bookingStatus
    ) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfNights = numberOfNights;
        this.numberOfGuests = numberOfGuests;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public long getNumberOfNights() {
        return numberOfNights;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public boolean overlaps(LocalDate requestedCheckIn, LocalDate requestedCheckOut) {
        return requestedCheckIn.isBefore(checkOutDate)
                && requestedCheckOut.isAfter(checkInDate);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Room %d | %-8s | %-20s | %s to %s | Rs. %.2f | %s",
                bookingId,
                room.getRoomId(),
                room.getRoomType(),
                guest.getName(),
                checkInDate,
                checkOutDate,
                totalAmount,
                bookingStatus
        );
    }
}