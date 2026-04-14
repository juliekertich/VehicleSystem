public class Sedan extends Vehicle implements Automobile {

    private int numberOfDoors;
    private int passengerCapacity;
    private boolean trunkOpen;
    private boolean acOn;

    public Sedan(String make, String model, int year) {
        super(make, model, year);
        this.numberOfDoors     = 4;
        this.passengerCapacity = 5;
        this.trunkOpen         = false;
        this.acOn              = false;
    }

    // ---- Overriding abstract methods from Vehicle ----

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            currentSpeed += 15;
            fuelLevel    -= 3;
            System.out.println("[Sedan] Accelerating — speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("[Sedan] Cannot accelerate, tank is empty!");
        }
    }

    // ---- METHOD OVERLOADING ----

    /** Overloaded: accelerate by a specific amount */
    public void accelerate(double amount) {
        if (fuelLevel > 0) {
            currentSpeed += amount;
            fuelLevel    -= (amount * 0.2);
            System.out.println("[Sedan] Accelerating by " + amount
                    + " km/h — new speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("[Sedan] Cannot accelerate, tank is empty!");
        }
    }

    /** Overloaded: accelerate with amount AND gear */
    public void accelerate(double amount, int gear) {
        if (fuelLevel > 0) {
            currentSpeed += amount;
            fuelLevel    -= (amount * 0.15);
            System.out.println("[Sedan] Shifting to gear " + gear
                    + ", accelerating by " + amount
                    + " km/h — new speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("[Sedan] Cannot accelerate, tank is empty!");
        }
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[Sedan] Brakes applied smoothly — stopped.");
    }

    @Override
    public void gas() {
        fuelLevel = 100;
        System.out.println("[Sedan] Petrol tank full. Fuel level: " + fuelLevel + "%");
    }

    // ---- Implementing Automobile interface methods ----

    @Override
    public void openTrunk() {
        trunkOpen = true;
        System.out.println("[Sedan] Trunk opened.");
    }

    @Override
    public void closeTrunk() {
        trunkOpen = false;
        System.out.println("[Sedan] Trunk closed.");
    }

    @Override
    public void activateAirConditioning() {
        acOn = !acOn;
        System.out.println("[Sedan] Air conditioning " + (acOn ? "ON" : "OFF") + ".");
    }

    @Override
    public void honk() {
        System.out.println("[Sedan] Beep beep!");
    }

    @Override
    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public int getPassengerCapacity() { return passengerCapacity; }
}


