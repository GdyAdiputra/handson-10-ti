package good;

public class SmsSender {

    public void send(String recipient, String message) {
        System.out.println("[SmsSender] Sending SMS to: " + recipient);
        System.out.println("[SmsSender] Content: " + message);
    }
}
