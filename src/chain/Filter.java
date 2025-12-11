package chain;

public interface Filter {

	void setNext(Filter filter);
	void apply(Request request);
	
	
}
