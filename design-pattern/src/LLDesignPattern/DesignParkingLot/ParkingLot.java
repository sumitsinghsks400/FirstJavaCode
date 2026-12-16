package LLDesignPattern.DesignParkingLot;

import java.util.*;

public class ParkingLot {

    private final List<ParkingSpot> spots = new ArrayList<>();
    private final Map<String, ParkingSpot> parkedVehicles = new HashMap<>();

    public ParkingLot(int capacity) {
        for (int i = 1; i <= capacity; i++) {
            spots.add(new ParkingSpot(i));
        }
    }

    public int parkVehicle(Vehicle vehicle) {

        if (parkedVehicles.containsKey(vehicle.getRegistrationNumber())) {
            throw new IllegalArgumentException("Vehicle already parked");
        }

 /*       for (ParkingSpot spot : spots) {

            if (spot.isAvailable()) {

                spot.park(vehicle);
                parkedVehicles.put(vehicle.getRegistrationNumber(), spot);
                return spot.getSpotNumber();
            }
        }*/
        return spots.stream()
                .filter(ParkingSpot::isAvailable)
                .findFirst()
                .map(spot -> {
                    spot.park(vehicle);
                    parkedVehicles.put(vehicle.getRegistrationNumber(), spot);
                    return spot.getSpotNumber();
                })
                .orElse(-1);
      //  throw new IllegalStateException("Parking lot is full");
    }

    public void removeVehicle(String registrationNumber) {

        ParkingSpot spot = parkedVehicles.remove(registrationNumber);

        if (spot == null) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        spot.removeVehicle();
    }

    public int getAvailableSpots() {

        int count = 0;

        for (ParkingSpot spot : spots) {
            if (spot.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public boolean isVehicleParked(String registrationNumber) {
        return parkedVehicles.containsKey(registrationNumber);
    }
}
