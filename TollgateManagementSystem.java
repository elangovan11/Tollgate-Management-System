import java.util.ArrayList;
import java.util.Scanner;

// ---- Model Class (Encapsulation) ----
class Vehicle {
    private String vehicleNumber;
    private String vehicleType;
    private int tollAmount;

    Vehicle(String vehicleNumber, String vehicleType, int tollAmount) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.tollAmount = tollAmount;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getTollAmount() {
        return tollAmount;
    }
}

// ---- Main System ----
public class TollgateManagementSystem {

    // Method to calculate toll based on vehicle type
    public static int getToll(String type) {
        switch (type.toLowerCase()) {
            case "car":
                return 70;
            case "truck":
                return 150;
            case "bike":
                return 40;
            case "bus":
                return 120;
            default:
                return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> records = new ArrayList<>();

        while (true) {

            System.out.println("\n===== TOLL GATE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Vehicle Entry");
            System.out.println("2. View All Records");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine();

                    System.out.print("Enter Vehicle Type (Car/Truck/Bike/Bus): ");
                    String type = sc.nextLine();

                    int toll = getToll(type);

                    if (toll == 0) {
                        System.out.println("Invalid vehicle type! Entry not added.");
                    } else {
                        records.add(new Vehicle(number, type, toll));
                        System.out.println("Vehicle added successfully! Toll = ₹" + toll);
                    }
                    break;

                case 2:
                    if (records.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        System.out.println("\n--- Toll Records ---");
                        for (Vehicle v : records) {
                            System.out.println("Vehicle No: " + v.getVehicleNumber() +
                                    " | Type: " + v.getVehicleType() +
                                    " | Toll: ₹" + v.getTollAmount());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

