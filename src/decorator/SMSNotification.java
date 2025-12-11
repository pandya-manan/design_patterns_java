package decorator;

public class SMSNotification implements Notification{
	
	@Override
	public void notifyUser(String message) {
		System.out.println("Send SMS: "+message);
		
	}

}
