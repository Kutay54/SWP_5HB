package innereKlassen;

public class Calculation {
	
	
	public static void calculateAverage(int[] numbers) {
		
		class durchschnittsBerechner {
			int sum = 0;
				int averageCalc() {
				for(int i = 0; i < numbers.length; i++) {
					sum += numbers[i];
					
				}	
				return sum/numbers.length;
			}
		}
			durchschnittsBerechner db = new durchschnittsBerechner();
			System.out.println("Average " + db.averageCalc());
	}
	
	
	public static void main(String[] args) {
		
		int[]numbers = {1, 2, 3 ,4, 5, 6, 7, 8, 9};
		calculateAverage(numbers);
	
	}

}
