package lt.esdc.shapes.repository.predicate.impl;

import static org.mockito.Mockito.when;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleCalculator;
import org.mockito.Mock;
import org.mockito.testng.MockitoTestNGListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MockitoTestNGListener.class)
public class PerimeterTrianglePredicateTest {

  @Mock
  private TriangleCalculator triangleCalculator;

  private PerimeterTrianglePredicate predicate;

  private Triangle getTriangle(int id) {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(4, 0);
    Point point3 = new Point(0, 3);
    return new Triangle(id, Arrays.asList(point1, point2, point3));
  }

  @Test
  public void returnsTrueWhenPerimeterWithinRange() {
    Triangle triangle = getTriangle(1);
    when(triangleCalculator.calculatePerimeter(triangle)).thenReturn(15.0);

    predicate = new PerimeterTrianglePredicate(triangleCalculator, 10.0, 20.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenPerimeterBelowRange() {
    Triangle triangle = getTriangle(2);
    when(triangleCalculator.calculatePerimeter(triangle)).thenReturn(8.0);

    predicate = new PerimeterTrianglePredicate(triangleCalculator, 10.0, 20.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenPerimeterAboveRange() {
    Triangle triangle = getTriangle(3);
    when(triangleCalculator.calculatePerimeter(triangle)).thenReturn(25.0);

    predicate = new PerimeterTrianglePredicate(triangleCalculator, 10.0, 20.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenPerimeterAtMinimumRange() {
    Triangle triangle = getTriangle(4);
    when(triangleCalculator.calculatePerimeter(triangle)).thenReturn(10.0);

    predicate = new PerimeterTrianglePredicate(triangleCalculator, 10.0, 20.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenPerimeterAtMaximumRange() {
    Triangle triangle = getTriangle(5);
    when(triangleCalculator.calculatePerimeter(triangle)).thenReturn(20.0);

    predicate = new PerimeterTrianglePredicate(triangleCalculator, 10.0, 20.0);

    assertTrue(predicate.test(triangle));
  }
}
