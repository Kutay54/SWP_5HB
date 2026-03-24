package refactoring;

/**
 * Einstiegspunkt zum Testen der refactorten Klassen.
 * <p>
 * Die Main-Methode zeigt das Zusammenspiel der Formen mit der Sammlung und
 * demonstriert auch das Fehlerverhalten beim Zugriff auf entfernte Elemente.
 */
public final class DrawIt {

    private DrawIt() {
        // Utility-Klasse, keine Instanzen vorgesehen.
    }

    /**
     * Startet das Demo-Programm.
     *
     * @param args Kommandozeilenargumente
     */
    public static void main(String[] args) {
        try {
            Geometry filledGreyRect = new Rectangle(1, true, "grey", 2, 6);
            Geometry unfilledBlueRect = new Rectangle(2, false, "blue", 8, 9);
            Geometry filledGreyCircle = new Circle(3, true, "grey", 3);
            Geometry unfilledRedCircle = new Circle(4, false, "red", 3);
            GeometryCollection<Geometry> construction = new GeometryCollection<>();

            construction.add(filledGreyRect);
            construction.add(unfilledBlueRect);
            construction.add(filledGreyCircle);
            construction.add(unfilledRedCircle);

            System.out.println("The area of the object is: " + construction.getById(4).calculateArea());
            System.out.println(construction.contains(unfilledRedCircle));

            construction.remove(unfilledRedCircle);
            System.out.println(construction.contains(unfilledRedCircle));
            System.out.println(construction.size());

            System.out.println(construction.getById(4).calculateArea());
        } catch (IdException | InvalidAccessException | IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
