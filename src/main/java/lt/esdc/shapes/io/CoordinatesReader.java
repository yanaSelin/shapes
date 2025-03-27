package lt.esdc.shapes.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import lt.esdc.shapes.exeption.InvalidSourceFileException;

/**
 * Service class for reading coordinates from a file.
 */
public class CoordinatesReader implements AutoCloseable {
  private Stream<String> stream;

  /**
   * Reads the coordinates from a file and returns them as a stream of strings.
   *
   * @param filePath the path to the file containing the coordinates
   * @return a stream of strings, each representing a line of coordinates
   * @throws InvalidSourceFileException if the file cannot be read
   */
  public Stream<String> getCoordinatesStream(String filePath) {
    try {
      Path path = Path.of(filePath);
      stream = Files.lines(path);
      return stream;
    } catch (IOException e) {
      throw new InvalidSourceFileException("Cannot read file: " + filePath, e);
    }
  }

  /**
   * Closes the stream of coordinates.
   */
  @Override
  public void close() {
    stream.close();
  }
}