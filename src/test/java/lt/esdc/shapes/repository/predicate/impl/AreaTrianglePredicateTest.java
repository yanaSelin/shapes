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
public class AreaTrianglePredicateTest {

  @Mock
  private TriangleCalculator triangleCalculator;

  private AreaTrianglePredicate predicate;

  private Triangle getTriangle(int id) {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(4, 0);
    Point point3 = new Point(0, 3);
    return new Triangle(id, Arrays.asList(point1, point2, point3));
  }

  @Test
  public void returnsTrueWhenAreaWithinRange() {
    Triangle triangle = getTriangle(1);
    when(triangleCalculator.calculateArea(triangle)).thenReturn(6.0);

    predicate = new AreaTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenAreaBelowRange() {
    Triangle triangle = getTriangle(2);
    when(triangleCalculator.calculateArea(triangle)).thenReturn(1.0);

    predicate = new AreaTrianglePredicate(triangleCalculator, 2.0, 5.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenAreaAboveRange() {
    Triangle triangle = getTriangle(3);
    when(triangleCalculator.calculateArea(triangle)).thenReturn(12.0);

    predicate = new AreaTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenAreaAtMinimumRange() {
    Triangle triangle = getTriangle(4);
    when(triangleCalculator.calculateArea(triangle)).thenReturn(4.0);

    predicate = new AreaTrianglePredicate(triangleCalculator, 4.0, 8.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenAreaAtMaximumRange() {
    Triangle triangle = getTriangle(5);
    when(triangleCalculator.calculateArea(triangle)).thenReturn(8.0);

    predicate = new AreaTrianglePredicate(triangleCalculator, 4.0, 8.0);

    assertTrue(predicate.test(triangle));
  }
}