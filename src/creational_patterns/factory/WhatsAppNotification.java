package creational_patterns.factory;

public class WhatsAppNotification implements Notification{

	@Override
	public void notifyUser() {
		System.out.println("Send Whatsapp Notification");
		
	}

}
