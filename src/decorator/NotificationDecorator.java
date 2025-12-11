package decorator;

public abstract class NotificationDecorator implements Notification{

	private Notification wrappedNotification;
	
	
	public NotificationDecorator(Notification wrappedNotification) {
		this.wrappedNotification = wrappedNotification;
	}


	@Override
	public void notifyUser(String message) {
		// TODO Auto-generated method stub
		wrappedNotification.notifyUser(message);
	}

}
