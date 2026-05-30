# Parking Lot System

This is a low-level design implementation of a Parking Lot System in Java.

## Overview
The system allows for parking and unparking of different types of vehicles (Cars, Bikes, Trucks) across multiple floors. It efficiently finds the best available spot for a vehicle based on its size, and supports parking smaller vehicles in larger spots if no spots of their exact size are available.

### Main Components
* **ParkingLot**: The main entry point. Manages multiple floors and handles parking/unparking requests.
* **Floor**: Manages a set of spots. Keeps track of free and total spots by size.
* **Spot**: Represents a single parking space. Can be of size SMALL, MEDIUM, or LARGE.
* **Vehicle**: Abstract representation of a vehicle. Subclasses include `Car` (MEDIUM), `Bike` (SMALL), and `Truck` (LARGE).
* **Ticket**: Represents the parking ticket issued when a vehicle is parked. Used to calculate the amount when unparked.

## Whole Flow

**Parking a Vehicle:**
1. A vehicle arrives at the parking lot.
2. The system checks if any floor has an available spot of the required size.
3. If not, it checks if any larger spot is available that can accommodate the vehicle (e.g., a Bike can park in a MEDIUM or LARGE spot).
4. If a spot is found, it is reserved, the vehicle is assigned to the spot, and a Ticket is generated with the current timestamp.
5. If the parking lot is full, the system informs the user.

**Unparking a Vehicle:**
1. A vehicle requests to leave.
2. The system retrieves the ticket associated with the vehicle.
3. The out-time is recorded, and the parking fee is calculated based on the duration.
4. The spot is freed, and the floor's availability is updated.
5. The vehicle is successfully unparked.

## Block Diagram

```mermaid
classDiagram
    class ParkingLot {
        -Map~String, Floor~ floors
        +park(Vehicle vehicle)
        +unPark(Vehicle vehicle)
    }
    
    class Floor {
        -Map~String, Spot~ floorMap
        -String floorId
        -boolean isFull
        -Map~Size, Integer~ sizeToTotalSpots
        -Map~Size, Integer~ sizeToFreeSpots
        +spotReserved(Size size)
        +findEmptySpot(Size size) Spot
        +isSpotAvailable(Size size) boolean
        +isAnySpotAvailable(Size size) boolean
        +spotUnreserved(Size size)
    }
    
    class Spot {
        -Size size
        -boolean isFree
        -String vehicleId
        -String spotId
        -String floorId
        +reserveSpot(String vehicleId)
        +freeSpot()
        +isFree() boolean
    }
    
    class Vehicle {
        <<abstract>>
        -String id
        -Ticket ticket
        -Size size
        -Spot spot
    }
    
    class Car {
        +Car(String id)
    }
    
    class Bike {
        +Bike(String id)
    }
    
    class Truck {
        +Truck(String id)
    }
    
    class Ticket {
        -String spotId
        -String vehicleId
        -Long inTime
        -Long outTime
        -Long amount
        -Boolean paid
    }
    
    class Size {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }

    ParkingLot "1" *-- "*" Floor : has
    Floor "1" *-- "*" Spot : contains
    Spot "0..1" -- "1" Vehicle : occupied by
    Vehicle "1" -- "1" Ticket : holds
    Vehicle <|-- Car
    Vehicle <|-- Bike
    Vehicle <|-- Truck
    Spot --> Size
    Vehicle --> Size
```

## Sequence Diagram

### Park Flow

```mermaid
sequenceDiagram
    participant User
    participant PL as ParkingLot
    participant F as Floor
    participant S as Spot
    participant V as Vehicle
    participant T as Ticket

    User->>PL: park(vehicle)
    activate PL
    
    PL->>F: isSpotAvailable(vehicle.size)
    activate F
    F-->>PL: true/false
    deactivate F
    
    alt Spot available
        PL->>F: findEmptySpot(vehicle.size)
        activate F
        F-->>PL: Spot
        deactivate F
        
        PL->>S: reserveSpot(vehicle.id)
        activate S
        S-->>PL: void
        deactivate S
        
        PL->>F: spotReserved(spot.size)
        activate F
        F-->>PL: void
        deactivate F
        
        PL->>V: assign spot
        
        PL->>T: create Ticket (inTime)
        activate T
        T-->>PL: ticket
        deactivate T
        
        PL->>V: assign ticket
        
        PL-->>User: "Vehicle Parked"
    else Parking lot full
        PL-->>User: "Parking lot full"
    end
    deactivate PL
```

### Unpark Flow

```mermaid
sequenceDiagram
    participant User
    participant PL as ParkingLot
    participant V as Vehicle
    participant T as Ticket
    participant S as Spot
    participant F as Floor

    User->>PL: unPark(vehicle)
    activate PL
    
    PL->>V: getTicket()
    activate V
    V-->>PL: ticket
    deactivate V
    
    PL->>T: update outTime & calculate amount
    activate T
    T-->>PL: void
    deactivate T
    
    PL->>V: getSpot()
    activate V
    V-->>PL: spot
    deactivate V
    
    PL->>S: freeSpot()
    activate S
    S-->>PL: void
    deactivate S
    
    PL->>F: spotUnreserved(spot.size)
    activate F
    F-->>PL: void
    deactivate F
    
    PL-->>User: "Vehicle unparked"
    deactivate PL
```
