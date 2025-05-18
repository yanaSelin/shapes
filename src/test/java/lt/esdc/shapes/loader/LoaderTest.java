package lt.esdc.shapes.loader;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.exception.FailedToLoadTrianglesException;
import lt.esdc.shapes.factory.PointFactory;
import lt.esdc.shapes.factory.TriangleFactory;
import lt.esdc.shapes.factory.impl.PointFactoryImpl;
import lt.esdc.shapes.factory.impl.TriangleFactoryImpl;
import lt.esdc.shapes.io.CoordinatesReader;
import lt.esdc.shapes.io.impl.CoordinatesReaderImpl;
import lt.esdc.shapes.observer.Observer;
import lt.esdc.shapes.observer.impl.TriangleObserverImpl;
import lt.esdc.shapes.parser.CoordinatesParser;
import lt.esdc.shapes.parser.impl.CoordinatesParserImpl;
import lt.esdc.shapes.repository.TriangleRepository;
import lt.esdc.shapes.service.PointCalculator;
import lt.esdc.shapes.service.PointProperties;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.service.TriangleService;
import lt.esdc.shapes.service.impl.PointCalculatorImpl;
import lt.esdc.shapes.service.impl.PointPropertiesImpl;
import lt.esdc.shapes.service.impl.TriangleCalculatorImpl;
import lt.esdc.shapes.service.impl.TriangleServiceImpl;
import lt.esdc.shapes.validator.CoordinatesValidator;
import lt.esdc.shapes.validator.TriangleValidator;
import lt.esdc.shapes.validator.impl.CoordinatesValidatorImpl;
import lt.esdc.shapes.validator.impl.TriangleValidatorImpl;
import lt.esdc.shapes.warehouse.TriangleParameters;
import lt.esdc.shapes.warehouse.Warehouse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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
    PointCalculator pointCalculator = new PointCalculatorImpl();
    TriangleCalculator triangleCalculator = new TriangleCalculatorImpl(pointCalculator);
    Observer<Triangle> observer = new TriangleObserverImpl(triangleCalculator);
    TriangleService triangleService = new TriangleServiceImpl(repository, observer,
          triangleCalculator);

    return new Loader(coordinatesValidator, triangleValidator, parser,
          pointFactory, triangleFactory, reader, triangleService);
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

  @Test
  public void testTriangleObservabilityOnVerticesChange()
        throws FailedToLoadTrianglesException {
    loader.loadTriangles(VALID_COORDINATES_FILE);

    List<Triangle> triangles = repository.getAll();
    assertNotNull(triangles);
    assertFalse(triangles.isEmpty());

    List<Point> newVertices = new ArrayList<>();
    newVertices.add(new Point(0, 0));
    newVertices.add(new Point(0, 10));
    newVertices.add(new Point(10, 0));

    Triangle triangle = triangles.getFirst();
    long triangleId = triangle.getId();
    triangle.setVertices(newVertices);

    Warehouse warehouse = Warehouse.getInstance();
    TriangleParameters updatedParams = warehouse.get(triangleId);
    assertNotNull(updatedParams);
    assertEquals(updatedParams.area(), 50.0, 0.001);
    assertEquals(updatedParams.perimeter(), 34.14, 0.01);

    newVertices = new ArrayList<>();
    newVertices.add(new Point(0, 0));
    newVertices.add(new Point(0, 20));
    newVertices.add(new Point(20, 0));

    triangle.setVertices(newVertices);

    updatedParams = warehouse.get(triangleId);
    assertNotNull(updatedParams);
    assertEquals(updatedParams.area(), 200.0, 0.001);
    assertEquals(updatedParams.perimeter(), 68.28, 0.01);
  }
}
