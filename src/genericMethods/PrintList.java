package genericMethods;

import java.util.Arrays;
import java.util.List;

public class PrintList {

	
	public static void printList (List<?> List) {
		for(Object element : List) {
			System.out.println(element + " ");
		}
	}
	
	public static void main(String[] args) {
		List<String> stringList = Arrays.asList("One", "Two", "Three");
		List<Integer> intList = Arrays.asList(1, 2, 3);
		
		printList(stringList);
		printList(intList);
	}
}
