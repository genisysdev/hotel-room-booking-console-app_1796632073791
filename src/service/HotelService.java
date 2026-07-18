package service;

import model.Booking;
import model.Guest;
import model.Room;
import repository.FileManager;
import utility.BookingIdGenerator;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class HotelService {

    private final List<Room> rooms;
    private final List<Booking> bookings;
    private final FileManager fileManager;

    public HotelService() {

        rooms = new ArrayList<>();

        fileManager = new FileManager();

        initializeRooms();

        bookings = fileManager.loadBookings();
    }

    private void initializeRooms() {

        // Single Rooms

        rooms.add(
                new Room(
                        101,
                        "Single",
                        1500,
                        1
                )
        );

        rooms.add(
                new Room(
                        102,
                        "Single",
                        1500,
                        1
                )
        );

        rooms.add(
                new Room(
                        103,
                        "Single",
                        1700,
                        1
                )
        );

        // Double Rooms

        rooms.add(
                new Room(
                        201,
                        "Double",
                        2500,
                        2
                )
        );

        rooms.add(
                new Room(
                        202,
                        "Double",
                        2500,
                        2
                )
        );

        rooms.add(
                new Room(
                        203,
                        "Double",
                        2800,
                        2
                )
        );

        // Deluxe Rooms

        rooms.add(
                new Room(
                        301,
                        "Deluxe",
                        3500,
                        3
                )
        );

        rooms.add(
                new Room(
                        302,
                        "Deluxe",
                        3800,
                        3
                )
        );

        rooms.add(
                new Room(
                        303,
                        "Deluxe",
                        4000,
                        3
                )
        );

        // Suite Rooms

        rooms.add(
                new Room(
                        401,
                        "Suite",
                        6000,
                        4
                )
        );

        rooms.add(
                new Room(
                        402,
                        "Suite",
                        6500,
                        4
                )
        );

        rooms.add(
                new Room(
                        403,
                        "Suite",
                        7000,
                        5
                )
        );
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public List<Room> searchRoomsByType(String roomType) {

        List<Room> matchingRooms =
                new ArrayList<>();

        for (Room room : rooms) {

            if (room.getRoomType()
                    .equalsIgnoreCase(roomType)) {

                matchingRooms.add(room);
            }
        }

        return matchingRooms;
    }

    public List<Room> getAvailableRooms(
            LocalDate checkIn,
            LocalDate checkOut
    ) {

        List<Room> availableRooms =
                new ArrayList<>();

        for (Room room : rooms) {

            if (isRoomAvailable(
                    room.getRoomId(),
                    checkIn,
                    checkOut
            )) {

                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public List<Room> searchAvailableRoomsByType(
            String roomType,
            LocalDate checkIn,
            LocalDate checkOut
    ) {

        List<Room> availableRooms =
                new ArrayList<>();

        for (Room room : rooms) {

            if (room.getRoomType()
                    .equalsIgnoreCase(roomType)
                    && isRoomAvailable(
                    room.getRoomId(),
                    checkIn,
                    checkOut
            )) {

                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public boolean isRoomAvailable(
            int roomId,
            LocalDate checkIn,
            LocalDate checkOut
    ) {

        for (Booking booking : bookings) {

            if (booking.getRoom().getRoomId() == roomId
                    && booking.getBookingStatus()
                    .equalsIgnoreCase("CONFIRMED")
                    && booking.overlaps(
                    checkIn,
                    checkOut
            )) {

                return false;
            }
        }

        return true;
    }

    public Room findRoomById(int roomId) {

        for (Room room : rooms) {

            if (room.getRoomId() == roomId) {
                return room;
            }
        }

        return null;
    }

    public Booking createBooking(
            Guest guest,
            Room room,
            LocalDate checkIn,
            LocalDate checkOut,
            int numberOfGuests
    ) {

        if (!isRoomAvailable(
                room.getRoomId(),
                checkIn,
                checkOut
        )) {

            return null;
        }

        long numberOfNights =
                ChronoUnit.DAYS.between(
                        checkIn,
                        checkOut
                );

        double totalAmount =
                calculateBill(
                        room,
                        numberOfNights
                );

        String bookingId =
                BookingIdGenerator.generateBookingId();

        Booking booking =
                new Booking(
                        bookingId,
                        guest,
                        room,
                        checkIn,
                        checkOut,
                        numberOfNights,
                        numberOfGuests,
                        totalAmount,
                        "CONFIRMED"
                );

        bookings.add(booking);

        fileManager.saveBookings(bookings);

        fileManager.generateReceipt(booking);

        return booking;
    }

    public double calculateBill(
            Room room,
            long numberOfNights
    ) {

        return room.getPricePerNight()
                * numberOfNights;
    }

    public Booking findBookingById(
            String bookingId
    ) {

        for (Booking booking : bookings) {

            if (booking.getBookingId()
                    .equalsIgnoreCase(
                            bookingId.trim()
                    )) {

                return booking;
            }
        }

        return null;
    }

    public boolean cancelBooking(
            String bookingId
    ) {

        Booking booking =
                findBookingById(bookingId);

        if (booking == null) {
            return false;
        }

        if (booking.getBookingStatus()
                .equalsIgnoreCase("CANCELLED")) {

            return false;
        }

        booking.setBookingStatus(
                "CANCELLED"
        );

        fileManager.saveBookings(bookings);

        return true;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    public int getConfirmedBookingCount() {

        int count = 0;

        for (Booking booking : bookings) {

            if (booking.getBookingStatus()
                    .equalsIgnoreCase("CONFIRMED")) {

                count++;
            }
        }

        return count;
    }

    public int getCancelledBookingCount() {

        int count = 0;

        for (Booking booking : bookings) {

            if (booking.getBookingStatus()
                    .equalsIgnoreCase("CANCELLED")) {

                count++;
            }
        }

        return count;
    }

    public double getTotalRevenue() {

        double revenue = 0;

        for (Booking booking : bookings) {

            if (booking.getBookingStatus()
                    .equalsIgnoreCase("CONFIRMED")) {

                revenue +=
                        booking.getTotalAmount();
            }
        }

        return revenue;
    }
}