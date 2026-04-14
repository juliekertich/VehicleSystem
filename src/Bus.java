 public class Bus extends Vehicle {

    private int passengerCapacity;
    private boolean isPublicTransport;

    public Bus(String make, String model, int year,
               int passengerCapacity, boolean isPublicTransport) {
        super(make, model, year);
        this.passengerCapacity = passengerCapacity;
        this.isPublicTransport = isPublicTransport;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            currentSpeed += 10;
            fuelLevel    -= 5;
            System.out.println("[Bus] Accelerating slowly — speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("[Bus] Out of fuel!");
        }
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[Bus] Bus has come to a full stop. Doors opening.");
    }

    @Override
    public void gas() {
        fuelLevel = Math.min(100, fuelLevel + 50);
        System.out.println("[Bus] Diesel tank refilled. Fuel level: " + fuelLevel + "%");
    }

    public int     getPassengerCapacity() { return passengerCapacity; }
    public boolean isPublicTransport()    { return isPublicTransport; }
}

