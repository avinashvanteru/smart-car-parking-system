import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ParkingManager manager = new ParkingManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Car Parking System ---");
            System.out.println("1. Add Car");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Vehicles");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Sort By Owner Name");
            System.out.println("6. Show Revenue");
            System.out.println("7. Export Report");
            System.out.println("8. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Registration Number: ");
                    String reg = scanner.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String owner = scanner.nextLine();

                    Vehicle car = new Car(reg, owner, LocalDateTime.now());
                    manager.addVehicle(car);
                }
                case 2 -> {
                    System.out.print("Enter Registration Number: ");
                    String reg = scanner.nextLine();
                    manager.removeVehicle(reg);
                }
                case 3 -> manager.displayAllVehicles();
                case 4 -> {
                    System.out.print("Enter Registration Number: ");
                    String reg = scanner.nextLine();
                    manager.searchVehicle(reg);
                }
                case 5 -> manager.sortVehiclesByOwnerName();
                case 6 -> System.out.println("Revenue: " + manager.calculateRevenue());
                case 7 -> manager.exportReport();
                case 8 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
