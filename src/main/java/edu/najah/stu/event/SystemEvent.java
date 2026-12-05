package edu.najah.stu.event;

/**
 * Something that happened in the system and that someone should be told about.
 *
 * <p>Each event knows what to say. Events for a person with an account are
 * {@link UserEvent}s and are emailed; other listeners, such as the drivers'
 * app, pick the events meant for them (Observer pattern, Open/Closed principle).</p>
 */
public interface SystemEvent {

    /**
     * Returns a short title for the event, used as the email subject.
     *
     * @return the subject
     */
    String subject();

    /**
     * Returns what happened, in a few plain sentences.
     *
     * @return the message, without greeting or signature
     */
    String message();
}
