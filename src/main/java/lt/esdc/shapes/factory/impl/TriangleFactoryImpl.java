package lt.esdc.shapes.factory.impl;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.factory.TriangleFactory;
import lt.esdc.shapes.util.IdGenerator;

/**
 * Factory class for creating Triangle instances.
 */
public class TriangleFactoryImpl implements TriangleFactory {
  private final IdGenerator idGenerator = new IdGenerator();

  /**
   * Creates a new Triangle instance with the specified points.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return a new Triangle instance
   */
  @Override
  public Triangle getTriangle(List<Point> points) {
    return new Triangle(idGenerator.generateId(), points);
  }
}