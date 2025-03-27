package lt.esdc.shapes.io;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.util.stream.Stream;
import lt.esdc.shapes.exeption.InvalidSourceFileException;
import org.testng.annotations.Test;

public class CoordinatesReaderTest {
  private static final String VALID_FILE_PATH = "src/test/resources/valid_coordinates.txt";
  private static final String INVALID_PATH = "invalid_path.txt";
  private static final String EMPTY_FILE_PATH = "src/test/resources/empty_file.txt";

  @Test
  public void getCoordinatesStreamValidFilePathReturnsStream() {
    try (CoordinatesReader reader = new CoordinatesReader()) {
      Stream<String> result = reader.getCoordinatesStream(VALID_FILE_PATH);
      assertNotNull(result);
      assertTrue(result.findAny().isPresent());
    }
  }

  @Test
  public void getCoordinatesStreamInvalidFilePathThrowsInvalidSourceFileException() {
    assertThrows(InvalidSourceFileException.class, () -> {
      try (CoordinatesReader reader = new CoordinatesReader()) {
        reader.getCoordinatesStream(INVALID_PATH);
      }
    });
  }

  @Test
  public void getCoordinatesStreamEmptyFileReturnsEmptyStream() {
    try (CoordinatesReader reader = new CoordinatesReader()) {
      Stream<String> result = reader.getCoordinatesStream(EMPTY_FILE_PATH);
      assertNotNull(result);
      assertFalse(result.findAny().isPresent());
    }
  }

  @Test
  public void closeStreamClosesSuccessfully() {
    Stream<String> result;
    try (CoordinatesReader reader = new CoordinatesReader()) {
      result = reader.getCoordinatesStream(VALID_FILE_PATH);
    }

    assertThrows(IllegalStateException.class, () -> result.forEach(n -> {
    }));
  }
}