package refactoring;

import java.util.Objects;

public abstract class Geometry implements Comparable<Geometry> {

    private final int id;
    private boolean filled;
    private String color;

  
    protected Geometry(int id, boolean filled, String color) throws IdException {
        if (id <= 0) {
            throw new IdException("Id must be greater than zero.");
        }
        this.id = id;
        this.filled = filled;
        setColor(color);
    }

    /**
     * Berechnet den Flächeninhalt.
     *
     */
    public abstract double calculateArea();

    /**
     * Berechnet den Umfang.
     *
     */
    public abstract double getPerimeter();

    /**
     * Vergleicht Formen anhand ihres Flächeninhalts.
     * 
     */
    @Override
    public int compareTo(Geometry other) {
        return Double.compare(calculateArea(), other.calculateArea());
    }

    /**
     * Gibt die eindeutige ID der Form zurück.
     *
     */
    public int getId() {
        return id;
    }

    /**
     * Liefert den aktuellen Füllstatus.
     *
     */
    public boolean isFilled() {
        return filled;
    }

    /**
     * Ändert den Füllstatus.
     *
     */
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    /**
     * Gibt die aktuell gesetzte Farbe zurück.
     *
     */
    public String getColor() {
        return color;
    }

    /**
     * Setzt die Farbe der Form.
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
