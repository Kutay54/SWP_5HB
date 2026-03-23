package innereKlassen;

public class Calculator {

	
	public class Addition {
		public static int add(int a, int b) {
			return a + b;
		}
	}
	
	public static class Multiple {
		public static int add(int a, int b) {
			return a * b;
		}
	}
	
	public static void main(String[] args) {
		
		int result = Addition.add(10000,353783);
		System.out.println("Ergebnis Addition: " + result);
		
		int resultm = Multiple.add(6, 7);
		System.out.println("Ergebnis Mulitplikation: " + resultm);
		
	}

}
