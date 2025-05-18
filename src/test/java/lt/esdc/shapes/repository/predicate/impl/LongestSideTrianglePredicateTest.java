package lt.esdc.shapes.repository.predicate.impl;

import static org.mockito.Mockito.when;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleCalculator;
import org.mockito.Mock;
import org.mockito.testng.MockitoTestNGListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MockitoTestNGListener.class)
public class LongestSideTrianglePredicateTest {

  @Mock
  private TriangleCalculator triangleCalculator;

  private LongestSideTrianglePredicate predicate;

  private Triangle getTriangle(int id) {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(4, 0);
    Point point3 = new Point(0, 3);
    return new Triangle(id, Arrays.asList(point1, point2, point3));
  }

  @Test
  public void returnsTrueWhenLongestSideWithinRange() {
    Triangle triangle = getTriangle(1);
    when(triangleCalculator.getSides(triangle)).thenReturn(List.of(3.0, 4.0, 5.0));

    predicate = new LongestSideTrianglePredicate(triangleCalculator, 4.0, 6.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenLongestSideBelowRange() {
    Triangle triangle = getTriangle(2);
    when(triangleCalculator.getSides(triangle)).thenReturn(List.of(2.0, 3.0, 4.0));

    predicate = new LongestSideTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenLongestSideAboveRange() {
    Triangle triangle = getTriangle(3);
    when(triangleCalculator.getSides(triangle)).thenReturn(List.of(6.0, 8.0, 12.0));

    predicate = new LongestSideTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenLongestSideAtMinimumRange() {
    Triangle triangle = getTriangle(4);
    when(triangleCalculator.getSides(triangle)).thenReturn(List.of(2.0, 3.0, 5.0));

    predicate = new LongestSideTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenLongestSideAtMaximumRange() {
    Triangle triangle = getTriangle(5);
    when(triangleCalculator.getSides(triangle)).thenReturn(List.of(6.0, 8.0, 10.0));

    predicate = new LongestSideTrianglePredicate(triangleCalculator, 5.0, 10.0);

    assertTrue(predicate.test(triangle));
  }
}
