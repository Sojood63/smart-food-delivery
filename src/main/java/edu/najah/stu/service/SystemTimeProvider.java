package edu.najah.stu.service;

import java.time.LocalDateTime;

/**
 * {@link TimeProvider} that returns the real time of the machine.
 */
public class SystemTimeProvider implements TimeProvider {

    /**
     * Creates a time provider that reads the system clock.
     */
    public SystemTimeProvider() {
        // nothing to set up
    }

    @Override
    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}