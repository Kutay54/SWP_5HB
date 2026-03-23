package generics;

public class PairrTest {

	public static void main(String[] args) {
		
		final Pairr<Integer, String> ps = new Pairr<Integer, String>(100, "Kutay");
		System.out.println(ps.getFirst() + " " + ps.getSecond());
	
	
		Pairr<String, Integer> swap = ps.swap();
		System.out.println(swap.getFirst() + " " + swap.getSecond());
		
		
	}
}
