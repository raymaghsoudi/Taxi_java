# 🚕 Taxi Booking System

A console-based taxi booking simulation developed using **Java**. This project demonstrates the basic functionality of an online taxi service, including passenger management, ride requests, driver assignment, distance calculation, fare estimation, and wallet management.

## ✨ Features

- **Passenger Management:** Select passengers from a predefined list.
- **Location Selection:** Choose pickup and destination locations from predefined locations in Tehran.
- **Distance Calculation:** Calculate the distance between two locations using the Euclidean distance formula.
- **Fare Calculation:** Estimate ride fares based on distance (20,000 Toman per distance unit).
- **Driver Assignment:** Simulate contacting available drivers. Each available driver has a 70% probability of accepting a ride.
- **Wallet Management:** Check passenger balances and add money to their wallets.
- **Driver Information:** Display driver names, phone numbers, ratings, and availability.
- **Passenger Information:** Display registered passengers.
- **Driver Rating System:** Allow passengers to rate drivers after a ride request is accepted.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Scanner
- Java Random
- Math Library

## 📁 Project Structure

The project consists of the following classes:

| Class | Description |
|---|---|
| `Taxi` | Main class responsible for the application menu and overall workflow. |
| `Location` | Stores location names and coordinates and calculates distances. |
| `Driver` | Manages driver information, availability, ride acceptance, and ratings. |
| `Passenger` | Manages passenger information, wallet balance, and ride count. |
| `Request` | Handles ride requests and calculates distance and fare. |
| `Acount` | Handles wallet top-up operations. |

## ⚙️ How It Works

1. The application displays a main menu.
2. The user selects a passenger.
3. The passenger chooses a pickup location and destination.
4. The system calculates the distance and estimated fare.
5. The system contacts available drivers until one accepts the request.
6. The passenger confirms the ride request.
7. The driver can receive a rating.

Users can also check wallet balances, add money, and view driver and passenger information.

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation & Execution

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/Taxi-Booking-System.git
   ```

2. Navigate to the project directory.

3. Compile the Java file:

   ```bash
   javac Taxi.java
   ```

4. Run the application:

   ```bash
   java Taxi
   ```



## 📌 Future Improvements

- Improve input validation and exception handling.
- Implement a more accurate wallet and payment system.
- Add a database to store passenger and driver information.
- Calculate average driver ratings.
- Add real-world map and route integration.
- Improve the user interface.

## 👩‍💻 Author

**Reyhaneh Maghsoudi**

Developed as a Java practice project to improve understanding of Object-Oriented Programming and problem-solving.

