package innereKlassen;

public class Person {

	private String name;
	
	

	public Person(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public class Details{
		public void showName() {
			 System.out.println(Person.this.name);
		}
	}


	public static void main(String[] args) {
		Person p = new Person("Kutay");
		Details d = p.new Details();
		d.showName();
		

	}

}
