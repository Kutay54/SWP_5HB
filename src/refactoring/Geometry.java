package refactoring;

public abstract class Geometry implements Comparable<Geometry> {

	
	private int id;
	private boolean isFilled;
	private String color;
	
	

	public Geometry(int id, boolean isFilled, String color) {
		super();
		this.id = id;
		this.isFilled = isFilled;
		this.color = color;
	}


	public int getId() {
		return id;
	}
	
	
	public boolean isFilled() {
		return isFilled;
	}


	public void setFilled(boolean isFilled) {
		this.isFilled = isFilled;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public abstract double calculateArea();
	
	public abstract double getPerimeter();
	
	
	@Override
	public int compareTo(Geometry c) {
		if (this.calculateArea() > c.calculateArea())
			return 1;
		else if (this.calculateArea() < c.calculateArea())
			return -1;
		else
			return 0;
	}



}
