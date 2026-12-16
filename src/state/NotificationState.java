package state;

/** State of a notification as it moves through the send flow. */
public interface NotificationState {
    String getStatus();
    NotificationState markSent();
    NotificationState markFailed();
}
