public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       OOP Lab 1 — Vehicle Demo         ");
        System.out.println("========================================\n");


        Sedan sedan = new Sedan("Toyota", "Camry", 2023);
        sedan.displayInfo();
        System.out.println();


        System.out.println("--- METHOD OVERRIDING (Sedan overrides Vehicle.accelerate()) ---");
        Vehicle vehicleRef = sedan;   // upcasting to Vehicle reference
        vehicleRef.accelerate();      // calls Sedan's version at runtime ✓
        vehicleRef.accelerate();
        vehicleRef.accelerate();
        sedan.displayInfo();
        System.out.println();



        System.out.println("--- METHOD OVERLOADING (three versions of accelerate()) ---");


        sedan.accelerate(25.0);


        sedan.accelerate(30.0, 4);

        sedan.displayInfo();
        System.out.println();


        System.out.println("--- Automobile Interface Methods ---");
        sedan.honk();
        sedan.activateAirConditioning();
        sedan.openTrunk();
        sedan.closeTrunk();
        System.out.println("Doors: " + sedan.getNumberOfDoors()
                + " | Passengers: " + sedan.getPassengerCapacity());
        System.out.println();


        sedan.stop();
        sedan.displayInfo();
        System.out.println();


        System.out.println("--- Polymorphism: Vehicle array ---");
        Vehicle[] fleet = {
                new Motorcycle("Honda", "CBR500", 2022, false),
                new Bus("Volvo", "B7RLE", 2021, 60, true),
                new SportsCar("Ferrari", "F8", 2023, 340)
        };

        for (Vehicle v : fleet) {
            v.accelerate();   // each class's own accelerate() is called
        }
    }
}
