import java.time.LocalDateTime;

public final class Car extends Vehicle {

    public Car(String registrationNumber, String ownerName, LocalDateTime entryTime) {
        super(registrationNumber, ownerName, entryTime, VehicleType.CAR);
    }
}
