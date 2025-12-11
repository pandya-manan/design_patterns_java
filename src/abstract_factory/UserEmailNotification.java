package abstract_factory;

public class UserEmailNotification implements EmailNotification{

	@Override
	public void notifyUser() {
		System.out.println("Sending user email notification");
		
	}

}
