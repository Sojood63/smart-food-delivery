package edu.najah.stu.delivery;

import edu.najah.stu.OrderTestData;
import edu.najah.stu.domain.BicycleDriver;
import edu.najah.stu.domain.CarDriver;
import edu.najah.stu.domain.Driver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * The manager picks a driver by id from the list of drivers who can take the order.
 */
class ChosenDriverStrategyTest {

    private final Driver ahmad = new BicycleDriver("D1", "Ahmad", OrderTestData.CAMPUS);
    private final Driver yousef = new CarDriver("D4", "Yousef", OrderTestData.CAMPUS);

    @Test
    void picksTheDriverWithThatId() {
        ChosenDriverStrategy strategy = new ChosenDriverStrategy(" d4 ");

        assertEquals(Optional.of(yousef), strategy.choose(List.of(ahmad, yousef), null));
        assertEquals("Chosen driver", strategy.name());
    }

    @Test
    void aDriverWhoCannotTakeTheOrderIsNotPicked() {
        assertEquals(Optional.empty(), new ChosenDriverStrategy("D9").choose(List.of(ahmad, yousef), null));
        assertEquals(Optional.empty(), new ChosenDriverStrategy("D1").choose(List.of(), null));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void anEmptyIdIsRejected(String driverId) {
        assertThrows(IllegalArgumentException.class, () -> new ChosenDriverStrategy(driverId));
    }
}
