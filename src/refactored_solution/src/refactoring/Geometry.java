package refactoring;

import java.util.Objects;

/**
 * Abstrakte Basisklasse fuer alle geometrischen Objekte.
 * <p>
 * Diese Klasse kapselt die gemeinsamen Attribute {@code id}, {@code filled}
 * und {@code color}. Im urspruenglichen Code waren diese Informationen teils in
 * Unterklassen doppelt vorhanden. Das fuehrte zu Redundanz und fehleranfaelligen
 * Konstruktoren. Durch die Zentralisierung bleibt der Zustand konsistent.
 */
public abstract class Geometry implements Comparable<Geometry> {

    private final int id;
    private boolean filled;
    private String color;

    /**
     * Erzeugt eine neue geometrische Form.
     *
     * @param id eindeutige fachliche ID der Form; muss groesser als 0 sein
     * @param filled gibt an, ob die Form gefuellt ist
     * @param color Farbbezeichnung der Form; darf nicht leer sein
     * @throws IdException wenn die ID ungueltig ist
     * @throws IllegalArgumentException wenn die Farbe leer ist
     */
    protected Geometry(int id, boolean filled, String color) throws IdException {
        if (id <= 0) {
            throw new IdException("Id must be greater than zero.");
        }
        this.id = id;
        this.filled = filled;
        setColor(color);
    }

    /**
     * Berechnet den Flaecheninhalt.
     *
     * @return Flaecheninhalt der Form
     */
    public abstract double calculateArea();

    /**
     * Berechnet den Umfang.
     *
     * @return Umfang der Form
     */
    public abstract double getPerimeter();

    /**
     * Vergleicht Formen anhand ihres Flaecheninhalts.
     * <p>
     * Die Methode nutzt bewusst {@link Double#compare(double, double)}, um einen
     * klaren und robusten Vergleich zu erhalten.
     */
    @Override
    public int compareTo(Geometry other) {
        return Double.compare(calculateArea(), other.calculateArea());
    }

    /**
     * Gibt die eindeutige ID der Form zurueck.
     *
     * @return eindeutige ID der Form
     */
    public int getId() {
        return id;
    }

    /**
     * Liefert den aktuellen Fuellstatus.
     *
     * @return {@code true}, wenn die Form gefuellt ist
     */
    public boolean isFilled() {
        return filled;
    }

    /**
     * Aendert den Fuellstatus.
     *
     * @param filled neuer Fuellstatus
     */
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    /**
     * Gibt die aktuell gesetzte Farbe zurueck.
     *
     * @return Farbbezeichnung der Form
     */
    public String getColor() {
        return color;
    }

    /**
     * Setzt die Farbe der Form.
     * <p>
     * Leere oder {@code null}-Werte werden aktiv abgefangen, damit der Zustand
     * der Objekte gueltig bleibt.
     *
     * @param color neue Farbbezeichnung
     * @throws IllegalArgumentException wenn die Farbe leer ist
     */
    public void setColor(String color) {
        String normalizedColor = Objects.requireNonNull(color, "Color must not be null.").trim();
        if (normalizedColor.isEmpty()) {
            throw new IllegalArgumentException("Color must not be blank.");
        }
        this.color = normalizedColor;
    }

    @Override
    public String toString() {
        return "%s{id=%d, filled=%s, color='%s'}".formatted(
                getClass().getSimpleName(), id, filled, color);
    }
}
