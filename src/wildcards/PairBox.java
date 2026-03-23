package wildcards;

public class PairBox<T extends Comparable<T>, U> {

	private T first;
	private U second;
	
	
	
	public T getFirst() {
		return first;
	}
	public void setFirst(T first) {
		this.first = first;
	}
	public U getSecond() {
		return second;
	}
	public void setSecond(U second) {
		this.second = second;
	}
	public PairBox(T first, U second) {
		super();
		this.first = first;
		this.second = second;
	} 
	
	public int compareFirst (PairBox<T, ?> compare) {
		return this.first.compareTo(compare.getFirst());
	}

	
}
