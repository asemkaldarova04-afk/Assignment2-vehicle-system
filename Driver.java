import java.util.ArrayList;
import java.util.List;

public class Driver {

    private String name;
    private String licenseNumber;
    private List<Vehicle> assignedVehicles = new ArrayList<>();

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    void addVehicle(Vehicle vehicle) {
        if (!assignedVehicles.contains(vehicle)) {
            assignedVehicles.add(vehicle);
        }
    }

    public void displayDriverInfo() {
        System.out.println("   Driver: " + name + " (License: " + licenseNumber + ")");
    }

    public String getName() {
        return name;
    }

    public List<Vehicle> getAssignedVehicles() {
        return assignedVehicles;
    }
}
