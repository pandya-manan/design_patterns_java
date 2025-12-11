package abstract_factory;

public class MainApp {

	public static void main(String[] args) {
		NotificationFactory factory;
		EmailNotification emailNotification;
		SMSNotification smsNotification;
		
		//set up the user related components
		factory=new UserNotificationFactory();
		emailNotification=factory.createEmailNotification();
		smsNotification=factory.createSMSNotification();
		
		emailNotification.notifyUser();
		smsNotification.notifyUser();
		
		factory=new AdminNotificationFactory();
		emailNotification=factory.createEmailNotification();
		smsNotification=factory.createSMSNotification();
		
		emailNotification.notifyUser();
		smsNotification.notifyUser();
	}

}
