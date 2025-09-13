# QuickRide (Ride Sharing System)

A simple **Java console-based ride-sharing application** that demonstrates OOP concepts like abstraction, inheritance, polymorphism, and custom exceptions. Users can book a ride, get assigned a random driver, and view fare and ETA details.

## Features
- Book a **Bike Ride** or **Car Ride**
- Random driver assignment with name and vehicle number
- Unique booking ID generation
- Automatic **fare calculation**:
  - Bike → ₹10 per km (2 mins per km ETA)
  - Car → ₹20 per km (1 min per km ETA)
- Handles invalid ride types with **custom exceptions**
- Graceful error handling for invalid input

## How It Works
1. User chooses ride type: `bike` or `car`  
2. Enter distance to travel (in km)  
3. System generates booking ID and assigns a driver  
4. Fare and ETA are calculated automatically  
5. Booking details are displayed

## Example Run
=== Welcome to QuickRide ===
Bike or Car?: bike
How far are you going (km): 5

--- Ride Confirmed ---
BookingID : RID4821
Driver Name : Amit Sharma
Vehicle Number : GJ05-BK-1122
Distance : 5.0 km
ETA : 10.0 mins
Fare : ₹50.0

## Technologies Used
- **Java** (OOP concepts: Abstraction, Inheritance, Polymorphism)
- **Scanner** for user input
- **Random** for driver assignment
- **Custom Exception Handling**

## How to Run
1. Clone or download this repository  
2. Navigate to the project folder  
3. Compile the program:  
   `javac QuickRide/RideSharing.java`  
4. Run the program:  
   `java QuickRide.RideSharing`