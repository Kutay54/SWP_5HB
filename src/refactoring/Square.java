package refactoring;


public class Square extends Rectangle {

    /**
     * Erzeugt ein Quadrat.
     */
    public Square(int id, boolean filled, String color, double side) throws IdException {
        super(id, filled, color, side, side);
    }

    /**
     * Leitet die Seitenlänge aus der Rechteckbasis ab.
     *
     */
    public double getSide() {
        return getWidth();
    }
}
