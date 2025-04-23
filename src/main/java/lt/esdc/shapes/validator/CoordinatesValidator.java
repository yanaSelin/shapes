package lt.esdc.shapes.validator;

/**
 * Service class for validating coordinate lines.
 */
public interface CoordinatesValidator {
  /**
   * Validates if a given line of coordinates matches the expected pattern.
   *
   * @param line the line of coordinates to validate
   * @return true if the line matches the pattern, false otherwise
   */
  boolean isValidCoordinateLine(String line);
}
