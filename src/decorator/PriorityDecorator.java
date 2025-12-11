package decorator;

/*
 * Decorator that marks a notification as high priority
 */
public class PriorityDecorator extends NotificationDecorator{

	public PriorityDecorator(Notification wrappedNotification) {
		super(wrappedNotification);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void notifyUser(String message)
	{
		System.out.println("Priority: "+message);
	}

}
