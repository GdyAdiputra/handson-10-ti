package good;

public interface NotificationSender {
    void send(String recipient, String message);
    String getType();
}
