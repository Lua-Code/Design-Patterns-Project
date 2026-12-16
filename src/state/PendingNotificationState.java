package state;

public final class PendingNotificationState implements NotificationState {
    @Override public String getStatus() { return "Pending"; }
    @Override public NotificationState markSent() { return new SentNotificationState(); }
    @Override public NotificationState markFailed() { return new FailedNotificationState(); }
}
