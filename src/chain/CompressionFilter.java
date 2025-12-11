package chain;

public class CompressionFilter implements Filter{

	private Filter nextFilter;
	@Override
	public void setNext(Filter filter) {
		// TODO Auto-generated method stub
		nextFilter=filter;
	}

	@Override
	public void apply(Request request) {
		// TODO Auto-generated method stub
		System.out.println("CompressionFilter: compressing payload "+request.getPayload());
		request.setCompressed(true);
		if(nextFilter!=null)
		{
			nextFilter.apply(request);
		}
	}
	
	

}
