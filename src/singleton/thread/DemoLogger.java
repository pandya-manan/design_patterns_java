package singleton.thread;

public class DemoLogger {
	
		//static variable to hold the single instance
		private static DemoLogger instance;
		
		//private constructor to prevent external instantiation
		private DemoLogger()
		{
			System.out.println("Logger is initialised");
		}
		
		//public method to return the single instance with lazy initialization
		public synchronized static DemoLogger getInstance()
		{
			
			if(instance==null)
			{
				instance=new DemoLogger();
			}
			return instance;
		}
		
		//simple log method
		public void log(String message)
		{
			System.out.println("LOG: "+message);
		}

}
