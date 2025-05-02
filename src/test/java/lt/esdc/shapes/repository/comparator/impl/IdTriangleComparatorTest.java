package lt.esdc.shapes.repository.comparator.impl;

import static org.testng.Assert.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IdTriangleComparatorTest {
  private IdTriangleComparator comparator;

  @SuppressWarnings("checkstyle:MissingJavadocMethod")
  @BeforeMethod
  public void setUp() {
    comparator = new IdTriangleComparator();
  }

  @Test
  public void testCompare() {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(3, 0);
    Point point3 = new Point(0, 4);
    Triangle triangle1 = new Triangle(1, List.of(point1, point2, point3));
    Triangle triangle2 = new Triangle(2, List.of(point1, point2, point3));

    List<Triangle> result = Stream.of(triangle2, triangle1).sorted(comparator).toList();

    assertEquals(result.get(0), triangle1);
    assertEquals(result.get(1), triangle2);
  }
}