package utility;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class InputValidator {

    private InputValidator() {
    }

    public static boolean isValidName(String name) {
        return name != null
                && name.trim().length() >= 2
                && name.trim().matches("[A-Za-z ]+");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("[6-9][0-9]{9}");
    }

    public static boolean isValidEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static LocalDate parseDate(String date) {
        try {
            return LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static boolean isValidDateRange(
            LocalDate checkIn,
            LocalDate checkOut
    ) {
        return checkIn != null
                && checkOut != null
                && checkOut.isAfter(checkIn);
    }

    public static boolean isValidGuestCount(int guests, int maximumCapacity) {
        return guests > 0 && guests <= maximumCapacity;
    }
}