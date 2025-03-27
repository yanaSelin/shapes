package lt.esdc.shapes.loader;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lt.esdc.shapes.exeption.InvalidCoordinatesException;

/**
 * Service class for parsing coordinates from a string.
 */
public class CoordinatesParser {
  private static final String COORDINATES_DELIMITER = " ";

  /**
   * Parses a line of coordinates separated by a delimiter into a list of doubles.
   *
   * @param line the line containing the coordinates
   * @return a list of doubles representing the coordinates
   * @throws InvalidCoordinatesException if the line contains invalid coordinates
   */
  public List<Double> parseCoordinates(String line) {
    try {
      String[] coordinates = line.split(COORDINATES_DELIMITER);
      return Arrays.stream(coordinates)
            .map(Double::parseDouble)
            .collect(Collectors.toList());
    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
      throw new InvalidCoordinatesException("Invalid coordinates: " + line, e);
    }
  }
}
