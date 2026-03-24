package refactoring;


public final class DrawIt {

    private DrawIt() {
    }

    /**
     * Startet das Programm.
     *
     */
    public static void main(String[] args) {
        try {
            Geometry filledGreyRect = new Rectangle(1, true, "grey", 2, 6);
            Geometry unfilledBlueRect = new Rectangle(2, false, "blue", 8, 9);
            Geometry filledGreyCircle = new Circle(3, true, "grey", 7);
            Geometry unfilledRedCircle = new Circle(4, false, "red", 3);
            GeometryCollection<Geometry> construction = new GeometryCollection<>();

            construction.add(filledGreyRect);
            construction.add(unfilledBlueRect);
            construction.add(filledGreyCircle);
            construction.add(unfilledRedCircle);

            System.out.println("The area of the object is: " + construction.getById(3).calculateArea());
            System.out.println(construction.contains(unfilledRedCircle));

            construction.remove(unfilledRedCircle);
            System.out.println(construction.contains(unfilledRedCircle));
            System.out.println(construction.size());

            System.out.println(construction.getById(3).calculateArea());
        } catch (IdException | InvalidAccessException | IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
