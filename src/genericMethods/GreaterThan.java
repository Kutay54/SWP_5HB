package genericMethods;

public class GreaterThan {

	
	public static <T extends Comparable<T>> int countGreaterThan (T[] array, T number) {
		int count = 0;
		for(int i = 0; i < array.length; i++) {
			if(array[i].compareTo(number) > 0)
				count++;
		}
		return count;
	}
	
	public static void main(String[] args) {
		Integer[] numbers = {1, 3, 5, 7, 9};
		System.out.println(countGreaterThan(numbers, 4));

	}

}
