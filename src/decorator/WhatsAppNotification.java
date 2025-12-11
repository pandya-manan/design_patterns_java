package decorator;

public class WhatsAppNotification implements Notification{

	@Override
	public void notifyUser(String message) {
		System.out.println("Send Whatsapp Notification: "+message);
		
	}

}
