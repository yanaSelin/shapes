package lt.esdc.shapes.validator.impl;

import java.util.regex.Pattern;
import lt.esdc.shapes.validator.CoordinatesValidator;

/**
 * Service class for validating coordinate lines.
 */
public class CoordinatesValidatorImpl implements CoordinatesValidator {
  private static final String COORDINATES_PATTERN =
        "^(-?\\d{1,4}(\\.\\d+)?\\s+){5}-?\\d{1,4}(\\.\\d+)?$";

  /**
   * Validates if a given line of coordinates matches the expected pattern.
   *
   * @param line the line of coordinates to validate
   * @return true if the line matches the pattern, false otherwise
   */
  @Override
  public boolean isValidCoordinateLine(String line) {
    return Pattern.matches(COORDINATES_PATTERN, line);
  }
}
