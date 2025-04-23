package lt.esdc.shapes.factory;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;

/**
 * Factory class for creating Triangle instances.
 */
public interface TriangleFactory {
  /**
   * Creates a new Triangle instance with the specified points.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return a new Triangle instance
   */
  Triangle getTriangle(List<Point> points);
}
