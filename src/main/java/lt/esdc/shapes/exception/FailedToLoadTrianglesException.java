package lt.esdc.shapes.exception;

/**
 * Exception thrown when there is a failure to load triangles.
 */
public class FailedToLoadTrianglesException extends Exception {

  /**
   * Constructs a new FailedToLoadTrianglesException with the specified detail message and cause.
   *
   * @param message the detail message
   * @param cause   the cause of the exception
   */
  public FailedToLoadTrianglesException(String message, Throwable cause) {
    super(message, cause);
  }
}