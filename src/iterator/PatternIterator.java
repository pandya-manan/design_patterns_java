package iterator;

/*
 * Defines standard operations to traverse a collection
 */
public interface PatternIterator<T> {
	
	boolean hasNext();
	
	T next();
	
}
