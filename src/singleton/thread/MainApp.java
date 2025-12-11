package singleton.thread;

public class MainApp {

	public static void main(String[] args) {
		DemoLogger loggerApp=DemoLogger.getInstance();
		
		loggerApp.log("Hello Manan");
		
		DemoLogger loggerApp1=DemoLogger.getInstance();
		
		loggerApp1.log("Hello Nikhil");
		
		if(loggerApp1==loggerApp)
		{
			System.out.println("Shared singleton instance");
		}
	}

}
