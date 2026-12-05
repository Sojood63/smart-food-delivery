package edu.najah.stu.delivery;

import edu.najah.stu.domain.Driver;
import edu.najah.stu.domain.Order;

import java.util.List;
import java.util.Optional;

/**
 * Takes the driver the manager picked by id, if that driver may take the order.
 */
public class ChosenDriverStrategy implements DriverSelectionStrategy {

    private final String driverId;

    /**
     * Creates the strategy.
     *
     * @param driverId the id of the driver the manager picked, for example {@code "D1"}; must not be empty
     */
    public ChosenDriverStrategy(String driverId) {
        if (driverId == null || driverId.isBlank()) {
            throw new IllegalArgumentException("Please type a driver id");
        }
        this.driverId = driverId.trim();
    }

    @Override
    public String name() {
        return "Chosen driver";
    }

    @Override
    public Optional<Driver> choose(List<Driver> eligible, Order order) {
        return eligible.stream()
                .filter(driver -> driver.getId().equalsIgnoreCase(driverId))
                .findFirst();
    }
}
