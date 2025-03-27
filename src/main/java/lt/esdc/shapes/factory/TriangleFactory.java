package lt.esdc.shapes.factory;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.entity.TriangleImpl;

/**
 * Factory class for creating Triangle instances.
 */
public class TriangleFactory {
  private static long idPointer = 0;

  /**
   * Creates a new Triangle instance with the specified points.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return a new Triangle instance
   */
  public Triangle getTriangle(List<Point> points) {
    return new TriangleImpl(idPointer++, points);
  }
}