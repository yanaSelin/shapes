package lt.esdc.shapes.factory;

import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.PointImpl;

/**
 * Factory class for creating Point instances.
 */
public class PointFactory {

  /**
   * Creates a new Point instance with the specified coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   * @return a new Point instance
   */
  public Point getPoint(Double x, Double y) {
    return new PointImpl(x, y);
  }
}
