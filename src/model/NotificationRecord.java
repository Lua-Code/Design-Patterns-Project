package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import state.FailedNotificationState;
import state.NotificationState;
import state.PendingNotificationState;
import state.SentNotificationState;

public class NotificationRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private String method;
    private String recipient;
    private String message;
    private NotificationState state;
    private String dateTime;

    public NotificationRecord(
            String method,
            String recipient,
            String message,
            String status) {

        this.method = method;
        this.recipient = recipient;
        this.message = message;
        this.state = stateFromStatus(status);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }
    public NotificationRecord(
            String method,
            String recipient,
            String message,
            String status,
            String dateTime) {

        this.method = method;
        this.recipient = recipient;
        this.message = message;
        this.state = stateFromStatus(status);
        this.dateTime = dateTime;
    }

    public String getMethod() {
        return method;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return state.getStatus();
    }

    public void markSent() { state = state.markSent(); }

    public void markFailed() { state = state.markFailed(); }

    private NotificationState stateFromStatus(String status) {
        if ("Pending".equalsIgnoreCase(status)) return new PendingNotificationState();
        if ("Failed".equalsIgnoreCase(status)) return new FailedNotificationState();
        // Older records used "Simulated"; treat those as completed sends.
        return new SentNotificationState();
    }

    public String getDateTime() {
        return dateTime;
    }

    public void DisplayInfo(){
        System.out.println("Method: "+method);
        System.out.println("Recipient: "+recipient);
        System.out.println("Message: "+message);
        System.out.println("Date and Time: "+dateTime);
    }
}
