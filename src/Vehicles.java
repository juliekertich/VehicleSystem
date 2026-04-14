abstract class Vehicle {
    // Data fields
    protected String make;
    protected String model;
    protected int year;
    protected double fuelLevel;   // percentage 0-100
    protected double currentSpeed;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = 100.0;
        this.currentSpeed = 0.0;
    }


    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    // Concrete shared method
    public void displayInfo() {
        System.out.println("Vehicle: " + year + " " + make + " " + model);
        System.out.println("Speed: " + currentSpeed + " km/h | Fuel: " + fuelLevel + "%");
    }

    // Getters
    public String getMake()        { return make; }
    public String getModel()       { return model; }
    public int    getYear()        { return year; }
    public double getFuelLevel()   { return fuelLevel; }
    public double getCurrentSpeed(){ return currentSpeed; }
}

