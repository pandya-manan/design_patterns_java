package decorator;

public class NotificationFactory {
    
    public static Notification createNotification(String type) {
        if (type == null || type.isEmpty()) {
            return null;
        }
        
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification();
            case "sms" -> new SMSNotification();
            case "whatsapp" -> new WhatsAppNotification();
            default -> throw new IllegalArgumentException("Please enter a valid type: email, sms, or whatsapp");
        };
    }
}