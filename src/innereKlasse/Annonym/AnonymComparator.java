package innereKlasse.Annonym;

import java.util.Arrays;
import java.util.Comparator;

public class AnonymComparator {

	public static void main(String[] args) {
		String[] words = {"Java","Programming", "HTL", "Code"};
		
		//Sortieren mit anonymer Klasse
		Arrays.sort(words, new Comparator<String> () {  //I: Array (fürs Sortieren II: Vergleichsmethode
			public int compare(String s1, String s2) {
				return Integer.compare(s1.length(),s2.length());//compare: anonyme Klasse implementiert interface
																// + erstellt automatisch das Objekt
			}
		
		});
		
		
		//Ausgabe der Arrays
		System.out.println(Arrays.toString(words));
		
	}
	
	
}
