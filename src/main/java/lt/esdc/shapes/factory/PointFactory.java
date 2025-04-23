package lt.esdc.shapes.factory;

import lt.esdc.shapes.entity.Point;

/**
 * Factory class for creating Point instances.
 */
public interface PointFactory {
  /**
   * Creates a new Point instance with the specified coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   * @return a new Point instance
   */
  Point getPoint(Double x, Double y);
}
