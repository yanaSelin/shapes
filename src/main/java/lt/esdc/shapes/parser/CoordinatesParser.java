package lt.esdc.shapes.parser;

import java.util.List;
import lt.esdc.shapes.exception.InvalidCoordinatesException;

/**
 * Service class for parsing coordinates from a string.
 */
public interface CoordinatesParser {
  /**
   * Parses a line of coordinates separated by a delimiter into a list of doubles.
   *
   * @param line the line containing the coordinates
   * @return a list of doubles representing the coordinates
   * @throws InvalidCoordinatesException if the line contains invalid coordinates
   */
  List<Double> parseCoordinates(String line) throws InvalidCoordinatesException;
}
