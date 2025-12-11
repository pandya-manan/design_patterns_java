package creational_patterns.factory;

public class SMSNotification implements Notification{
	
	@Override
	public void notifyUser() {
		System.out.println("Send SMS");
		
	}

}
