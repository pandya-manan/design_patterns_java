package chain;

public class AuthFilter implements Filter {
	
	private Filter nextFilter;

	@Override
	public void setNext(Filter filter) {
		this.nextFilter=filter;

	}

	@Override
	public void apply(Request request) {
		System.out.println("AuthFilter: checking authentication for: "+request.getPayload());
		if(authenticate(request))
		{
			request.setAuthenticated(true);
			System.out.println("Authentication successful!!");
		}
		else
		{
			System.out.println("AuthFilter: authentication failed. Stopping further process here");
		}
		if(nextFilter!=null)
		{
			nextFilter.apply(request);
		}

	}
	
	private boolean authenticate(Request request)
	{
		String payload=request.getPayload();
		boolean isAuthenticated=payload.contains("auth");
		return isAuthenticated;
	}

}
