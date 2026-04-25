import java.time.LocalDateTime;

public final class Bike extends Vehicle {

    public Bike(String registrationNumber, String ownerName, LocalDateTime entryTime) {
        super(registrationNumber, ownerName, entryTime, VehicleType.BIKE);
    }
}
