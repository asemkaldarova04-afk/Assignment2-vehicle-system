public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2021, false);
        Truck truck = new Truck("Volvo", 2023, 12.5, 3);

        Driver alice = new Driver("Alice Johnson", "DL-10293");
        Driver bob = new Driver("Bob Smith", "DL-48213");

        car.assignDriver(alice);
        truck.assignDriver(alice);
        motorcycle.assignDriver(bob);

        Vehicle[] fleet = { car, motorcycle, truck };

        for (Vehicle v : fleet) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        System.out.println("Driver assignments:");
        for (Vehicle v : fleet) {
            v.displayDriver();
        }
    }
}
