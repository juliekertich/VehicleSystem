public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String make, String model, int year, boolean hasSidecar) {
        super(make, model, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            currentSpeed += 20;
            fuelLevel    -= 2;
            System.out.println("[Motorcycle] Twisting throttle — speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("[Motorcycle] Out of fuel!");
        }
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[Motorcycle] Brakes applied — stopped.");
    }

    @Override
    public void gas() {
        fuelLevel = Math.min(100, fuelLevel + 30);
        System.out.println("[Motorcycle] Refuelled. Fuel level: " + fuelLevel + "%");
    }

    public boolean hasSidecar() { return hasSidecar; }
}

