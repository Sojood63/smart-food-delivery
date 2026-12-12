package edu.najah.stu.domain;

/**
 * Rides a bicycle: slow, short trips (3 km) and small orders (5 items) only.
 */
public class BicycleDriver extends Driver {
    private static final double SPEED_KMH = 15;
    private static final double MAX_DISTANCE_KM = 3;
    private static final int MAX_ITEMS = 5;

    /**
     * Creates a bicycle driver.
     *
     * @param id       unique id
     * @param name     the driver's name
     * @param location where the driver is now
     */
    public BicycleDriver(String id, String name, Location location) {
        super(id, name, location, SPEED_KMH, MAX_DISTANCE_KM, MAX_ITEMS);
    }


    @Override
    public String vehicle() {
        return "Bicycle";
    }
}
