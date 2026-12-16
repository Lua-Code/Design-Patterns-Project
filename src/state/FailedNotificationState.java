package state;

public final class FailedNotificationState implements NotificationState {
    @Override public String getStatus() { return "Failed"; }
    @Override public NotificationState markSent() { throw new IllegalStateException("A failed notification cannot be marked sent."); }
    @Override public NotificationState markFailed() { throw new IllegalStateException("Notification is already failed."); }
}
