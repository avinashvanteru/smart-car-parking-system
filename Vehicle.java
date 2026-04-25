import java.time.Duration;
import java.time.LocalDateTime;

public sealed abstract class Vehicle permits Car, Bike, Truck {

    protected String registrationNumber;
    protected String ownerName;
    protected LocalDateTime entryTime;
    protected VehicleType vehicleType;

    public Vehicle(String registrationNumber, String ownerName, LocalDateTime entryTime, VehicleType vehicleType) {
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.entryTime = entryTime;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public double calculateParkingFee() {
        long hours = Duration.between(entryTime, LocalDateTime.now()).toHours();

        return switch (vehicleType) {
            case CAR -> hours * 50;
            case BIKE -> hours * 20;
            case TRUCK -> hours * 100;
        };
    }

    public void displayVehicleInfo() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Owner: " + ownerName);
        System.out.println("Type: " + vehicleType);
        System.out.println("Entry Time: " + entryTime);
    }
}
