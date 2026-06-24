Smart Parking Lot System - Low Level Design (LLD)
This project is a Low-Level Design (LLD) implementation of a Smart Parking Lot System. The system manages vehicle parking operations including parking spot allocation, ticket generation, vehicle exit processing, parking fee calculation, and real-time parking spot availability tracking.
The design demonstrates Object-Oriented Design principles, SOLID principles, and commonly used design patterns frequently discussed in Software Development Engineer (SDE) interviews.

Features
Vehicle Entry 
Accepts incoming vehicles. 
Allocates a suitable parking spot based on vehicle size.
Generates a parking ticket.
Records entry time.
Vehicle Exit
Records exit time.
Calculates parking fees based on parking duration and vehicle type.
Releases occupied parking spot.
Updates parking availability.
Parking Spot Allocation 
Supports different parking spot sizes:
    Small
    Medium
    Large 
Uses Strategy Pattern for spot allocation algorithms.
Pricing Calculation
Supports different pricing strategies based on vehicle type. 
Uses Strategy Pattern for fee calculation.
Real-Time Availability
Parking spot status is updated whenever a vehicle parks or exits.
Supported Vehicle Types
Bike
Car
Truck
Parking Spot Types
| Spot Type | Supported Vehicles |
| --------- | ------------------ |
| Small     | Bike               |
| Medium    | Bike, Car          |
| Large     | Bike, Car, Truck   |

Design Patterns Used

Singleton Pattern
Ensures only one parking lot instance exists throughout the application.

Factory Pattern
Centralized creation of vehicle objects.

Strategy Pattern
Allows changing parking spot allocation logic without modifying existing code.
Examples:
First Available Spot
Nearest Spot
Best Fit Spot

Pricing Strategy
Allows flexible fee calculation based on vehicle type.

Project Structure

src
│
├── Entities
│   ├── ParkingLot
│   ├── ParkingFloor
│   ├── ParkingSpot
│   ├── Ticket
│   └── Vehicle
│
├── Strategy
│   ├── SpotAllocationStrategy
│   ├── FirstAvailableStrategy
│   ├── PricingStrategy
│   ├── BikePricingStrategy
│   ├── CarPricingStrategy
│   └── TruckPricingStrategy
│
├── Factory
│   └── VehicleFactory
│
├── Enums
│   ├── VehicleType
│   └── SpaceType
│
└── Main

Conclusion --- For PR
This project demonstrates a scalable and extensible Smart Parking Lot System using industry-standard object-oriented design principles and design patterns. The architecture is designed to support future enhancements while maintaining clean separation of responsibilities and adherence to SOLID principles.
