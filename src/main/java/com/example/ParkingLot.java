package com.example;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

public class ParkingLot {
    Map<String, Floor> floors;

    public ParkingLot(int numberOfFloors, int numberOfSmallSpotsPerFloor, int numberOfMediumSpotsPerFloor, int numberOfLargeSpotsPerFloor) {
        floors = new LinkedHashMap<>();
        for (int i = 0; i < numberOfFloors; i++) {
            Floor floor = new Floor(String.valueOf(i), numberOfSmallSpotsPerFloor, numberOfMediumSpotsPerFloor, numberOfLargeSpotsPerFloor);
            floors.put(String.valueOf(i), floor);
        }
    }

    public void park(Vehicle vehicle) {
        Floor requiredFloor = null;
        for (Floor floor : floors.values()) {
            if (floor.isSpotAvailable(vehicle.size)) {
                requiredFloor = floor;
                break;
            }
        }
        if (requiredFloor == null) {
            for (Floor floor : floors.values()) {
                if (floor.isAnySpotAvailable(vehicle.size)) {
                    requiredFloor = floor;
                    break;
                }
            }
        }
        if (requiredFloor == null) {
            System.out.println("Parking lot full");
            return;
        }
        Spot spot = requiredFloor.findEmptySpot(vehicle.size);
        spot.reserveSpot(vehicle.id);
        requiredFloor.spotReserved(spot.size);
        vehicle.spot = spot;
        Ticket ticket = new Ticket();
        ticket.inTime = Instant.now().getEpochSecond();
        ticket.paid = false;
        ticket.vehicleId = vehicle.id;
        ticket.spotId = spot.spotId;
        vehicle.ticket = ticket;
        System.out.println("Vehicle Parked");
    }

    public void unPark(Vehicle vehicle) {
        Ticket ticket = vehicle.ticket;
        ticket.outTime = Instant.now().getEpochSecond();
        ticket.amount = (((ticket.outTime - ticket.inTime) / 3600) * 10) + 10;
        ticket.paid = true;
        vehicle.spot.freeSpot();
        String floorId = vehicle.spot.floorId;
        floors.get(floorId).spotUnreserved(vehicle.spot.size);
        System.out.println("Vehicle unparked");

    }

}
