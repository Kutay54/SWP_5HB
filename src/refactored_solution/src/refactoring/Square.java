package refactoring;

/**
 * Repräsentiert ein Quadrat.
 * <p>
 * Ein Quadrat ist fachlich ein Spezialfall eines Rechtecks. Deshalb erbt die
 * Klasse von {@link Rectangle}, statt die Flaechen- und Umfangslogik erneut zu
 * duplizieren.
 */
public class Square extends Rectangle {

    /**
     * Erzeugt ein Quadrat.
     *
     * @param id eindeutige ID des Quadrats
     * @param filled gibt an, ob das Quadrat gefuellt ist
     * @param color Farbe des Quadrats
     * @param side Seitenlaenge; muss groesser als 0 sein
     * @throws IdException wenn die ID ungueltig ist
     */
    public Square(int id, boolean filled, String color, double side) throws IdException {
        super(id, filled, color, side, side);
    }

    /**
     * Leitet die Seitenlaenge aus der Rechteckbasis ab.
     *
     * @return Seitenlaenge des Quadrats
     */
    public double getSide() {
        return getWidth();
    }
}
