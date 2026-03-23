package innereKlassen;

public class Mathematics {

	public static class Factorial {
		public static int berechne(int n) {
			int result = 1;
			for (int i = 1; i <= n; i++) {
				result *= i;
			}
			return result;
		}
	}
	
	
	public static void main(String[] args) {
		
		System.out.println("Fakultät von 5 ist: " + Factorial.berechne(5));
		System.out.println("Fakultät von 10 ist: " + Factorial.berechne(10));
	}
	
}
