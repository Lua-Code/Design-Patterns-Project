package adapter;

import factory.Notification;
import observer.EventListener;

public class NotificationAdapter implements EventListener {

    private final Notification notification;
    private final String recipient;

    public NotificationAdapter(Notification notification, String recipient) {
        this.notification = notification;
        this.recipient = recipient;
    }

    @Override
    public void update(String eventType, String message) {
        notification.send(recipient, eventType + ": " + message);
    }
}
