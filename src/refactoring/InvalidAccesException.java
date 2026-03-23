package refactoring;

class InvalidAccessException extends Exception {
	private static final long serialVersionUID = 1L;

	public InvalidAccessException(String message) {
		super(message);
	}
}
