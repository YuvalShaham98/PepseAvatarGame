package pepse.world;

/**
 * The Observer interface should be implemented by any class whose objects are intended to be notified
 * when an event occurs. This is part of the Observer design pattern.
 */
public interface Observer {

    /**
     * This method is called to notify the observer of an update or change.
     * Implementing classes should define the actions to be taken upon notification.
     */
    void update();

}
