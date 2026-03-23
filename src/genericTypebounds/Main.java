package genericTypebounds;

public class Main {

	public static void main(String[] args) {
		
		AnimalCage<Cat> Momo = new AnimalCage<Cat>(new Cat());
		AnimalCage<Dog> Mere = new AnimalCage<Dog>(new Dog());

		Momo.makeNoise();
		Mere.makeNoise();
		
	}

	
	
}
