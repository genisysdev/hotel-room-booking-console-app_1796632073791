# Hotel Room Booking Console App - Test Cases

## Testing Objective

The purpose of testing is to verify that the Hotel Room Booking Console App correctly handles room searching, booking, validation, billing, cancellation, and file storage.

| Test ID | Test Scenario | Input | Expected Result | Status |
|---|---|---|---|---|
| TC01 | Start application | Run Main.java | Main menu is displayed | Pass |
| TC02 | View all rooms | Select option 1 | All hotel rooms are displayed | Pass |
| TC03 | Search room by type | Select Deluxe | Deluxe rooms are displayed | Pass |
| TC04 | Search available rooms | Valid check-in and check-out dates | Available rooms are displayed | Pass |
| TC05 | Valid booking | Valid room, dates and guest details | Booking is successfully created | Pass |
| TC06 | Booking ID generation | Complete a booking | Unique booking ID is generated | Pass |
| TC07 | Bill calculation | 3 nights at Rs. 3500/night | Total amount is Rs. 10500 | Pass |
| TC08 | Invalid date format | Enter an invalid date | Error message is displayed | Pass |
| TC09 | Invalid date range | Check-out before check-in | Booking is rejected | Pass |
| TC10 | Invalid guest name | Enter numbers in guest name | Input is rejected | Pass |
| TC11 | Invalid phone number | Enter invalid mobile number | Input is rejected | Pass |
| TC12 | Invalid email | Enter invalid email address | Input is rejected | Pass |
| TC13 | Guest capacity exceeded | Enter guests above room capacity | Booking is rejected | Pass |
| TC14 | Overlapping booking | Book the same room for overlapping dates | Room is unavailable | Pass |
| TC15 | Non-overlapping booking | Search same room for different dates | Room is available | Pass |
| TC16 | View booking details | Enter valid booking ID | Booking information is displayed | Pass |
| TC17 | Invalid booking ID | Enter unknown booking ID | Booking not found message is displayed | Pass |
| TC18 | View booking history | Select booking history | Saved bookings are displayed | Pass |
| TC19 | Cancel booking | Enter valid confirmed booking ID | Booking status changes to CANCELLED | Pass |
| TC20 | Cancel twice | Cancel an already cancelled booking | Duplicate cancellation is prevented | Pass |
| TC21 | Room after cancellation | Search cancelled room for same dates | Room becomes available | Pass |
| TC22 | File persistence | Restart application | Previous booking history is loaded | Pass |
| TC23 | Receipt generation | Complete booking | Receipt file is created in outputs folder | Pass |
| TC24 | Invalid menu input | Enter text instead of number | Application handles input without crashing | Pass |
| TC25 | Exit application | Select Exit | Application closes safely | Pass |

## Sample Booking Test

Input:

- Room Type: Deluxe
- Room Number: 301
- Check-In: 2026-08-10
- Check-Out: 2026-08-13
- Number of Guests: 2

Expected Result:

- Number of Nights: 3
- Price Per Night: Rs. 3500
- Total Bill: Rs. 10500
- Booking Status: CONFIRMED
- Unique Booking ID generated
- Booking saved to `data/bookings.txt`
- Receipt generated in `outputs/`

## Date Overlap Test

Existing Booking:

- Room: 301
- Check-In: 2026-08-10
- Check-Out: 2026-08-13

Test 1:

- Requested Dates: 2026-08-11 to 2026-08-12
- Expected Result: Room 301 is unavailable

Test 2:

- Requested Dates: 2026-08-15 to 2026-08-18
- Expected Result: Room 301 is available

## Final Test Result

All major application features were manually tested successfully, including room management, date-based availability, booking creation, billing, file persistence, booking history, and cancellation.