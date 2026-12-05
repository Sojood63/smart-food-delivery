package edu.najah.stu.notification;

import edu.najah.stu.OrderTestData;
import edu.najah.stu.domain.BicycleDriver;
import edu.najah.stu.domain.Order;
import edu.najah.stu.domain.StandardOrder;
import edu.najah.stu.event.DriverEvent;
import edu.najah.stu.event.EventBus;
import edu.najah.stu.event.OrderEvent;
import edu.najah.stu.payment.CashPaymentService;
import edu.najah.stu.pricing.PricingService;
import edu.najah.stu.repository.InMemoryOrderRepository;
import edu.najah.stu.service.OrderService;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Drivers see their notifications in the drivers' app (Observer pattern).
 */
class DriverAppListenerTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private final DriverAppListener listener =
            new DriverAppListener(new PrintStream(output, true, StandardCharsets.UTF_8));

    private Order order() {
        OrderService service = new OrderService(OrderTestData.restaurants(), new InMemoryOrderRepository(),
                OrderTestData.users(OrderTestData.customer()), new PricingService(() -> OrderTestData.MONDAY_4PM),
                new CashPaymentService(), () -> OrderTestData.MONDAY_4PM, event -> { });
        return service.placeOrder(OrderTestData.customer(), "manual-04", Map.of("manual-04-1", 1),
                OrderTestData.campusAddress(), new StandardOrder(), null);
    }

    @Test
    void showsTheDriversMessage() {
        Order order = order();
        order.assignDriver(new BicycleDriver("D1", "Ahmad", OrderTestData.CAMPUS));
        EventBus bus = new EventBus();
        bus.subscribe(listener);

        bus.publish(DriverEvent.assigned(order));

        assertEquals("[Driver app] To Ahmad (D1): New delivery O1 - " + DriverEvent.assigned(order).message()
                + System.lineSeparator(), output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void ignoresEventsForOtherPeople() {
        listener.onEvent(OrderEvent.placed(order()));

        assertEquals("", output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void needsSomewhereToPrint() {
        assertThrows(IllegalArgumentException.class, () -> new DriverAppListener(null));
    }
}
