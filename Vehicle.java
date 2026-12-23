public abstract class Vehicle {

    protected String brand;
    private int year;
    String vehicleId;
    protected Driver driver;

    private static int nextId = 1;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.vehicleId = "VEH-" + (nextId++);
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("[" + vehicleId + "] " + year + " " + brand
                + " (" + getClass().getSimpleName() + ")");
    }

    public int getYear() {
        return year;
    }

    public String getBrand() {
        return brand;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        if (driver != null) {
            driver.addVehicle(this);
        }
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("   No driver assigned to " + vehicleId);
        }
    }
}
