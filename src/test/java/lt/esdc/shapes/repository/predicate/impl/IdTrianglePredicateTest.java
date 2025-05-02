package lt.esdc.shapes.repository.predicate.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import org.testng.annotations.Test;

public class IdTrianglePredicateTest {

  private Triangle getTriangle(int id) {
    Point point1 = new Point(0, 0);
    Point point2 = new Point(4, 0);
    Point point3 = new Point(0, 3);
    return new Triangle(id, Arrays.asList(point1, point2, point3));
  }

  @Test
  public void returnsTrueWhenIdWithinRange() {
    Triangle triangle = getTriangle(15);

    IdTrianglePredicate predicate = new IdTrianglePredicate(10, 20);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenIdBelowRange() {
    Triangle triangle = getTriangle(5);

    IdTrianglePredicate predicate = new IdTrianglePredicate(10, 20);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsFalseWhenIdAboveRange() {
    Triangle triangle = getTriangle(25);

    IdTrianglePredicate predicate = new IdTrianglePredicate(10, 20);

    assertFalse(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenIdAtMinimumRange() {
    Triangle triangle = getTriangle(10);

    IdTrianglePredicate predicate = new IdTrianglePredicate(10, 20);

    assertTrue(predicate.test(triangle));
  }

  @Test
  public void returnsTrueWhenIdAtMaximumRange() {
    Triangle triangle = getTriangle(20);

    IdTrianglePredicate predicate = new IdTrianglePredicate(10, 20);

    assertTrue(predicate.test(triangle));
  }
}
