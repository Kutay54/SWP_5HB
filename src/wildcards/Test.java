package wildcards;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
		
		//Aufgabe 1
			Box<Integer> b1 = new Box<Integer>(54);
			Box<Integer> b2 = new Box<Integer>(54);
	
			Box<Integer> b3 = new Box<Integer>(31);
			Box<Integer> b4 = new Box<Integer>(67);
	
			System.out.println(Box.compareBoxes(b1, b2));
			System.out.println(Box.compareBoxes(b3, b4));
			
			
			
		//Aufgabe 2
			Container<Integer> c1 = new Container<Integer>();
			c1.addElement(31);
			c1.addElement(54);
			
			System.out.println(Container.sumItems(c1));
			
			
			
		//Aufgabe 3
			Handler<Integer> h1 = new Handler<Integer>(41);
			List<Number> n1 = new ArrayList<Number>();
			
			h1.addItems(n1);
	
			System.out.println(n1);
			
			
		//Aufgabe 4
			PairBox<Integer, String> p1 = new PairBox<Integer, String>(54, "Tuzcu");
			PairBox<Integer, String> p2 = new PairBox<Integer, String>(2, "Kutay");
			
			PairBox<String, Integer> p3 = new PairBox<String, Integer>("Kutay", 3);
			PairBox<String, Integer> p4 = new PairBox<String, Integer> ("Kutay", 2);
			
			System.out.println(p1.compareFirst(p2));
			System.out.println(p3.compareFirst(p4));
			
			
			
	}
}
	

