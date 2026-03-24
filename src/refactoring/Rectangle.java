package refactoring;


public class Rectangle extends Geometry {

    private final double width;
    private final double height;

    /**
     * Erzeugt ein Rechteck.
     *
     */
    public Rectangle(int id, boolean filled, String color, double width, double height) throws IdException {
        super(id, filled, color);
        validateDimension(width, "Width");
        validateDimension(height, "Height");
        this.width = width;
        this.height = height;
    }

    private static void validateDimension(double value, String name) {
        if (value <= 0) {
            throw new IllegalArgumentException(name + " must be greater than zero.");
        }
    }

    /**
     * Gibt die Breite des Rechtecks zurück.
     *
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gibt die Höhe des Rechtecks zurück.
     *
     */
    public double getHeight() {
        return height;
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
