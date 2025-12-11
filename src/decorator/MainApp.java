package decorator;

public class MainApp {

	public static void main(String[] args) {
		Notification emailNotification=NotificationFactory.createNotification("email");
		Notification priorityEmail=new PriorityDecorator(emailNotification);
		Notification whatsappNotification=NotificationFactory.createNotification("whatsapp");
		Notification smsNotification=NotificationFactory.createNotification("sms");
		
		priorityEmail.notifyUser("Hello this is a priority test email");
		emailNotification.notifyUser("Hello this is a test email");
		whatsappNotification.notifyUser("Hello this is test whatsapp notification");
		smsNotification.notifyUser("Hello this is test sms notification");

	}

}
