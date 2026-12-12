package edu.najah.stu.domain;

/**
 * Rides a motorcycle: the fastest in town, for medium trips (8 km, 10 items).
 */
public class MotorcycleDriver extends Driver {
    private static final double SPEED_KMH = 35;
    private static final double MAX_DISTANCE_KM = 8;
    private static final int MAX_ITEMS = 10;

    /**
     * Creates a motorcycle driver.
     *
     * @param id       unique id
     * @param name     the driver's name
     * @param location where the driver is now
     */
    public MotorcycleDriver(String id, String name, Location location) {
        super(id, name, location, SPEED_KMH, MAX_DISTANCE_KM, MAX_ITEMS);
    }

    @Override
    public String vehicle() {
        return "Motorcycle";
    }
}
