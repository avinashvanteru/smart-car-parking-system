import java.time.LocalDateTime;

public final class Truck extends Vehicle {

    public Truck(String registrationNumber, String ownerName, LocalDateTime entryTime) {
        super(registrationNumber, ownerName, entryTime, VehicleType.TRUCK);
    }
}
