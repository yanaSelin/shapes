package lt.esdc.shapes.repository.comparator.impl;

import static org.testng.Assert.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.PointCalculator;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.service.impl.PointCalculatorImpl;
import lt.esdc.shapes.service.impl.TriangleCalculatorImpl;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DistanceFromOriginTriangleComparatorTest {
  private DistanceFromOriginTriangleComparator comparator;

  @SuppressWarnings("checkstyle:MissingJavadocMethod")
  @BeforeMethod
  public void setUp() {
    PointCalculator pointCalculator = new PointCalculatorImpl();
    TriangleCalculator triangleCalculator = new TriangleCalculatorImpl(pointCalculator);
    comparator = new DistanceFromOriginTriangleComparator(triangleCalculator);
  }

  @Test
  public void testCompare() {
    Point point11 = new Point(0, 0);
    Point point12 = new Point(3, 0);
    Point point13 = new Point(0, 4);
    Triangle triangle1 = new Triangle(1, List.of(point11, point12, point13)); // 1.67
    Point point21 = new Point(0, 0);
    Point point22 = new Point(6, 0);
    Point point23 = new Point(0, 8);
    Triangle triangle2 = new Triangle(2, List.of(point21, point22, point23)); // 3.33

    List<Triangle> result = Stream.of(triangle2, triangle1).sorted(comparator).toList();

    assertEquals(result.get(0), triangle1);
    assertEquals(result.get(1), triangle2);
  }
}