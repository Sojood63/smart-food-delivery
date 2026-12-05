package edu.najah.stu.notification;

import edu.najah.stu.event.DriverEvent;
import edu.najah.stu.event.EventListener;
import edu.najah.stu.event.SystemEvent;

import java.io.PrintStream;

/**
 * Shows driver notifications as they would appear in the drivers' app.
 * Drivers have no email, so their messages are printed. Other events are ignored.
 */
public class DriverAppListener implements EventListener {

    private final PrintStream out;

    /**
     * Creates the listener.
     *
     * @param out where the drivers' messages are shown; must not be null
     */
    public DriverAppListener(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Output must not be null");
        }
        this.out = out;
    }

    @Override
    public void onEvent(SystemEvent event) {
        if (event instanceof DriverEvent driverEvent) {
            out.println("[Driver app] To " + driverEvent.driver().getName() + " (" + driverEvent.driver().getId()
                    + "): " + driverEvent.subject() + " - " + driverEvent.message());
        }
    }
}
