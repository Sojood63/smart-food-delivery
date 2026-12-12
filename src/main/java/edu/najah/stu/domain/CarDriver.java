package edu.najah.stu.domain;

/**
 * Drives a car: long trips (20 km) and large orders (50 items).
 */
public class CarDriver extends Driver {
    private static final double SPEED_KMH = 30;
    private static final double MAX_DISTANCE_KM = 20;
    private static final int MAX_ITEMS = 50;

    /**
     * Creates a car driver.
     *
     * @param id       unique id
     * @param name     the driver's name
     * @param location where the driver is now
     */
    public CarDriver(String id, String name, Location location) {
        super(id, name, location, SPEED_KMH, MAX_DISTANCE_KM, MAX_ITEMS);
    }

    @Override
    public String vehicle() {
        return "Car";
    }
}
