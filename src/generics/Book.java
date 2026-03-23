package generics;

public class Book {

	private final String title;

	public String getTitle() {
		return title;
	}

	
	
	public Book(String title) {
		super();
		this.title = title;
	}



	@Override
	public String toString() {
		return "Book: " + title;
	}
	
	
}
