package generics; 

public class Pairr<T, U>{
	
	private final T first;
	private final U second;
	
	
	
	public Pairr(final T first,final U second) {
		super();
		this.first = first;
		this.second = second;
	}

	public T getFirst() {
		return first;
	}

	public U getSecond() {
		return second;
	}
	

	public Pairr<U, T> swap() {
		return new Pairr<>(second, first);
	}

}
