package com.example;

public class Spot {
    Size size;
    boolean isFree;
    String vehicleId;
    String spotId;
    String floorId;

    public Spot(String id, Size size, String floorId) {
        this.size = size;
        isFree = true;
        vehicleId = "";
        spotId = id;
        this.floorId = floorId;
    }

    public void reserveSpot(String vehicleId) {
        this.vehicleId = vehicleId;
        this.isFree = false;
    }

    public void freeSpot() {
        this.vehicleId = "";
        this.isFree = true;
    }

    public boolean isFree() {
        return this.isFree;
    }

}
