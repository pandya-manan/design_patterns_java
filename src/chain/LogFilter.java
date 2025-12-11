package chain;

public class LogFilter implements Filter{

	private Filter nextFilter;
	@Override
	public void setNext(Filter filter) {
		// TODO Auto-generated method stub
		nextFilter=filter;
	}

	@Override
	public void apply(Request request) {
		// TODO Auto-generated method stub
		System.out.println("LogFilter: logging request "+request.getPayload());
		request.setLogged(true);
		if(nextFilter!=null)
		{
			nextFilter.apply(request);
		}
	}
	
	

}
