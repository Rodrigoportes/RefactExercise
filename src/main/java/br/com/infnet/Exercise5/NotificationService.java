package br.com.infnet.Exercise5;
import java.util.HashMap;
import java.util.Map;

public class NotificationService {

    private final Map<String, NotificationChannel> channels = new HashMap<>();

    public NotificationService() {
        channels.put("EMAIL", new EmailNotification());
        channels.put("SMS", new SmsNotification());
        channels.put("PUSH", new PushNotification());
    }

    public void notifyUser(String channel, String message) {
        NotificationChannel notificationChannel = channels.get(channel);

        if (notificationChannel == null) {
            throw new IllegalArgumentException("Unknown channel: " + channel);
        }

        notificationChannel.send(message);
    }
}

