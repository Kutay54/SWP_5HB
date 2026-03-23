package refactoring;

public class Square extends Geometry {
	private double length;


	public Square(int id, boolean isFilled, String color, double length) {
		super(id, isFilled, color);
		this.length = length;
	}

	@Override
	public double calculateArea() {
		return length * length;
	}

	@Override
	public double getPerimeter() {
		return 4 * length;
	}

}
