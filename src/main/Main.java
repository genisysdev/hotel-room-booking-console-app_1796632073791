package main;

import model.Booking;
import model.Guest;
import model.Room;
import service.HotelService;
import utility.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final HotelService hotelService =
            new HotelService();

    public static void main(String[] args) {

        printWelcomeBanner();

        boolean running = true;

        while (running) {

            displayMainMenu();

            int choice =
                    readInteger(
                            "Enter your choice: "
                    );

            switch (choice) {

                case 1:
                    viewAllRooms();
                    break;

                case 2:
                    searchRoomsByType();
                    break;

                case 3:
                    searchRoomsByDate();
                    break;

                case 4:
                    bookRoom();
                    break;

                case 5:
                    viewBookingDetails();
                    break;

                case 6:
                    viewBookingHistory();
                    break;

                case 7:
                    cancelBooking();
                    break;

                case 8:
                    showDashboard();
                    break;

                case 9:

                    System.out.println();

                    System.out.println(
                            "=========================================="
                    );

                    System.out.println(
                            "Thank you for using the Hotel Booking System!"
                    );

                    System.out.println(
                            "Application closed successfully."
                    );

                    System.out.println(
                            "=========================================="
                    );

                    running = false;

                    break;

                default:

                    System.out.println(
                            "\nInvalid choice. Please select 1 to 9."
                    );
            }
        }

        scanner.close();
    }

    private static void printWelcomeBanner() {

        System.out.println();

        System.out.println(
                "======================================================"
        );

        System.out.println(
                "          HOTEL ROOM BOOKING CONSOLE APP"
        );

        System.out.println(
                "======================================================"
        );

        System.out.println(
                "     Smart | Simple | Reliable Booking Management"
        );

        System.out.println(
                "======================================================"
        );
    }

    private static void displayMainMenu() {

        System.out.println();

        System.out.println(
                "==================== MAIN MENU ===================="
        );

        System.out.println(
                "1. View All Rooms"
        );

        System.out.println(
                "2. Search Rooms by Type"
        );

        System.out.println(
                "3. Search Available Rooms by Date"
        );

        System.out.println(
                "4. Book a Room"
        );

        System.out.println(
                "5. View Booking Details"
        );

        System.out.println(
                "6. View Booking History"
        );

        System.out.println(
                "7. Cancel Booking"
        );

        System.out.println(
                "8. Hotel Dashboard"
        );

        System.out.println(
                "9. Exit"
        );

        System.out.println(
                "==================================================="
        );
    }

    private static void viewAllRooms() {

        System.out.println();

        System.out.println(
                "================ ALL HOTEL ROOMS ================"
        );

        List<Room> rooms =
                hotelService.getAllRooms();

        displayRooms(rooms);
    }

    private static void searchRoomsByType() {

        System.out.println();

        System.out.println(
                "=============== SEARCH ROOM TYPE ==============="
        );

        String roomType =
                readRoomType();

        List<Room> rooms =
                hotelService.searchRoomsByType(
                        roomType
                );

        if (rooms.isEmpty()) {

            System.out.println(
                    "No rooms found."
            );

            return;
        }

        displayRooms(rooms);
    }

    private static void searchRoomsByDate() {

        System.out.println();

        System.out.println(
                "============ ROOM AVAILABILITY SEARCH ============"
        );

        LocalDate checkIn =
                readDate(
                        "Enter check-in date (YYYY-MM-DD): "
                );

        LocalDate checkOut =
                readDate(
                        "Enter check-out date (YYYY-MM-DD): "
                );

        if (!InputValidator.isValidDateRange(
                checkIn,
                checkOut
        )) {

            System.out.println(
                    "Invalid date range."
            );

            System.out.println(
                    "Check-out date must be after check-in date."
            );

            return;
        }

        List<Room> rooms =
                hotelService.getAvailableRooms(
                        checkIn,
                        checkOut
                );

        System.out.println();

        System.out.println(
                "Available rooms from "
                        + checkIn
                        + " to "
                        + checkOut
                        + ":"
        );

        displayRooms(rooms);
    }

    private static void bookRoom() {

        System.out.println();

        System.out.println(
                "=================== NEW BOOKING ==================="
        );

        LocalDate checkIn =
                readDate(
                        "Check-in date (YYYY-MM-DD): "
                );

        LocalDate checkOut =
                readDate(
                        "Check-out date (YYYY-MM-DD): "
                );

        if (!InputValidator.isValidDateRange(
                checkIn,
                checkOut
        )) {

            System.out.println();

            System.out.println(
                    "Booking failed: Invalid date range."
            );

            return;
        }

        String roomType =
                readRoomType();

        List<Room> availableRooms =
                hotelService.searchAvailableRoomsByType(
                        roomType,
                        checkIn,
                        checkOut
                );

        if (availableRooms.isEmpty()) {

            System.out.println();

            System.out.println(
                    "Sorry! No "
                            + roomType
                            + " rooms are available for these dates."
            );

            return;
        }

        System.out.println();

        System.out.println(
                "Available " + roomType + " Rooms:"
        );

        displayRooms(availableRooms);

        int roomId =
                readInteger(
                        "\nEnter Room ID to book: "
                );

        Room selectedRoom =
                hotelService.findRoomById(
                        roomId
                );

        if (selectedRoom == null
                || !selectedRoom
                .getRoomType()
                .equalsIgnoreCase(
                        roomType
                )) {

            System.out.println(
                    "Invalid room selection."
            );

            return;
        }

        if (!hotelService.isRoomAvailable(
                roomId,
                checkIn,
                checkOut
        )) {

            System.out.println(
                    "Selected room is not available."
            );

            return;
        }

        System.out.println();

        System.out.println(
                "--------------- Guest Information ---------------"
        );

        String name =
                readValidName();

        String phone =
                readValidPhone();

        String email =
                readValidEmail();

        System.out.print(
                "Enter ID Proof Number (optional): "
        );

        String idProof =
                scanner.nextLine().trim();

        int numberOfGuests =
                readInteger(
                        "Number of Guests: "
                );

        if (!InputValidator.isValidGuestCount(
                numberOfGuests,
                selectedRoom.getMaximumCapacity()
        )) {

            System.out.println();

            System.out.println(
                    "Booking failed."
            );

            System.out.println(
                    "Maximum capacity for this room is "
                            + selectedRoom.getMaximumCapacity()
                            + " guest(s)."
            );

            return;
        }

        Guest guest =
                new Guest(
                        name,
                        phone,
                        email,
                        idProof
                );

        Booking booking =
                hotelService.createBooking(
                        guest,
                        selectedRoom,
                        checkIn,
                        checkOut,
                        numberOfGuests
                );

        if (booking == null) {

            System.out.println();

            System.out.println(
                    "Booking failed."
            );

            System.out.println(
                    "The room may have been booked already."
            );

            return;
        }

        displayBookingConfirmation(
                booking
        );
    }

    private static void displayBookingConfirmation(
            Booking booking
    ) {

        System.out.println();

        System.out.println(
                "======================================================"
        );

        System.out.println(
                "              BOOKING SUCCESSFUL!"
        );

        System.out.println(
                "======================================================"
        );

        System.out.println(
                "Booking ID       : "
                        + booking.getBookingId()
        );

        System.out.println(
                "Guest Name       : "
                        + booking.getGuest().getName()
        );

        System.out.println(
                "Room Number      : "
                        + booking.getRoom().getRoomId()
        );

        System.out.println(
                "Room Type        : "
                        + booking.getRoom().getRoomType()
        );

        System.out.println(
                "Check-In Date    : "
                        + booking.getCheckInDate()
        );

        System.out.println(
                "Check-Out Date   : "
                        + booking.getCheckOutDate()
        );

        System.out.println(
                "Number of Nights : "
                        + booking.getNumberOfNights()
        );

        System.out.println(
                "Number of Guests : "
                        + booking.getNumberOfGuests()
        );

        System.out.printf(
                "Price Per Night  : Rs. %.2f%n",
                booking.getRoom()
                        .getPricePerNight()
        );

        System.out.printf(
                "Total Bill       : Rs. %.2f%n",
                booking.getTotalAmount()
        );

        System.out.println(
                "Status           : "
                        + booking.getBookingStatus()
        );

        System.out.println(
                "======================================================"
        );

        System.out.println(
                "Receipt saved successfully in the outputs folder."
        );

        System.out.println(
                "IMPORTANT: Save your Booking ID for future reference."
        );
    }

    private static void viewBookingDetails() {

        System.out.println();

        System.out.println(
                "=============== BOOKING SEARCH ================="
        );

        System.out.print(
                "Enter Booking ID: "
        );

        String bookingId =
                scanner.nextLine().trim();

        Booking booking =
                hotelService.findBookingById(
                        bookingId
                );

        if (booking == null) {

            System.out.println(
                    "Booking not found."
            );

            return;
        }

        printBookingDetails(
                booking
        );
    }

    private static void viewBookingHistory() {

        System.out.println();

        System.out.println(
                "================ BOOKING HISTORY ================="
        );

        List<Booking> bookings =
                hotelService.getAllBookings();

        if (bookings.isEmpty()) {

            System.out.println(
                    "No booking records available."
            );

            return;
        }

        for (Booking booking : bookings) {

            System.out.println(
                    booking
            );
        }

        System.out.println();

        System.out.println(
                "Total Records: "
                        + bookings.size()
        );
    }

    private static void cancelBooking() {

        System.out.println();

        System.out.println(
                "=============== CANCEL BOOKING ================="
        );

        System.out.print(
                "Enter Booking ID: "
        );

        String bookingId =
                scanner.nextLine().trim();

        Booking booking =
                hotelService.findBookingById(
                        bookingId
                );

        if (booking == null) {

            System.out.println(
                    "Cancellation failed: Booking ID not found."
            );

            return;
        }

        if (booking.getBookingStatus()
                .equalsIgnoreCase("CANCELLED")) {

            System.out.println(
                    "This booking is already cancelled."
            );

            return;
        }

        printBookingDetails(
                booking
        );

        System.out.print(
                "\nConfirm cancellation (Y/N): "
        );

        String confirmation =
                scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("Y")) {

            System.out.println(
                    "Cancellation aborted."
            );

            return;
        }

        boolean cancelled =
                hotelService.cancelBooking(
                        bookingId
                );

        if (cancelled) {

            System.out.println();

            System.out.println(
                    "=============================================="
            );

            System.out.println(
                    "Booking cancelled successfully."
            );

            System.out.println(
                    "Room "
                            + booking.getRoom().getRoomId()
                            + " is now available for these dates."
            );

            System.out.println(
                    "=============================================="
            );

        } else {

            System.out.println(
                    "Unable to cancel booking."
            );
        }
    }

    private static void showDashboard() {

        System.out.println();

        System.out.println(
                "================ HOTEL DASHBOARD ================="
        );

        int totalRooms =
                hotelService.getAllRooms().size();

        int totalBookings =
                hotelService.getAllBookings().size();

        int confirmedBookings =
                hotelService
                        .getConfirmedBookingCount();

        int cancelledBookings =
                hotelService
                        .getCancelledBookingCount();

        double revenue =
                hotelService
                        .getTotalRevenue();

        System.out.println(
                "Total Hotel Rooms       : "
                        + totalRooms
        );

        System.out.println(
                "Total Booking Records   : "
                        + totalBookings
        );

        System.out.println(
                "Confirmed Bookings      : "
                        + confirmedBookings
        );

        System.out.println(
                "Cancelled Bookings      : "
                        + cancelledBookings
        );

        System.out.printf(
                "Confirmed Booking Value : Rs. %.2f%n",
                revenue
        );

        System.out.println(
                "=================================================="
        );
    }

    private static void printBookingDetails(
            Booking booking
    ) {

        System.out.println();

        System.out.println(
                "---------------- BOOKING DETAILS ----------------"
        );

        System.out.println(
                "Booking ID       : "
                        + booking.getBookingId()
        );

        System.out.println(
                "Guest Name       : "
                        + booking.getGuest().getName()
        );

        System.out.println(
                "Phone            : "
                        + booking.getGuest().getPhoneNumber()
        );

        System.out.println(
                "Email            : "
                        + booking.getGuest().getEmail()
        );

        System.out.println(
                "Room Number      : "
                        + booking.getRoom().getRoomId()
        );

        System.out.println(
                "Room Type        : "
                        + booking.getRoom().getRoomType()
        );

        System.out.println(
                "Check-In         : "
                        + booking.getCheckInDate()
        );

        System.out.println(
                "Check-Out        : "
                        + booking.getCheckOutDate()
        );

        System.out.println(
                "Nights           : "
                        + booking.getNumberOfNights()
        );

        System.out.println(
                "Guests           : "
                        + booking.getNumberOfGuests()
        );

        System.out.printf(
                "Total Amount     : Rs. %.2f%n",
                booking.getTotalAmount()
        );

        System.out.println(
                "Status           : "
                        + booking.getBookingStatus()
        );

        System.out.println(
                "-------------------------------------------------"
        );
    }

    private static void displayRooms(
            List<Room> rooms
    ) {

        if (rooms.isEmpty()) {

            System.out.println(
                    "No rooms available."
            );

            return;
        }

        for (Room room : rooms) {

            System.out.println(
                    room
            );
        }

        System.out.println();

        System.out.println(
                "Total Rooms Found: "
                        + rooms.size()
        );
    }

    private static String readRoomType() {

        while (true) {

            System.out.println();

            System.out.println(
                    "Available Room Types:"
            );

            System.out.println(
                    "1. Single"
            );

            System.out.println(
                    "2. Double"
            );

            System.out.println(
                    "3. Deluxe"
            );

            System.out.println(
                    "4. Suite"
            );

            int choice =
                    readInteger(
                            "Select room type: "
                    );

            switch (choice) {

                case 1:
                    return "Single";

                case 2:
                    return "Double";

                case 3:
                    return "Deluxe";

                case 4:
                    return "Suite";

                default:

                    System.out.println(
                            "Invalid room type selection."
                    );
            }
        }
    }

    private static String readValidName() {

        while (true) {

            System.out.print(
                    "Guest Name: "
            );

            String name =
                    scanner.nextLine().trim();

            if (InputValidator.isValidName(name)) {

                return name;
            }

            System.out.println(
                    "Invalid name. Use letters and spaces only."
            );
        }
    }

    private static String readValidPhone() {

        while (true) {

            System.out.print(
                    "Phone Number: "
            );

            String phone =
                    scanner.nextLine().trim();

            if (InputValidator.isValidPhone(phone)) {

                return phone;
            }

            System.out.println(
                    "Enter a valid 10-digit Indian mobile number."
            );
        }
    }

    private static String readValidEmail() {

        while (true) {

            System.out.print(
                    "Email Address: "
            );

            String email =
                    scanner.nextLine().trim();

            if (InputValidator.isValidEmail(email)) {

                return email;
            }

            System.out.println(
                    "Enter a valid email address."
            );
        }
    }

    private static LocalDate readDate(
            String message
    ) {

        while (true) {

            System.out.print(
                    message
            );

            String input =
                    scanner.nextLine().trim();

            LocalDate date =
                    InputValidator.parseDate(
                            input
                    );

            if (date != null) {

                return date;
            }

            System.out.println(
                    "Invalid date format. Use YYYY-MM-DD."
            );
        }
    }

    private static int readInteger(
            String message
    ) {

        while (true) {

            System.out.print(
                    message
            );

            String input =
                    scanner.nextLine().trim();

            try {

                return Integer.parseInt(
                        input
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid number."
                );
            }
        }
    }
}