package refactoring;

/**
 * Signalisiert den Zugriff auf ein nicht vorhandenes Element.
 */
public class InvalidAccessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Erzeugt die Exception mit einer fachlichen Fehlermeldung.
     *
     * @param message fachliche Fehlermeldung
     */
    public InvalidAccessException(String message) {
        super(message);
    }
}
