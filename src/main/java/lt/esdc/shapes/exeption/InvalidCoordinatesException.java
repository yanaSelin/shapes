package lt.esdc.shapes.exeption;

/**
 * Exception thrown when coordinates are invalid.
 */
public class InvalidCoordinatesException extends RuntimeException {

  /**
   * Constructs a new InvalidCoordinatesException with the specified detail message and cause.
   *
   * @param message the detail message
   * @param cause   the cause of the exception
   */
  public InvalidCoordinatesException(String message, Throwable cause) {
    super(message, cause);
  }
}