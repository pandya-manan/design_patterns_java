package abstract_factory;

public class AdminSMSNotification implements SMSNotification {

	@Override
	public void notifyUser() {
		System.out.println("Sending admin sms notification");
	}

}
