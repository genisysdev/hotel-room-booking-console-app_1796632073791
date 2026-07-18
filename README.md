# 🏨 Hotel Room Booking Console App

![Java](https://img.shields.io/badge/Java-Core%20Java-orange)
![OOP](https://img.shields.io/badge/Concept-OOP-blue)
![File Handling](https://img.shields.io/badge/Storage-File%20Handling-green)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)

A complete **Hotel Room Booking Console Application** developed using **Core Java**, demonstrating Object-Oriented Programming, layered architecture, collections, file handling, date-based room availability, input validation, booking management, billing, cancellation, persistent storage, receipt generation, and booking analytics.

This project was developed as a practical Java application to simulate the core workflow of a real-world hotel room reservation system while strengthening software development and problem-solving skills.

---

## 📌 Project Overview

The **Hotel Room Booking Console App** is a menu-driven Java application that allows users to search for hotel rooms, check room availability for specific dates, create bookings, calculate bills, view booking records, cancel reservations, and analyze booking statistics.

Unlike a basic booking application that permanently marks a room as unavailable after booking, this project implements **date-based availability checking**. This allows the same room to be booked by different guests for different non-overlapping date ranges.

The application also uses **file-based persistent storage**, ensuring that booking records remain available even after the program is restarted.

---

## 🎯 Problem Statement

Managing hotel reservations manually can lead to several problems, including:

- Double booking of rooms
- Incorrect billing calculations
- Difficulty tracking guest information
- Poor management of booking records
- Complicated cancellation handling
- Loss of booking data after application restart

This project provides a structured software solution for managing the core hotel booking workflow through an interactive Java console application.

---

## ✨ Key Features

- 🏨 View all hotel rooms
- 🔍 Search rooms by room type
- 📅 Search available rooms for selected dates
- 🛏️ Book available hotel rooms
- 👤 Capture and validate guest information
- 🔢 Generate unique booking IDs
- 💰 Automatically calculate booking bills
- 🌙 Calculate total number of nights
- 🚫 Prevent overlapping room bookings
- 📋 Search bookings using booking ID
- 📚 View complete booking history
- ❌ Cancel existing bookings
- ♻️ Automatically release rooms after cancellation
- 💾 Store booking records using file handling
- 🔄 Load previous bookings after application restart
- 🧾 Automatically generate booking receipts
- 📊 Display hotel booking statistics
- ⚠️ Handle invalid user inputs safely

---

## 🛏️ Room Categories

The system supports four different room categories:

| Room Type | Starting Price | Maximum Capacity |
|---|---:|---:|
| Single | ₹1,500/night | 1 Guest |
| Double | ₹2,500/night | 2 Guests |
| Deluxe | ₹3,500/night | 3 Guests |
| Suite | ₹6,000/night | Up to 5 Guests |

> Different rooms within the same category may have different prices and capacities.

---

## 🧠 Java Concepts Demonstrated

This project demonstrates several important Core Java and software development concepts.

### 🔹 Object-Oriented Programming

The application separates real-world entities into dedicated classes:

- `Room` represents hotel room information
- `Guest` represents customer information
- `Booking` represents reservation details

### 🔹 Encapsulation

Class fields are kept private and accessed through controlled getter and setter methods.

### 🔹 Collections Framework

`ArrayList` is used to manage hotel rooms and booking records dynamically.

### 🔹 File Handling

Java file I/O is used to save and reload booking records from:

```text
data/bookings.txt
```

### 🔹 Date Handling

The Java `LocalDate` API is used for:

- Check-in dates
- Check-out dates
- Booking duration
- Room availability
- Date-overlap detection

### 🔹 Exception Handling

Invalid numeric inputs, file errors, corrupted booking records, and incorrect user inputs are handled safely.

### 🔹 Input Validation

The application validates:

- Guest names
- Mobile numbers
- Email addresses
- Dates
- Room selections
- Guest capacity

### 🔹 Layered Architecture

The application separates:

- User interaction
- Business logic
- Data models
- File persistence
- Utility functions

This improves code organization, maintainability, and readability.

---

## 🏗️ System Architecture

The project follows a layered architecture that separates the console interface, business logic, data models, persistence, and utility operations.

```text
                    USER
                      │
                      ▼
                ┌───────────┐
                │ Main.java │
                │ Console UI│
                └─────┬─────┘
                      │
                      ▼
             ┌───────────────────┐
             │ HotelService.java │
             │  Business Logic   │
             └─────────┬─────────┘
                       │
            ┌──────────┴──────────┐
            │                     │
            ▼                     ▼
      ┌─────────────┐      ┌────────────────┐
      │ Model Layer │      │  FileManager   │
      ├─────────────┤      │  Persistence   │
      │ Room        │      └───────┬────────┘
      │ Guest       │              │
      │ Booking     │              ▼
      └─────────────┘       data/bookings.txt

             Utility Layer
        ┌──────────────────────┐
        │ InputValidator       │
        │ BookingIdGenerator   │
        └──────────────────────┘
```

---

## 🔄 Application Workflow

```text
Start Application
        │
        ▼
Display Main Menu
        │
        ▼
Enter Booking Dates
        │
        ▼
Select Room Type
        │
        ▼
Check Room Availability
        │
        ▼
Select Available Room
        │
        ▼
Enter Guest Information
        │
        ▼
Validate User Input
        │
        ▼
Calculate Number of Nights
        │
        ▼
Calculate Total Bill
        │
        ▼
Generate Unique Booking ID
        │
        ▼
Create Booking
        │
        ▼
Save Booking Record
        │
        ▼
Generate Receipt
        │
        ▼
Display Booking Confirmation
```

---

## 📅 Date-Based Room Availability

One of the important features of this project is the implementation of **date-overlap detection**.

For example, suppose Room `301` is booked for:

```text
Check-In  : 2026-08-10
Check-Out : 2026-08-13
```

A request for the same room between:

```text
2026-08-11 → 2026-08-12
```

will be rejected because the dates overlap.

However, the same room can be booked for:

```text
2026-08-15 → 2026-08-18
```

because the booking periods do not overlap.

This provides more realistic booking management compared with permanently marking a room as unavailable.

---

## 📂 Project Structure

```text
Hotel-Room-Booking-Console-App/
│
├── data/
│   └── bookings.txt
│
├── docs/
│   ├── architecture.md
│   └── test-cases.md
│
├── outputs/
│   └── Generated booking receipts
│
├── screenshots/
│   ├── booking-cancellation.png
│   ├── booking-confirmation.png
│   ├── booking-history.png
│   ├── hotel-dashboard.png
│   ├── main-menu.png
│   └── room-availability.png
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Booking.java
│   │   ├── Guest.java
│   │   └── Room.java
│   │
│   ├── repository/
│   │   └── FileManager.java
│   │
│   ├── service/
│   │   └── HotelService.java
│   │
│   └── utility/
│       ├── BookingIdGenerator.java
│       └── InputValidator.java
│
├── .gitignore
└── README.md
```

### Folder Responsibilities

| Folder | Purpose |
|---|---|
| `src/main` | Contains the main application and console interface |
| `src/model` | Contains the core data models |
| `src/service` | Contains hotel booking business logic |
| `src/repository` | Handles file-based data persistence |
| `src/utility` | Contains validation and booking ID utilities |
| `data` | Stores persistent booking records |
| `outputs` | Stores generated booking receipts |
| `screenshots` | Contains application execution screenshots |
| `docs` | Contains architecture and testing documentation |

---

## 💻 Application Menu

```text
======================================================
          HOTEL ROOM BOOKING CONSOLE APP
======================================================
     Smart | Simple | Reliable Booking Management
======================================================

==================== MAIN MENU ====================
1. View All Rooms
2. Search Rooms by Type
3. Search Available Rooms by Date
4. Book a Room
5. View Booking Details
6. View Booking History
7. Cancel Booking
8. Hotel Dashboard
9. Exit
===================================================
Enter your choice:
```

---

# 📸 Project Demonstration

## 1️⃣ Main Menu

The main menu provides access to all major hotel booking operations.

![Main Menu](screenshots/main-menu.png)

---

## 2️⃣ Date-Based Room Availability

Users can enter check-in and check-out dates to find rooms available for the selected booking period.

![Room Availability](screenshots/room-availability.png)

---

## 3️⃣ Successful Booking Confirmation

After successful validation and room selection, the application generates a unique booking ID and displays the complete booking and billing summary.

![Booking Confirmation](screenshots/booking-confirmation.png)

---

## 4️⃣ Booking History

The application maintains booking records using persistent file storage.

![Booking History](screenshots/booking-history.png)

---

## 5️⃣ Booking Cancellation

Users can cancel confirmed bookings using their unique booking ID.

![Booking Cancellation](screenshots/booking-cancellation.png)

---

## 6️⃣ Hotel Dashboard

The console dashboard provides a summary of booking activity, including total booking records, confirmed bookings, cancellations, and booking value.

![Hotel Dashboard](screenshots/hotel-dashboard.png)

---

## 💾 Data Persistence

Booking information is stored in:

```text
data/bookings.txt
```

Whenever the application starts, previous booking records are loaded automatically.

This means booking history is preserved even after the application is closed and restarted.

The application also automatically generates booking receipt files inside:

```text
outputs/
```

---

## 🧾 Sample Booking Output

```text
======================================================
              BOOKING SUCCESSFUL!
======================================================
Booking ID       : HB-A7F2C910
Guest Name       : Rahul Sharma
Room Number      : 301
Room Type        : Deluxe
Check-In Date    : 2026-08-10
Check-Out Date   : 2026-08-13
Number of Nights : 3
Number of Guests : 2
Price Per Night  : Rs. 3500.00
Total Bill       : Rs. 10500.00
Status           : CONFIRMED
======================================================
Receipt saved successfully in the outputs folder.
```

---

## 🧪 Testing

The application was manually tested for multiple valid and invalid scenarios, including:

- Valid room booking
- Room search by type
- Date-based availability search
- Overlapping booking prevention
- Non-overlapping room booking
- Invalid date format
- Invalid check-in/check-out range
- Invalid guest information
- Guest count above room capacity
- Invalid booking ID
- Booking cancellation
- Duplicate cancellation prevention
- Room availability after cancellation
- File reading and writing
- Booking persistence after application restart
- Receipt generation
- Invalid menu input handling

Detailed test cases are available in:

```text
docs/test-cases.md
```

---

## 🚀 How to Run the Project

### Prerequisites

Make sure the following software is installed:

- Java JDK 17 or later
- VS Code or another Java-compatible IDE
- Git for cloning the repository

Check your Java installation:

```bash
java -version
javac -version
```

### Clone the Repository

```bash
git clone https://github.com/Vayu-143/Hotel-Room-Booking-Console-App.git
```

Navigate to the project directory:

```bash
cd Hotel-Room-Booking-Console-App
```

### Option 1: Compile and Run Using Windows PowerShell

Create the output directory:

```powershell
New-Item -ItemType Directory -Force out
```

Compile the project:

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

Run the application:

```powershell
java -cp out main.Main
```

### Option 2: Compile and Run Using Windows CMD

Create the output directory:

```cmd
mkdir out
```

Compile the project:

```cmd
javac -d out src\model\*.java src\utility\*.java src\repository\*.java src\service\*.java src\main\*.java
```

Run the application:

```cmd
java -cp out main.Main
```

---

## 🛡️ Input Validation

The application validates user input to improve reliability and prevent invalid booking records.

| Input | Validation |
|---|---|
| Guest Name | Letters and spaces only |
| Phone Number | Valid 10-digit mobile number |
| Email | Valid email format |
| Dates | Valid `YYYY-MM-DD` format |
| Date Range | Check-out must be after check-in |
| Guest Count | Must not exceed room capacity |
| Room | Must exist and be available |
| Booking ID | Must match an existing booking |

---

## 📊 Business Logic Implemented

The project includes several real-world booking rules:

- A room cannot be booked for overlapping dates.
- Cancelled bookings do not block future room availability.
- Guest count cannot exceed room capacity.
- Booking amount is calculated using room price and number of nights.
- Every successful reservation receives a unique booking ID.
- Booking records remain available after application restart.
- Booking receipts are automatically generated.
- Invalid inputs are handled without unexpectedly terminating the application.

---

## 🎓 Learning Outcomes

Through this project, I gained practical experience in:

- Designing Java applications using OOP principles
- Creating modular and maintainable project structures
- Implementing real-world business logic
- Working with the Java Collections Framework
- Managing dates using `LocalDate`
- Implementing file-based persistent storage
- Validating user input
- Handling exceptions and invalid data
- Preventing booking conflicts using date-overlap logic
- Generating unique booking identifiers
- Building menu-driven console applications
- Testing complete application workflows
- Using Git and GitHub for version control and documentation

---

## 🌍 Industry Relevance

Hotel reservation and property management systems require reliable software for managing room inventory, reservations, guest information, billing, and cancellations.

The concepts demonstrated in this project are applicable to:

- Hotel Management Systems
- Resort Management Systems
- Hostel Booking Systems
- Property Management Systems
- Reservation Platforms
- Travel Applications
- Backend Booking Services

The project focuses on implementing the core business logic behind these systems using Core Java.

---

## ⚠️ Current Limitations

This version is designed as a Core Java console application and therefore has some limitations:

- Uses file-based storage instead of a relational database
- Does not include online payment gateway integration
- Does not include user authentication
- Does not provide a graphical user interface
- Runs as a local console application
- Does not support multiple simultaneous users

These limitations provide opportunities for future development.

---

## 🔮 Future Enhancements

The project can be extended with:

- MySQL database integration using JDBC
- Spring Boot REST API development
- Customer and administrator authentication
- Role-based access control
- Online payment integration
- Dynamic pricing and discount management
- Email booking confirmations
- PDF invoice generation
- Swing or JavaFX desktop interface
- Web-based frontend
- Cloud database deployment
- JUnit automated testing

A future version could transform the current Core Java application into a complete full-stack hotel management platform.

---

## 💡 Why This Project?

This project was developed to strengthen practical knowledge of **Java programming and Object-Oriented Programming** by applying these concepts to a real-world booking scenario.

Rather than focusing only on programming syntax, the project demonstrates how multiple Java concepts can work together to build a structured application with business rules, persistent storage, validation, and modular architecture.

---

## 👨‍💻 Author

### Vayunandan Mishra

**Electronics and Communication Engineering (ECE) Student**

Interested in software development, Java, backend development, IoT, embedded systems, and building practical technology projects.

### 🔗 Project Repository

[Hotel Room Booking Console App](https://github.com/Vayu-143/Hotel-Room-Booking-Console-App)

---

## ⭐ Support

If you find this project useful or interesting, consider giving the repository a ⭐.

Contributions, suggestions, and feedback are welcome.

---

## 📜 Disclaimer

This project was developed for educational and portfolio purposes. All guest information shown in demonstrations, screenshots, and sample booking records is dummy test data.

---

<p align="center">
  <b>Built with ☕ Java | Designed for Learning | Developed by Vayunandan Mishra</b>
</p>