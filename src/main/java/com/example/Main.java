package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Parking Lot System");
        
        // Example usage:
         ParkingLot parkingLot = new ParkingLot(2, 10, 10, 10);
         Vehicle car = new Car("KA-01-HH-1234");
         parkingLot.park(car);
         parkingLot.unPark(car);
    }
}
