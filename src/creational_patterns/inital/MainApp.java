package creational_patterns.inital;

public class MainApp {

	public static void main(String[] args) {
		NotificationService notificationService=new NotificationService();
		notificationService.sendNotification("sms");
		notificationService.sendNotification("whatsapp");
		notificationService.sendNotification("mail");
		notificationService.sendNotification("instagram");
	}

}
