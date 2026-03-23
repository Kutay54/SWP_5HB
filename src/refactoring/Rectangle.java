package refactoring;

public class Rectangle extends Geometry {

	
	private final double width;
	private final double height;


	public Rectangle(int id, boolean isFilled, String color, double width, double height) {
		super(id, isFilled, color);
		this.width = width;
		this.height = height;
	}

	@Override
	public double calculateArea() {
		return width * height;
	}

	@Override
	public double getPerimeter() {
		return 2 * (width + height);
	}

}
