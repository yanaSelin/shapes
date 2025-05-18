package lt.esdc.shapes.validator;

import java.util.List;
import lt.esdc.shapes.entity.Point;

/**
 * Service class for validating triangles.
 */
public interface TriangleValidator {
  /**
   * Checks if the given list of points forms a valid triangle.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return true if the points form a valid triangle, false otherwise
   */
  boolean isValidTriangle(List<Point> points);
}
