package state;

public final class SentNotificationState implements NotificationState {
    @Override public String getStatus() { return "Sent (simulated)"; }
    @Override public NotificationState markSent() { throw new IllegalStateException("Notification is already sent."); }
    @Override public NotificationState markFailed() { throw new IllegalStateException("A sent notification cannot be marked failed."); }
}
