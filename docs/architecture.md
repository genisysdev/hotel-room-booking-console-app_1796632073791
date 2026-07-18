# Hotel Room Booking Console App - System Architecture

## 1. Architecture Overview

The Hotel Room Booking Console App follows a layered architecture to separate data models, business logic, file storage, validation, and user interaction.

## 2. Architecture Diagram

User
  |
  v
Main.java
(Console Interface)
  |
  v
HotelService.java
(Business Logic)
  |
  +--------------------+
  |                    |
  v                    v
Model Classes      FileManager.java
  |                (Data Persistence)
  |                    |
  v                    v
Room.java          data/bookings.txt
Guest.java
Booking.java

Utility Layer:
- InputValidator.java
- BookingIdGenerator.java

## 3. Project Layers

### Presentation Layer
File: `src/main/Main.java`

Responsibilities:
- Displays the main menu
- Accepts user input
- Handles menu navigation
- Displays rooms and booking details
- Shows booking confirmations and errors

### Service Layer
File: `src/service/HotelService.java`

Responsibilities:
- Manages hotel rooms
- Searches rooms by type
- Checks date-based room availability
- Creates bookings
- Calculates bills
- Finds booking records
- Cancels bookings
- Calculates dashboard statistics

### Model Layer
Files:
- `Room.java`
- `Guest.java`
- `Booking.java`

Responsibilities:
- Represents application data using Java objects
- Encapsulates room, guest, and booking information
- Stores booking status and date information

### Repository Layer
File: `src/repository/FileManager.java`

Responsibilities:
- Saves booking records
- Loads previous booking records
- Maintains persistent booking history
- Generates booking receipt files

### Utility Layer
Files:
- `InputValidator.java`
- `BookingIdGenerator.java`

Responsibilities:
- Validates names, phone numbers, email addresses, dates, and guest capacity
- Generates unique booking IDs

## 4. Booking Workflow

Start Application
      |
      v
Display Main Menu
      |
      v
Enter Check-In and Check-Out Dates
      |
      v
Select Room Type
      |
      v
Check Room Availability
      |
      v
Select Available Room
      |
      v
Enter Guest Details
      |
      v
Validate Input
      |
      v
Calculate Number of Nights
      |
      v
Calculate Total Bill
      |
      v
Generate Unique Booking ID
      |
      v
Create Booking
      |
      v
Save Booking to File
      |
      v
Generate Receipt
      |
      v
Display Booking Confirmation

## 5. Room Availability Logic

The system uses date-overlap checking instead of permanently marking a room as unavailable.

A room is considered unavailable only when an existing confirmed booking overlaps with the requested booking dates.

This allows the same room to be booked by different guests for different non-overlapping date ranges.

## 6. Data Flow

User Input
    |
    v
Input Validation
    |
    v
Main.java
    |
    v
HotelService.java
    |
    +----> Room Availability Check
    |
    +----> Bill Calculation
    |
    +----> Booking Creation
    |
    v
FileManager.java
    |
    +----> data/bookings.txt
    |
    +----> outputs/booking-receipt.txt

## 7. Technologies and Concepts

- Java
- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Collections using ArrayList
- File Handling
- Exception Handling
- LocalDate API
- Input Validation
- Layered Architecture
- Business Logic
- Persistent Data Storage