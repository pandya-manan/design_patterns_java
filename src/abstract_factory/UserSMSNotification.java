package abstract_factory;

public class UserSMSNotification implements SMSNotification{

	@Override
	public void notifyUser() {
		System.out.println("Sending user sms notification");
		
	}

}
