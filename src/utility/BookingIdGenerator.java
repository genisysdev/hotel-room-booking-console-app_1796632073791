package utility;

import java.util.UUID;

public final class BookingIdGenerator {

    private BookingIdGenerator() {
    }

    public static String generateBookingId() {

        String randomPart = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        return "HB-" + randomPart;
    }
}