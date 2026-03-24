package refactoring;

/**
 * Repräsentiert einen Kreis.
 * <p>
 * Der Radius wird validiert, damit keine mathematisch ungueltigen Objekte
 * erzeugt werden. Im Ausgangscode wurden negative Werte lediglich ausgegeben,
 * aber trotzdem gespeichert.
 */
public class Circle extends Geometry {

    private double radius;

    /**
     * Erzeugt einen Kreis.
     *
     * @param id eindeutige ID des Kreises
     * @param filled gibt an, ob der Kreis gefuellt ist
     * @param color Farbe des Kreises
     * @param radius Radius des Kreises; muss groesser als 0 sein
     * @throws IdException wenn die ID ungueltig ist
     * @throws IllegalArgumentException wenn der Radius ungueltig ist
     */
    public Circle(int id, boolean filled, String color, double radius) throws IdException {
        super(id, filled, color);
        setRadius(radius);
    }

    /**
     * Liefert den aktuell gesetzten Radius.
     *
     * @return Radius des Kreises
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Setzt den Radius.
     *
     * @param radius neuer Radius; muss groesser als 0 sein
     * @throws IllegalArgumentException wenn der Radius ungueltig ist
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
     * @return Durchmesser des Kreises
     */
    public double getDiameter() {
        return 2 * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
