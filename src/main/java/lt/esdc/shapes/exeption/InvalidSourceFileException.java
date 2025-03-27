package lt.esdc.shapes.exeption;

/**
 * Exception thrown when there is an issue with the source file.
 */
public class InvalidSourceFileException extends RuntimeException {

  /**
   * Constructs a new InvalidSourceFileException with the specified detail message and cause.
   *
   * @param message the detail message
   * @param cause   the cause of the exception
   */
  public InvalidSourceFileException(String message, Throwable cause) {
    super(message, cause);
  }
}