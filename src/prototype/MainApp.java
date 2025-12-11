package prototype;

public class MainApp {

	public static void main(String[] args) throws CloneNotSupportedException {
		EmailTemplate baseTemplate=new EmailTemplate("Test Prototype design pattern","This is to test the prototype design pattern","This is your monthly update");
		System.out.println("Base Template: "+baseTemplate.toString());

		System.out.println();
		
		EmailTemplate groupEmail=(EmailTemplate)baseTemplate.clone();
		
		groupEmail.setSubject("Test Prototype design pattern for groups");
		
		System.out.println("Sending group email");
		groupEmail.sendEmail("202412110@dau.ac.in");
		System.out.println();
		EmailTemplate individualEmail=(EmailTemplate)baseTemplate.clone();
		
		individualEmail.setSubject("Test prototype design pattern for individuals");
		
		System.out.println("Sending individual email");
		individualEmail.sendEmail("202412120@dau.ac.in");
		
		
	}

}
