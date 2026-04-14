interface Automobile {

    int MAX_PASSENGERS = 7;
    int MIN_DOORS      = 2;

    void openTrunk();
    void closeTrunk();
    void activateAirConditioning();
    void honk();
    int  getNumberOfDoors();
    int  getPassengerCapacity();
}

