package singleton.eager;

public class DemoLogger {
	
	//static variable to hold the single instance
		private static DemoLogger instance=new DemoLogger();
		
		//private constructor to prevent external instantiation
		private DemoLogger()
		{
			System.out.println("Logger is initialised");
		}
		
		//public method to return the single instance with lazy initialization
		public static DemoLogger getInstance()
		{
			
			return instance;
		}
		
		//simple log method
		public void log(String message)
		{
			System.out.println("LOG: "+message);
		}

}
