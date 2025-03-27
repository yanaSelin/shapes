package lt.esdc.shapes.validator;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.PointImpl;
import org.testng.annotations.Test;

public class TriangleValidatorTest {
  @Test
  public void isValidTriangleWithCollinearPointsReturnsFalse() {
    TriangleValidator validator = new TriangleValidator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(1, 1);
    Point c = new PointImpl(2, 2);
    assertFalse(validator.isValidTriangle(List.of(a, b, c)));
  }

  @Test
  public void isValidTriangleWithNonCollinearPointsReturnsTrue() {
    TriangleValidator validator = new TriangleValidator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(1, 1);
    Point c = new PointImpl(1, 2);
    assertTrue(validator.isValidTriangle(List.of(a, b, c)));
  }
}