package innereKlassen;

public class University {

	
	
	public class Student{
		public void showData(String name, int Matrikelnummer) {
			System.out.println(name + " " + Matrikelnummer);
		}
	}
	
	
	public static void main(String[] args) {
		University u = new University();
		Student s = u.new Student();
		s.showData("Kutay", 54);
		
	}
	
}
