package refactoring;

public class Circle extends Geometry {

    private double radius;

   
    public Circle(int id, boolean filled, String color, double radius) throws IdException {
        super(id, filled, color);
        setRadius(radius);
    }

    /**
     * Liefert den aktuell gesetzten Radius.
     *
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Setzt den Radius.
     *
     */
    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than zero.");
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    /**
     * Berechnet den Durchmesser aus dem aktuellen Radius.
     *
     */
    public double getDiameter() {
        return 2 * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
