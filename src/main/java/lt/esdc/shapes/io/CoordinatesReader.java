package lt.esdc.shapes.io;

import java.util.List;
import lt.esdc.shapes.exception.InvalidSourceFileException;

/**
 * Service class for reading coordinates from a file.
 */
public interface CoordinatesReader {
  /**
   * Reads the coordinates from a file and returns them as a stream of strings.
   *
   * @param filePath the path to the file containing the coordinates
   * @return a stream of strings, each representing a line of coordinates
   * @throws InvalidSourceFileException if the file cannot be read
   */
  List<String> getCoordinatesLines(String filePath) throws InvalidSourceFileException;
}
