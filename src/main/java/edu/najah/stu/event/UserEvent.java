package edu.najah.stu.event;

import edu.najah.stu.domain.User;

/**
 * An event for a person with an account: a customer, a manager or the admin.
 * These events are sent by email.
 */
public interface UserEvent extends SystemEvent {

    /**
     * Returns the person to tell.
     *
     * @return the receiver
     */
    User recipient();
}
