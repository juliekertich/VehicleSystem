public class SportsCar extends Vehicle implements Automobile {

    private int numberOfDoors;
    private int passengerCapacity;
    private int topSpeedKmh;
    private boolean trunkOpen;
    private boolean acOn;

    public SportsCar(String make, String model, int year, int topSpeedKmh) {
        super(make, model, year);
        this.numberOfDoors     = 2;
        this.passengerCapacity = 2;
        this.topSpeedKmh       = topSpeedKmh;
        this.trunkOpen         = false;
        this.acOn              = false;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0 && currentSpeed < topSpeedKmh) {
            currentSpeed = Math.min(currentSpeed + 40, topSpeedKmh);
            fuelLevel   -= 8;
            System.out.println("[SportsCar] VROOOOM — speed: " + currentSpeed + " km/h");
        } else if (currentSpeed >= topSpeedKmh) {
            System.out.println("[SportsCar] Already at top speed: " + topSpeedKmh + " km/h");
        } else {
            System.out.println("[SportsCar] Out of fuel!");
        }
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[SportsCar] Emergency brakes! Stopped from high speed.");
    }

    @Override
    public void gas() {
        fuelLevel = 100;
        System.out.println("[SportsCar] Premium fuel loaded. Fuel level: " + fuelLevel + "%");
    }

    @Override
    public void openTrunk() {
        trunkOpen = true;
        System.out.println("[SportsCar] Frunk (front trunk) opened.");
    }

    @Override
    public void closeTrunk() {
        trunkOpen = false;
        System.out.println("[SportsCar] Frunk closed.");
    }

    @Override
    public void activateAirConditioning() {
        acOn = !acOn;
        System.out.println("[SportsCar] AC " + (acOn ? "ON" : "OFF"));
    }

    @Override
    public void honk() {
        System.out.println("[SportsCar] *aggressive horn*");
    }

    @Override
    public int getNumberOfDoors()     { return numberOfDoors; }

    @Override
    public int getPassengerCapacity() { return passengerCapacity; }

    public int getTopSpeedKmh()       { return topSpeedKmh; }
}


