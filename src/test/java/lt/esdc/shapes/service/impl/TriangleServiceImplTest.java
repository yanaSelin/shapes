package lt.esdc.shapes.service.impl;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.observer.Observer;
import lt.esdc.shapes.observer.impl.TriangleObserverImpl;
import lt.esdc.shapes.repository.TriangleRepository;
import lt.esdc.shapes.service.PointCalculator;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.warehouse.TriangleParameters;
import lt.esdc.shapes.warehouse.Warehouse;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TriangleServiceImplTest {

  private TriangleRepository repository;

  private TriangleServiceImpl triangleService;

  private Triangle testTriangle;

  @BeforeMethod
  public void setUp() {
    repository = new TriangleRepository();
    PointCalculator pointCalculator = new PointCalculatorImpl();
    TriangleCalculator calculator = new TriangleCalculatorImpl(pointCalculator);
    Observer<Triangle> observer = new TriangleObserverImpl(calculator);

    triangleService = new TriangleServiceImpl(repository, observer, calculator);

    List<Point> vertices = Arrays.asList(
          new Point(0, 0),
          new Point(0, 3),
          new Point(4, 0)
    );
    testTriangle = new Triangle(1L, vertices);
  }

  @AfterMethod
  public void tearDown() {
    Warehouse.getInstance().clear();
  }

  @Test
  public void testSaveTriangle() {
    triangleService.saveTriangle(testTriangle);

    List<Triangle> allTriangles = repository.getAll();
    assertEquals(1, allTriangles.size());
    assertEquals(testTriangle, allTriangles.getFirst());

    Warehouse warehouse = Warehouse.getInstance();
    TriangleParameters parameters = warehouse.get(testTriangle.getId());

    assertNotNull(parameters);
    assertEquals(12.0, parameters.perimeter(), 0.001);
    assertEquals(6.0, parameters.area(), 0.001);
  }

  @Test
  public void testTriangleObserverNotification() {
    triangleService.saveTriangle(testTriangle);
    Warehouse warehouse = Warehouse.getInstance();

    warehouse.clear();

    List<Point> newVertices = Arrays.asList(
          new Point(1, 1),
          new Point(1, 4),
          new Point(5, 1)
    );
    testTriangle.setVertices(newVertices);

    TriangleParameters parameters = warehouse.get(testTriangle.getId());
    assertNotNull(parameters);
    assertEquals(12.0, parameters.perimeter(), 0.001);
    assertEquals(6.0, parameters.area(), 0.001);
  }

  @Test
  public void testMultipleTriangles() {
    Triangle secondTriangle = new Triangle(2L, Arrays.asList(
          new Point(1, 1),
          new Point(1, 5),
          new Point(6, 1)
    ));

    triangleService.saveTriangle(testTriangle);
    triangleService.saveTriangle(secondTriangle);

    List<Triangle> allTriangles = repository.getAll();
    assertEquals(2, allTriangles.size());
    assertTrue(allTriangles.contains(testTriangle));
    assertTrue(allTriangles.contains(secondTriangle));

    Warehouse warehouse = Warehouse.getInstance();
    assertNotNull(warehouse.get(1L));
    assertNotNull(warehouse.get(2L));
  }
}
