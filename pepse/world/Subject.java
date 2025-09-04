package pepse.world;

/**
 * Interface for a subject that observers can attach to, be removed from, and be notified by.
 */
public interface Subject {

    /**
     * Attaches an observer to the subject.
     *
     * @param observer The observer to attach.
     */
    void attach(Observer observer);

    /**
     * Removes an observer from the subject.
     *
     * @param observer The observer to remove.
     */
    void remove(Observer observer);

    /**
     * Notifies all attached observers when an event occurs.
     */
    void notifyObservers();

}
