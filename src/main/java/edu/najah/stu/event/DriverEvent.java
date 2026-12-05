package edu.najah.stu.event;

import edu.najah.stu.domain.Driver;
import edu.najah.stu.domain.Order;

/**
 * Tells a driver about a delivery (Observer pattern: driver notifications).
 *
 * @param driver  the driver to tell
 * @param order   the order to deliver
 * @param subject a short title
 * @param message what the driver has to do
 */
public record DriverEvent(Driver driver, Order order, String subject, String message) implements SystemEvent {

    /**
     * A driver was given a new order to deliver.
     *
     * @param order the order, with its driver already assigned
     * @return the event for that driver
     * @throws IllegalArgumentException if the order has no driver
     */
    public static DriverEvent assigned(Order order) {
        Driver driver = order.getDriver()
                .orElseThrow(() -> new IllegalArgumentException("Order " + order.getId() + " has no driver"));
        return new DriverEvent(driver, order, "New delivery " + order.getId(),
                "Pick up " + order.itemCount() + " items at " + order.getRestaurant().getName()
                        + " and deliver them to " + order.getAddress().description() + ". Collect "
                        + order.total().toPlainString() + " ILS in cash.");
    }
}
