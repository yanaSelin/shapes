package lt.esdc.shapes.service.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointProperties;
import org.testng.annotations.Test;

public class PointPropertiesImplTest {
  @Test
  public void isCollinearWithLessThanThreePointsReturnsTrue() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    assertTrue(validator.isCollinear(List.of(a, b)));
  }

  @Test
  public void isCollinearWithCollinearPointsReturnsTrue() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    assertTrue(validator.isCollinear(List.of(a, b, c)));
  }

  @Test
  public void isCollinearWithNonCollinearPointsReturnsFalse() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(1, 2);
    assertFalse(validator.isCollinear(List.of(a, b, c)));
  }

  @Test
  public void isCollinearWithSamePointsReturnsTrue() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(0, 0);
    Point c = new Point(0, 0);
    assertTrue(validator.isCollinear(List.of(a, b, c)));
  }

  @Test
  public void isCollinearWithTwoSamePointsReturnsTrue() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(0, 0);
    assertTrue(validator.isCollinear(List.of(a, b, c)));
  }

  @Test
  public void isCollinearWithNegativeCoordinatesReturnsFalse() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(-1, -1);
    Point b = new Point(0, 0);
    Point c = new Point(1, 2);
    assertFalse(validator.isCollinear(List.of(a, b, c)));
  }

  @Test
  public void isCollinearWithMultipleCollinearPointsReturnsTrue() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    Point d = new Point(3, 3);
    assertTrue(validator.isCollinear(List.of(a, b, c, d)));
  }

  @Test
  public void isCollinearWithMultipleNonCollinearPointsReturnsFalse() {
    PointProperties validator = new PointPropertiesImpl();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    Point d = new Point(3, 4);
    assertFalse(validator.isCollinear(List.of(a, b, c, d)));
  }
}