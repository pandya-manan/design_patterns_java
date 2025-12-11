package chain;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Filter authFilter=new AuthFilter();
		Filter logFilter=new LogFilter();
		Filter compressionFilter=new CompressionFilter();
		authFilter.setNext(logFilter);
		logFilter.setNext(compressionFilter);
		Request request=new Request("auth-user-payload-1");
		System.out.println("......Processing the request.............");
		authFilter.apply(request);
		System.out.println("Final status: "+request);
	}

}
