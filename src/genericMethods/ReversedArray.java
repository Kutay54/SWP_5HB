package genericMethods;
 
import java.util.Arrays;
 
public class ReversedArray {
 
	public static <T> T[] reverseArray(T[] array) {
	    T[] r = (T[]) new Object[array.length]; 
	    for (int i = 0; i < array.length; i++) {
	        r[i] = array[array.length - 1 - i]; 
	    }
	    return r;
	}
 
    public static void main(String[] args) {
        Integer[] intArray = {1, 2, 3, 4, 5, 6 ,7, 8, 9, 10};
        String[] stringArray = {"A", "B", "C", "D", "E"};
 
        System.out.println(Arrays.toString(reverseArray(intArray)));   
        System.out.println(Arrays.toString(reverseArray(stringArray)));
    }
}
 