package genericTypebounds;

public class GenericTypeboundsTest {

	
public static void main(String[] args) {
		
	
	//Aufgabe 1
		SortableBox<Integer> sb1 = new SortableBox<Integer>(2);
		SortableBox<Integer> sb2 = new SortableBox<Integer>(8);
		System.out.println(sb1.compateToOtherBox(sb2));
		
		SortableBox<String> sb3 = new SortableBox<String>("Kutay");
		SortableBox<String> sb4 = new SortableBox<String>("Tuzcu");
		
		System.out.println(sb3.compateToOtherBox(sb4));
	



	//Aufgabe 2



	//Aufgabe 3
		AnimalCage<Cat> Momo = new AnimalCage<Cat>(new Cat());
		AnimalCage<Dog> Mere = new AnimalCage<Dog>(new Dog());

			Momo.makeNoise();
			Mere.makeNoise();

			
	//Aufgabe 4
		ListBox<Double> doubleBox = new ListBox<>();
		doubleBox.addElement(10.0);
		doubleBox.addElement(6.0);
		doubleBox.addElement(3.0);
		
		System.out.println(doubleBox.sumElement());
		ListBox<Integer> intBox = new ListBox<>();
		intBox.addElement(10);
		intBox.addElement(6);
		intBox.addElement(3);
		
		System.out.println(intBox.sumElement());
		
}	
}
