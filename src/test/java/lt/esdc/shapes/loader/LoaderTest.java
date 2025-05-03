package lt.esdc.shapes.loader;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.exception.FailedToLoadTrianglesException;
import lt.esdc.shapes.factory.PointFactory;
import lt.esdc.shapes.factory.TriangleFactory;
import lt.esdc.shapes.factory.impl.PointFactoryImpl;
import lt.esdc.shapes.factory.impl.TriangleFactoryImpl;
import lt.esdc.shapes.io.CoordinatesReader;
import lt.esdc.shapes.io.impl.CoordinatesReaderImpl;
import lt.esdc.shapes.parser.CoordinatesParser;
import lt.esdc.shapes.parser.impl.CoordinatesParserImpl;
import lt.esdc.shapes.repository.TriangleRepository;
import lt.esdc.shapes.service.PointProperties;
import lt.esdc.shapes.service.impl.PointPropertiesImpl;
import lt.esdc.shapes.validator.CoordinatesValidator;
import lt.esdc.shapes.validator.TriangleValidator;
import lt.esdc.shapes.validator.impl.CoordinatesValidatorImpl;
import lt.esdc.shapes.validator.impl.TriangleValidatorImpl;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// TODO: is it still unit tests? Looks like component/integration
public class LoaderTest {
  public static final String VALID_COORDINATES_FILE = "src/test/resources/valid_coordinates.txt";
  public static final String EMPTY_FILE = "src/test/resources/empty_file.txt";
  public static final String MIXED_COORDINATES_FILE = "src/test/resources/mixed_coordinates.txt";
  public static final String NON_EXISTENT_FILE = "src/test/resources/non_existent_file.txt";
  public static final String INVALID_COORDINATES_FILE
        = "src/test/resources/invalid_coordinates.txt";

  private TriangleRepository repository;

  private Loader loader;

  private static Loader getLoader(TriangleRepository repository) {
    CoordinatesValidator coordinatesValidator = new CoordinatesValidatorImpl();
    PointProperties pointProperties = new PointPropertiesImpl();
    TriangleValidator triangleValidator = new TriangleValidatorImpl(pointProperties);
    CoordinatesParser parser = new CoordinatesParserImpl();
    PointFactory pointFactory = new PointFactoryImpl();
    TriangleFactory triangleFactory = new TriangleFactoryImpl();
    CoordinatesReader reader = new CoordinatesReaderImpl();

    return new Loader(coordinatesValidator, triangleValidator, parser,
          pointFactory, triangleFactory, reader, repository);
  }

  @BeforeMethod
  public void setUp() {
    repository = new TriangleRepository();
    loader = getLoader(repository);
  }

  @Test
  public void loadTrianglesValidFilePathStoresTrianglesInRepository()
        throws FailedToLoadTrianglesException {
    loader.loadTriangles(VALID_COORDINATES_FILE);
    List<Triangle> result = repository.getAll();
    assertNotNull(result);
    assertEquals(result.size(), 15);
  }

  @Test
  public void loadTrianglesEmptyFileAddsNoTrianglesToRepository()
        throws FailedToLoadTrianglesException {
    loader.loadTriangles(EMPTY_FILE);
    List<Triangle> result = repository.getAll();
    assertNotNull(result);
    assertTrue(result.isEmpty());
  }

  @Test
  public void loadTrianglesFileWithInvalidCoordinatesAddsNoTrianglesToRepository()
        throws FailedToLoadTrianglesException {
    loader.loadTriangles(INVALID_COORDINATES_FILE);
    List<Triangle> result = repository.getAll();
    assertNotNull(result);
    assertTrue(result.isEmpty());
  }

  @Test
  public void loadTrianglesFileWithMixedValidAndInvalidCoordinatesStoresValidTriangles()
        throws FailedToLoadTrianglesException {
    loader.loadTriangles(MIXED_COORDINATES_FILE);
    List<Triangle> result = repository.getAll();
    assertNotNull(result);
    assertEquals(result.size(), 6);
  }

  @Test
  public void loadTrianglesNonExistentFileThrowsException() {
    assertThrows(FailedToLoadTrianglesException.class,
          () -> loader.loadTriangles(NON_EXISTENT_FILE));
  }
}
