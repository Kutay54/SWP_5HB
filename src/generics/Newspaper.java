package generics;

public class Newspaper {

	private final String title;

	public String getTitle() {
		return title;
	}

	
	
	public Newspaper(String title) {
		super();
		this.title = title;
	}



	@Override
	public String toString() {
		return "Newspaper: " + title;
	}
	
	
	
}
