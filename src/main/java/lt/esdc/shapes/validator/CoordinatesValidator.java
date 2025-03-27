package lt.esdc.shapes.validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Service class for validating coordinate lines.
 */
public class CoordinatesValidator {
  private static final Pattern PATTERN = Pattern
        .compile("^(-?\\d+(\\.\\d+)?\\s){5}-?\\d+(\\.\\d+)?$");

  /**
   * Validates if a given line of coordinates matches the expected pattern.
   *
   * @param line the line of coordinates to validate
   * @return true if the line matches the pattern, false otherwise
   */
  public boolean isValidCoordinateLine(String line) {
    Matcher matcher = PATTERN.matcher(line);
    return matcher.find();
  }
}
