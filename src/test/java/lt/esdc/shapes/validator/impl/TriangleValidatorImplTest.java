package lt.esdc.shapes.validator.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.impl.PointPropertiesImpl;
import lt.esdc.shapes.validator.TriangleValidator;
import org.testng.annotations.Test;

public class TriangleValidatorImplTest {
  private static TriangleValidator getTriangleValidator() {
    return new TriangleValidatorImpl(new PointPropertiesImpl());
  }

  @Test
  public void isValidTriangleWithCollinearPointsReturnsFalse() {
    TriangleValidator validator = getTriangleValidator();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    assertFalse(validator.isValidTriangle(List.of(a, b, c)));
  }

  @Test
  public void isValidTriangleWithNonCollinearPointsReturnsTrue() {
    TriangleValidator validator = getTriangleValidator();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(1, 2);
    assertTrue(validator.isValidTriangle(List.of(a, b, c)));
  }
}