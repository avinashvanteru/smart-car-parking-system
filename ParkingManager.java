import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class ParkingManager {

    private List<Vehicle> parkedVehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        parkedVehicles.add(vehicle);
        System.out.println("Vehicle Added Successfully");
    }

    public void removeVehicle(String registrationNumber) {
        parkedVehicles.removeIf(v -> v.getRegistrationNumber().equalsIgnoreCase(registrationNumber));
        System.out.println("Vehicle Removed Successfully");
    }

    public void displayAllVehicles() {
        parkedVehicles.forEach(Vehicle::displayVehicleInfo);
    }

    public void searchVehicle(String registrationNumber) {
        parkedVehicles.stream()
                .filter(v -> v.getRegistrationNumber().equalsIgnoreCase(registrationNumber))
                .findFirst()
                .ifPresentOrElse(
                        Vehicle::displayVehicleInfo,
                        () -> System.out.println("Vehicle Not Found")
                );
    }

    public void sortVehiclesByOwnerName() {
        parkedVehicles.stream()
                .sorted(Comparator.comparing(Vehicle::getOwnerName))
                .forEach(Vehicle::displayVehicleInfo);
    }

    public void showLongStayVehicles() {
        parkedVehicles.stream()
                .filter(v -> Duration.between(v.getEntryTime(), java.time.LocalDateTime.now()).toHours() > 24)
                .forEach(Vehicle::displayVehicleInfo);
    }

    public void groupVehiclesByType() {
        Map<VehicleType, List<Vehicle>> groupedVehicles = parkedVehicles.stream()
                .collect(Collectors.groupingBy(Vehicle::getVehicleType));

        groupedVehicles.forEach((type, vehicles) -> {
            System.out.println(type + ": " + vehicles.size());
        });
    }

    public double calculateRevenue() {
        return parkedVehicles.stream()
                .mapToDouble(Vehicle::calculateParkingFee)
                .sum();
    }

    public void exportReport() {
        try {
            List<String> lines = parkedVehicles.stream()
                    .map(v -> v.getRegistrationNumber() + " - " + v.getOwnerName())
                    .toList();

            Files.write(Path.of("parking_report.txt"), lines);
            System.out.println("Report Exported Successfully");
        } catch (Exception e) {
            System.out.println("Error Exporting Report");
        }
    }

    public void generateConcurrentReports() {
        ExecutorService service = Executors.newFixedThreadPool(2);

        service.submit(() -> {
            System.out.println("Total Revenue: " + calculateRevenue());
        });

        service.submit(this::showLongStayVehicles);

        service.shutdown();
    }
}
