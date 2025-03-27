package lt.esdc.shapes.validator;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointProperties;

/**
 * Service class for validating triangles.
 */
public class TriangleValidator {
  private final PointProperties pointProperties = new PointProperties();

  /**
   * Checks if the given list of points forms a valid triangle.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return true if the points form a valid triangle, false otherwise
   */
  public boolean isValidTriangle(List<Point> points) {
    return !pointProperties.isCollinear(points);
  }
}
