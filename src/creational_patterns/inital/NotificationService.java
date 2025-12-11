package creational_patterns.inital;

public class NotificationService {

	//initial implementation
	
	public void sendNotification(String type)
	{
		if(type.equalsIgnoreCase("mail"))
		{
			EmailNotification emailNotification=new EmailNotification();
			emailNotification.send();
		}
		else if(type.equalsIgnoreCase("sms"))
		{
			SMSNotification smsNotification=new SMSNotification();
			smsNotification.send();
		}
		else if(type.equalsIgnoreCase("whatsapp"))
		{
			WhatsAppNotification whatsappNotification=new WhatsAppNotification();
			whatsappNotification.sendWhatsappNotification();
		}
		else
		{
			System.out.println("Enter the valid type");
		}
	}
}
