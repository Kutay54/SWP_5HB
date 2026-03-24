package refactoring;

/**
 * Signalisiert ungueltige oder doppelt verwendete IDs.
 */
public class IdException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Erzeugt die Exception mit einer fachlichen Fehlermeldung.
     *
     * @param message fachliche Fehlermeldung
     */
    public IdException(String message) {
        super(message);
    }
}
