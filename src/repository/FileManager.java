package repository;

import model.Booking;
import model.Guest;
import model.Room;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String DATA_DIRECTORY = "data";
    private static final String OUTPUT_DIRECTORY = "outputs";

    private static final String BOOKING_FILE =
            DATA_DIRECTORY + File.separator + "bookings.txt";

    public FileManager() {
        createRequiredDirectories();
    }

    private void createRequiredDirectories() {

        File dataDirectory = new File(DATA_DIRECTORY);
        File outputDirectory = new File(OUTPUT_DIRECTORY);

        if (!dataDirectory.exists()) {
            dataDirectory.mkdirs();
        }

        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        File bookingFile = new File(BOOKING_FILE);

        try {
            if (!bookingFile.exists()) {
                bookingFile.createNewFile();
            }
        } catch (IOException e) {
            System.out.println(
                    "Warning: Could not create booking data file."
            );
        }
    }

    public void saveBookings(List<Booking> bookings) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(BOOKING_FILE))) {

            for (Booking booking : bookings) {

                Guest guest = booking.getGuest();
                Room room = booking.getRoom();

                String line = String.join("|",
                        sanitize(booking.getBookingId()),
                        String.valueOf(room.getRoomId()),
                        sanitize(room.getRoomType()),
                        String.valueOf(room.getPricePerNight()),
                        String.valueOf(room.getMaximumCapacity()),
                        sanitize(guest.getName()),
                        sanitize(guest.getPhoneNumber()),
                        sanitize(guest.getEmail()),
                        sanitize(guest.getIdProof()),
                        booking.getCheckInDate().toString(),
                        booking.getCheckOutDate().toString(),
                        String.valueOf(booking.getNumberOfNights()),
                        String.valueOf(booking.getNumberOfGuests()),
                        String.valueOf(booking.getTotalAmount()),
                        sanitize(booking.getBookingStatus())
                );

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "ERROR: Unable to save booking records."
            );

            System.out.println(
                    "Reason: " + e.getMessage()
            );
        }
    }

    public List<Booking> loadBookings() {

        List<Booking> bookings = new ArrayList<>();

        File file = new File(BOOKING_FILE);

        if (!file.exists()) {
            return bookings;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] data = line.split("\\|", -1);

                    if (data.length != 15) {
                        System.out.println(
                                "Skipping invalid booking record."
                        );
                        continue;
                    }

                    String bookingId = data[0];

                    int roomId =
                            Integer.parseInt(data[1]);

                    String roomType = data[2];

                    double pricePerNight =
                            Double.parseDouble(data[3]);

                    int maximumCapacity =
                            Integer.parseInt(data[4]);

                    String guestName = data[5];
                    String phone = data[6];
                    String email = data[7];
                    String idProof = data[8];

                    LocalDate checkIn =
                            LocalDate.parse(data[9]);

                    LocalDate checkOut =
                            LocalDate.parse(data[10]);

                    long nights =
                            Long.parseLong(data[11]);

                    int numberOfGuests =
                            Integer.parseInt(data[12]);

                    double totalAmount =
                            Double.parseDouble(data[13]);

                    String status = data[14];

                    Room room = new Room(
                            roomId,
                            roomType,
                            pricePerNight,
                            maximumCapacity
                    );

                    Guest guest = new Guest(
                            guestName,
                            phone,
                            email,
                            idProof
                    );

                    Booking booking = new Booking(
                            bookingId,
                            guest,
                            room,
                            checkIn,
                            checkOut,
                            nights,
                            numberOfGuests,
                            totalAmount,
                            status
                    );

                    bookings.add(booking);

                } catch (Exception e) {

                    System.out.println(
                            "Skipping corrupted booking record."
                    );
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Warning: Unable to read booking history."
            );
        }

        return bookings;
    }

    public void generateReceipt(Booking booking) {

        String fileName =
                OUTPUT_DIRECTORY
                        + File.separator
                        + booking.getBookingId()
                        + "-receipt.txt";

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(fileName))) {

            writer.println(
                    "=============================================="
            );

            writer.println(
                    "             HOTEL BOOKING RECEIPT"
            );

            writer.println(
                    "=============================================="
            );

            writer.println();

            writer.println(
                    "Booking ID       : "
                            + booking.getBookingId()
            );

            writer.println(
                    "Guest Name       : "
                            + booking.getGuest().getName()
            );

            writer.println(
                    "Phone Number     : "
                            + booking.getGuest().getPhoneNumber()
            );

            writer.println(
                    "Email            : "
                            + booking.getGuest().getEmail()
            );

            writer.println();

            writer.println(
                    "Room Number      : "
                            + booking.getRoom().getRoomId()
            );

            writer.println(
                    "Room Type        : "
                            + booking.getRoom().getRoomType()
            );

            writer.println(
                    "Check-In Date    : "
                            + booking.getCheckInDate()
            );

            writer.println(
                    "Check-Out Date   : "
                            + booking.getCheckOutDate()
            );

            writer.println(
                    "Number of Nights : "
                            + booking.getNumberOfNights()
            );

            writer.println(
                    "Number of Guests : "
                            + booking.getNumberOfGuests()
            );

            writer.printf(
                    "Price Per Night  : Rs. %.2f%n",
                    booking.getRoom().getPricePerNight()
            );

            writer.printf(
                    "Total Amount     : Rs. %.2f%n",
                    booking.getTotalAmount()
            );

            writer.println(
                    "Booking Status   : "
                            + booking.getBookingStatus()
            );

            writer.println();

            writer.println(
                    "=============================================="
            );

            writer.println(
                    "       Thank you for choosing our hotel!"
            );

            writer.println(
                    "=============================================="
            );

        } catch (IOException e) {

            System.out.println(
                    "Warning: Could not generate receipt."
            );
        }
    }

    private String sanitize(String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace("|", "/")
                .replace("\n", " ")
                .replace("\r", " ");
    }
}