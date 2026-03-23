package generics;

public class Video {

	
	private final String title;

	public String getTitle() {
		return title;
	}

	
	
	public Video(String title) {
		super();
		this.title = title;
	}



	@Override
	public String toString() {
		return "Video: " + title;
	}
	
	
}
