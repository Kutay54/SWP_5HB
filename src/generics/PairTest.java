package generics;

public class PairTest {

	public static void main(String[] args) {
		
		Integer i1 = 6;
		Integer i2 = 7;

		Pair iPair = new Pair(i1, i2);
	
	
		Double d1 = 67.41;
		Double d2 = 41.67;
		
		Pair dPair = new Pair(d1, d2);
		
		Car c1 = new Car("Porsche", 911);
		Car c2 = new Car("Seat Leon", 500);
		
		
		Pair cPair = new Pair(c1,c2);
		System.out.println(cPair.getFirst());

		Car c3 = (Car) cPair.getSecond();
		System.out.println(c3);
	
		Pair icPair = new Pair(i1,c2);
		
	}

}
