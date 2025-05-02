package lt.esdc.shapes.repository;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TriangleRepositoryTest {

  private TriangleRepository repository;

  @SuppressWarnings("checkstyle:MissingJavadocMethod")
  @BeforeMethod
  public void setUp() {
    repository = new TriangleRepository();
  }

  private Triangle createTriangle() {
    List<Point> points = new ArrayList<>();
    points.add(new Point(0, 0));
    points.add(new Point(1, 0));
    points.add(new Point(0, 1));
    return new Triangle(1L, points);
  }

  private Triangle createTriangle(
        Long id, double x1, double y1, double x2, double y2, double x3, double y3) {
    List<Point> points = new ArrayList<>();
    points.add(new Point(x1, y1));
    points.add(new Point(x2, y2));
    points.add(new Point(x3, y3));
    return new Triangle(id, points);
  }

  @Test
  public void addTriangleSuccessfully() {
    Triangle triangle = createTriangle();
    assertTrue(repository.add(triangle));
    assertEquals(repository.getAll().size(), 1);
  }

  @Test(expectedExceptions = NullPointerException.class)
  public void addNullTriangle() {
    repository.add(null);
  }

  @Test
  public void retrieveAllTriangles() {
    Triangle triangle1 = createTriangle();
    Triangle triangle2 = createTriangle();
    repository.add(triangle1);
    repository.add(triangle2);

    List<Triangle> triangles = repository.getAll();
    assertEquals(triangles.size(), 2);
    assertTrue(triangles.contains(triangle1));
    assertTrue(triangles.contains(triangle2));
  }

  @Test
  public void clearAllTriangles() {
    repository.add(createTriangle());
    repository.add(createTriangle());
    repository.clear();
    assertTrue(repository.getAll().isEmpty());
  }

  @Test
  public void removeTriangleByIndexSuccessfully() {
    Triangle triangle = createTriangle();
    repository.add(triangle);
    Triangle removed = repository.remove(0);
    assertEquals(removed, triangle);
    assertTrue(repository.getAll().isEmpty());
  }

  @Test(expectedExceptions = IndexOutOfBoundsException.class)
  public void removeTriangleByInvalidIndex() {
    repository.remove(0);
  }

  @Test
  public void removeTriangleSuccessfully() {
    Triangle triangle = createTriangle();
    repository.add(triangle);
    assertTrue(repository.remove(triangle));
    assertTrue(repository.getAll().isEmpty());
  }

  @Test
  public void removeNonExistentTriangle() {
    Triangle triangle = createTriangle();
    assertFalse(repository.remove(triangle));
  }

  @Test
  public void sortTrianglesById() {
    Triangle triangle1 = createTriangle(3L, 0, 0, 1, 0, 0, 1);
    Triangle triangle2 = createTriangle(1L, 0, 0, 2, 0, 0, 2);
    Triangle triangle3 = createTriangle(2L, 0, 0, 3, 0, 0, 3);

    repository.add(triangle1);
    repository.add(triangle2);
    repository.add(triangle3);

    List<Triangle> sorted = repository.sort(Comparator.comparing(Triangle::getId));

    assertEquals(sorted.get(0), triangle2);
    assertEquals(sorted.get(1), triangle3);
    assertEquals(sorted.get(2), triangle1);
  }

  @Test
  public void sortEmptyRepository() {
    List<Triangle> sorted = repository.sort(Comparator.comparing(Triangle::getId));
    assertTrue(sorted.isEmpty());
  }

  @Test
  public void queryTrianglesById() {
    Triangle triangle1 = createTriangle(1L, 0, 0, 1, 0, 0, 1);
    Triangle triangle2 = createTriangle(2L, 0, 0, 2, 0, 0, 2);
    Triangle triangle3 = createTriangle(3L, 0, 0, 3, 0, 0, 3);

    repository.add(triangle1);
    repository.add(triangle2);
    repository.add(triangle3);

    Predicate<Triangle> idGreaterThan1 = triangle -> triangle.getId() > 1;
    List<Triangle> result = repository.query(idGreaterThan1);

    assertEquals(result.size(), 2);
    assertTrue(result.contains(triangle2));
    assertTrue(result.contains(triangle3));
    assertFalse(result.contains(triangle1));
  }

  @Test
  public void queryEmptyRepository() {
    List<Triangle> result = repository.query(triangle -> true);
    assertTrue(result.isEmpty());
  }

  @Test
  public void queryWithNoMatches() {
    Triangle triangle1 = createTriangle(1L, 0, 0, 1, 0, 0, 1);
    Triangle triangle2 = createTriangle(2L, 0, 0, 2, 0, 0, 2);

    repository.add(triangle1);
    repository.add(triangle2);

    Predicate<Triangle> idGreaterThan10 = triangle -> triangle.getId() > 10;
    List<Triangle> result = repository.query(idGreaterThan10);

    assertTrue(result.isEmpty());
  }
}
