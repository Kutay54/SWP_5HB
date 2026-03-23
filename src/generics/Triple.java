package generics;

public class Triple<T, U, V> {

	private final T first;
	private final U second;
	private final V third;
	
	
	public T getFirst() {
		return first;
	}
	

	public U getSecond() {
		return second;
	}
	
	
	public V getThird() {
		return third;
	}
	
	
	
	public Triple(final T first, final U second, final V third) {
		super();
		this.first = first;
		this.second = second;
		this.third = third;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Triple first=" + first + ", second=" + second + ", third=" + third;
	}


	public static void main(String[] args) {
		
		final Triple<Integer, String, Double> isd = new Triple<Integer, String, Double>(31, "Kutay", 67.41);
		System.out.println(isd.toString());
		
	}
		
	
	
}
