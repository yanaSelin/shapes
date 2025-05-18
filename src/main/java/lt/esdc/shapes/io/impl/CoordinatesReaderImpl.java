package lt.esdc.shapes.io.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import lt.esdc.shapes.exception.InvalidSourceFileException;
import lt.esdc.shapes.io.CoordinatesReader;

/**
 * Service class for reading coordinates from a file.
 */
public class CoordinatesReaderImpl implements CoordinatesReader {
  /**
   * Reads the coordinates from a file and returns them as a stream of strings.
   *
   * @param filePath the path to the file containing the coordinates
   * @return a stream of strings, each representing a line of coordinates
   * @throws InvalidSourceFileException if the file cannot be read
   */
  @Override
  public List<String> getCoordinatesLines(String filePath) throws InvalidSourceFileException {
    Path path = Path.of(filePath);
    try (Stream<String> lines = Files.lines(path)) {
      return lines.toList();
    } catch (IOException e) {
      throw new InvalidSourceFileException("Cannot read file: " + filePath, e);
    }
  }
}