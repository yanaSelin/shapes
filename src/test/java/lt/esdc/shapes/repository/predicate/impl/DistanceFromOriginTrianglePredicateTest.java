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
public class DistanceFromOriginTrianglePredicateTest {

  @Mock
  private TriangleCalculator triangleCalculator;

  private DistanceFromOriginTrianglePredicate predicate;

  private Triangle getTriangle(int id) {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(4, 0);
    Point point3 = new Point(0, 3);
    return new Triangle(id, Arrays.asList(point1, point2, point3));
  }

  @Test
  public void returnsTrueWhenDistanceWithinRange() {
    Triangle triangle = getTriangle(1);
    when(triangleCalculator.calculateDistanceFromOrigin(triangle)).thenReturn(6.0);

    predicate = new DistanceFromOriginTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenDistanceBelowRange() {
    Triangle triangle = getTriangle(2);
    when(triangleCalculator.calculateDistanceFromOrigin(triangle)).thenReturn(1.0);

    predicate = new DistanceFromOriginTrianglePredicate(triangleCalculator, 2.0, 5.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenDistanceAboveRange() {
    Triangle triangle = getTriangle(3);
    when(triangleCalculator.calculateDistanceFromOrigin(triangle)).thenReturn(12.0);

    predicate = new DistanceFromOriginTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenDistanceAtMinimumRange() {
    Triangle triangle = getTriangle(4);
    when(triangleCalculator.calculateDistanceFromOrigin(triangle)).thenReturn(4.0);

    predicate = new DistanceFromOriginTrianglePredicate(triangleCalculator, 4.0, 8.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenDistanceAtMaximumRange() {
    Triangle triangle = getTriangle(5);
    when(triangleCalculator.calculateDistanceFromOrigin(triangle)).thenReturn(8.0);

    predicate = new DistanceFromOriginTrianglePredicate(triangleCalculator, 4.0, 8.0);

    assertTrue(predicate.test(triangle));
  }
}
