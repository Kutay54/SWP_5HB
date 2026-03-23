package innereKlassen;

public class StaticMembers {

	public static String name = "Stadtbibliothek";
	
	public static class Book {
		public void showLibrary() {
			System.out.println("Bibliothek: " + StaticMembers.name);
		}
	}
	
	
	
	public static void main(String[] args) {
		
	 Book b1 = new Book();
	 b1.showLibrary();
		
	}

}
