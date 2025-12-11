package creational_patterns.factory;

public class MainApp {

	public static void main(String[] args) {
		Notification emailNotification=NotificationFactory.createNotification("email");
		Notification whatsappNotification=NotificationFactory.createNotification("whatsapp");
		Notification smsNotification=NotificationFactory.createNotification("sms");
		
		emailNotification.notifyUser();
		whatsappNotification.notifyUser();
		smsNotification.notifyUser();

	}

}
