package LLDesignPattern.DesignParkingLot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotTest {

    private ParkingLot parkingLot;

    @BeforeEach
    void setup() {
        parkingLot = new ParkingLot(2);
    }

    @Test
    void shouldParkVehicle() {

        Vehicle car = new Vehicle("KA01AB1234", VehicleType.CAR);

        int spot = parkingLot.parkVehicle(car);

        assertEquals(1, spot);
        assertTrue(parkingLot.isVehicleParked("KA01AB1234"));
    }

    @Test
    void shouldParkMultipleVehicles() {

        parkingLot.parkVehicle(new Vehicle("CAR1", VehicleType.CAR));
        parkingLot.parkVehicle(new Vehicle("BIKE1", VehicleType.BIKE));

        assertEquals(0, parkingLot.getAvailableSpots());
    }

    @Test
    void shouldRemoveVehicle() {

        Vehicle car = new Vehicle("CAR1", VehicleType.CAR);

        parkingLot.parkVehicle(car);
        parkingLot.removeVehicle("CAR1");

        assertFalse(parkingLot.isVehicleParked("CAR1"));
        assertEquals(2, parkingLot.getAvailableSpots());
    }

    @Test
    void shouldThrowWhenLotIsFull() {

        parkingLot.parkVehicle(new Vehicle("A", VehicleType.CAR));
        parkingLot.parkVehicle(new Vehicle("B", VehicleType.BIKE));

        assertThrows(
                IllegalStateException.class,
                () -> parkingLot.parkVehicle(
                        new Vehicle("C", VehicleType.CAR))
        );
    }

    @Test
    void shouldThrowForDuplicateVehicle() {

        Vehicle car = new Vehicle("CAR1", VehicleType.CAR);

        parkingLot.parkVehicle(car);

        assertThrows(
                IllegalArgumentException.class,
                () -> parkingLot.parkVehicle(car)
        );
    }

    @Test
    void shouldThrowWhenVehicleNotFound() {

        assertThrows(
                IllegalArgumentException.class,
                () -> parkingLot.removeVehicle("UNKNOWN")
        );
    }
}
