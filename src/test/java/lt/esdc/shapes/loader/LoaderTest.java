package lt.esdc.shapes.loader;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.exeption.FailedToLoadTrianglesException;
import org.testng.annotations.Test;

// TODO: is it still unit tests? Looks like component/integration
public class LoaderTest {
  public static final String VALID_COORDINATES_FILE = "src/test/resources/valid_coordinates.txt";
  public static final String EMPTY_FILE = "src/test/resources/empty_file.txt";
  public static final String MIXED_COORDINATES_FILE = "src/test/resources/mixed_coordinates.txt";
  public static final String NON_EXISTENT_FILE = "src/test/resources/non_existent_file.txt";
  public static final String INVALID_COORDINATES_FILE
        = "src/test/resources/invalid_coordinates.txt";

  @Test
  public void loadTrianglesValidFilePathReturnsListOfTriangles()
        throws FailedToLoadTrianglesException {
    Loader loader = new Loader();
    List<Triangle> result = loader.loadTriangles(VALID_COORDINATES_FILE);
    assertNotNull(result);
    assertEquals(result.size(), 15);
  }

  @Test
  public void loadTrianglesEmptyFileReturnsEmptyList() throws FailedToLoadTrianglesException {
    Loader loader = new Loader();
    List<Triangle> result = loader.loadTriangles(EMPTY_FILE);
    assertNotNull(result);
    assertTrue(result.isEmpty());
  }

  @Test
  public void loadTrianglesFileWithInvalidCoordinatesReturnsEmptyList()
        throws FailedToLoadTrianglesException {
    Loader loader = new Loader();
    List<Triangle> result = loader.loadTriangles(INVALID_COORDINATES_FILE);
    assertNotNull(result);
    assertTrue(result.isEmpty());
  }

  @Test
  public void loadTrianglesFileWithMixedValidAndInvalidCoordinatesReturnsListOfTriangles()
        throws FailedToLoadTrianglesException {
    Loader loader = new Loader();
    List<Triangle> result = loader.loadTriangles(MIXED_COORDINATES_FILE);
    assertNotNull(result);
    assertEquals(result.size(), 6);
  }

  @Test
  public void loadTrianglesNonExistentFileThrowsException() {
    Loader loader = new Loader();
    assertThrows(FailedToLoadTrianglesException.class,
          () -> loader.loadTriangles(NON_EXISTENT_FILE));
  }
}