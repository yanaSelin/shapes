package lt.esdc.shapes.io.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.exception.InvalidSourceFileException;
import lt.esdc.shapes.io.CoordinatesReader;
import org.testng.annotations.Test;

public class CoordinatesReaderImplTest {
  private static final String VALID_FILE_PATH = "src/test/resources/valid_coordinates.txt";

  private static final String INVALID_PATH = "invalid_path.txt";

  private static final String EMPTY_FILE_PATH = "src/test/resources/empty_file.txt";

  @Test
  public void getCoordinatesStreamValidFilePathReturnsLines() throws InvalidSourceFileException {
    CoordinatesReader reader = new CoordinatesReaderImpl();
    List<String> result = reader.getCoordinatesLines(VALID_FILE_PATH);
    assertNotNull(result);
    assertFalse(result.isEmpty());
  }

  @Test
  public void getCoordinatesLinesInvalidFilePathThrowsInvalidSourceFileException() {
    assertThrows(InvalidSourceFileException.class, () -> {
      CoordinatesReader reader = new CoordinatesReaderImpl();
      reader.getCoordinatesLines(INVALID_PATH);
    });
  }

  @Test
  public void getCoordinatesStreamEmptyFileReturnsEmptyLines() throws InvalidSourceFileException {
    CoordinatesReader reader = new CoordinatesReaderImpl();
    List<String> result = reader.getCoordinatesLines(EMPTY_FILE_PATH);
    assertNotNull(result);
    assertTrue(result.isEmpty());
  }
}