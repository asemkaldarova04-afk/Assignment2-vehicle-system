# Vehicle Management System

## A. Project Overview

For this assignment I built a small Vehicle Management System in Java to
practice inheritance, composition and abstraction. I have a few vehicle
types — Car, Motorcycle and Truck — that all come from one abstract
Vehicle class, and each vehicle gets a Driver assigned to it.

## B. Class Hierarchy

```
            Vehicle (abstract)
           /    |       \
        Car  Motorcycle  Truck

Driver  <>------  Vehicle   (composition: Vehicle holds a Driver)
Driver  o------*  Vehicle   (aggregation: one Driver, many Vehicles)
```

I made Vehicle abstract because every vehicle shares the same brand/year
fields and the same displayInfo() output, but how an engine actually
starts and stops is different for every vehicle type — so I left
startEngine() and stopEngine() as abstract methods and let each
subclass implement them its own way.

Car, Motorcycle and Truck each extend Vehicle and call
super(brand, year) in their constructor instead of repeating that
logic. Each one overrides startEngine(), stopEngine(), and
displayInfo() — for displayInfo() I call super.displayInfo() first so
I still get the shared part, then I print the extra fields that are
specific to that subclass (like doors/fuelType for Car).

For access modifiers: I made brand protected since the subclasses use
it directly when printing their engine messages, year private with a
getter, and vehicleId has no modifier at all (default/package-private)
— I used that one because it's just an internal id that nothing
outside the package needs to see.

For the Driver side of things: every Vehicle holds a driver field
(composition), and Driver keeps a list of the vehicles it's been
assigned to (aggregation), so the same driver can be linked to more
than one vehicle. In my Main class, Alice is assigned to both the car
and the truck to show that.

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

(adding my own terminal screenshot here, saved in docs/screenshots/)

Output from running it:

```
Toyota car: turning key, engine started (Petrol).
[VEH-1] 2022 Toyota (Car)
   Doors: 4, Fuel: Petrol
Toyota car: engine switched off.

Harley-Davidson motorcycle: kick-starting engine.
[VEH-2] 2021 Harley-Davidson (Motorcycle)
   Sidecar: No
Harley-Davidson motorcycle: engine stopped.

Volvo truck: diesel engine rumbling to life.
[VEH-3] 2023 Volvo (Truck)
   Capacity: 12.5 tons, Axles: 3
Volvo truck: engine shut down.

Driver assignments:
   Driver: Alice Johnson (License: DL-10293)
   Driver: Bob Smith (License: DL-48213)
   Driver: Alice Johnson (License: DL-10293)
```

## E. Reflection

Making Vehicle abstract really simplified my design — I only had to
write displayInfo() once, and the fields every vehicle needs (brand,
year) only live in one place. The parts that genuinely differ between
vehicle types, like how the engine starts, I left abstract and
implemented separately in each subclass instead of trying to cram
every case into one method with a bunch of if-statements.

Method overriding is what made the loop in Main so short: even though
the loop only knows it's holding Vehicle objects, calling
v.startEngine() still runs the correct version for whichever subclass
that object actually is, so I didn't need to check types manually
anywhere.

The part I had to think about the most was protected vs default
access. I went with protected for brand because the subclasses need to
read it directly, and default (no modifier) for vehicleId and for
Driver.addVehicle(), since those are really just internal bookkeeping
between Vehicle and Driver in the same package — there was no reason
to make them public.

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   └── uml-diagram.png
├── README.md
└── .gitignore
```
