package com.example;

import java.util.HashMap;
import java.util.Map;

public class Floor {
    Map<String, Spot> floorMap;
    String floorId;
    boolean isFull;
    Map<Size, Integer> sizeToTotalSpots = new HashMap<>();
    Map<Size, Integer> sizeToFreeSpots = new HashMap<>();

    public Floor(String floorId, int smallSpots, int mediumSpots, int largeSpots) {
        floorMap = new HashMap<>();
        for (int i = 0; i < smallSpots; i++) {
            Spot spot = new Spot(String.valueOf(i), Size.SMALL, floorId);
            floorMap.put(String.valueOf(i), spot);
        }

        for (int i = smallSpots; i < smallSpots + mediumSpots; i++) {
            Spot spot = new Spot(String.valueOf(i), Size.MEDIUM, floorId);
            floorMap.put(String.valueOf(i), spot);
        }

        for (int i = smallSpots + mediumSpots; i < smallSpots + mediumSpots + largeSpots; i++) {
            Spot spot = new Spot(String.valueOf(i), Size.LARGE, floorId);
            floorMap.put(String.valueOf(i), spot);
        }
        isFull = false;
        this.floorId = floorId;
        sizeToTotalSpots.put(Size.LARGE, largeSpots);
        sizeToTotalSpots.put(Size.MEDIUM, mediumSpots);
        sizeToTotalSpots.put(Size.SMALL, smallSpots);
        sizeToFreeSpots.put(Size.LARGE, largeSpots);
        sizeToFreeSpots.put(Size.MEDIUM, mediumSpots);
        sizeToFreeSpots.put(Size.SMALL, smallSpots);
    }

    public void spotReserved(Size size) {
        sizeToFreeSpots.put(size, sizeToFreeSpots.get(size) - 1);
    }

    public Spot findEmptySpot(Size size) {
        if (sizeToFreeSpots.get(size) > 0) {
            for (Spot spot : floorMap.values()) {
                if (spot.isFree && spot.size == size) {
                    return spot;
                }
            }
        }
        if (size == Size.SMALL) {
            for (Spot spot : floorMap.values()) {
                if (spot.isFree && spot.size == Size.MEDIUM) {
                    return spot;
                }
            }
        }
        if (size == Size.SMALL || size == Size.MEDIUM) {
            for (Spot spot : floorMap.values()) {
                if (spot.isFree && spot.size == Size.LARGE) {
                    return spot;
                }
            }
        }
        return null;
    }

    public boolean isFull() {
        return isFull;
    }

    public boolean isSpotAvailable(Size size) {
        return sizeToFreeSpots.get(size) > 0;

    }

    public boolean isAnySpotAvailable(Size size) {
        if (size == Size.LARGE) {
            return isSpotAvailable(Size.LARGE);
        }
        if (size == Size.MEDIUM) {
            return isSpotAvailable(Size.MEDIUM) || isSpotAvailable(Size.LARGE);
        }
        if (size == Size.SMALL) {
            return isSpotAvailable(Size.MEDIUM) || isSpotAvailable(Size.LARGE) || isSpotAvailable(Size.SMALL);
        }
        return false;
    }

    public void spotUnreserved(Size size) {
        sizeToFreeSpots.put(size, sizeToFreeSpots.get(size) + 1);
    }
}
