package refactoring;

/**
 * Repräsentiert ein Rechteck.
 * <p>
 * Breite und Hoehe werden in der Rechteckklasse gehalten, statt sie halb in der
 * Basisklasse und halb in Unterklassen zu verteilen. Dadurch bleibt das Modell
 * fachlich klar.
 */
public class Rectangle extends Geometry {

    private final double width;
    private final double height;

    /**
     * Erzeugt ein Rechteck.
     *
     * @param id eindeutige ID des Rechtecks
     * @param filled gibt an, ob das Rechteck gefuellt ist
     * @param color Farbe des Rechtecks
     * @param width Breite; muss groesser als 0 sein
     * @param height Hoehe; muss groesser als 0 sein
     * @throws IdException wenn die ID ungueltig ist
     * @throws IllegalArgumentException wenn Breite oder Hoehe ungueltig sind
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
     * Gibt die Breite des Rechtecks zurueck.
     *
     * @return Breite des Rechtecks
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gibt die Hoehe des Rechtecks zurueck.
     *
     * @return Hoehe des Rechtecks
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
