package lt.esdc.shapes.service;

import lt.esdc.shapes.entity.Point;

/**
 * Service class for performing calculations on points.
 */
public interface PointCalculator {
  /**
   * Calculates the distance between two points.
   *
   * @param p1 the first point
   * @param p2 the second point
   * @return the distance between the two points
   */
  double calculateDistance(Point p1, Point p2);
}
