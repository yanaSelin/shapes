package lt.esdc.shapes.service;

import java.util.List;
import lt.esdc.shapes.entity.Point;

/**
 * Service class for validating points.
 */
public class PointProperties {

  /**
   * Checks if three points are collinear.
   *
   * @param a the first point
   * @param b the second point
   * @param c the third point
   * @return true if the points are collinear, false otherwise
   */
  private boolean isCollinear(Point a, Point b, Point c) {
    if (a.equals(b) || a.equals(c) || b.equals(c)) {
      return true;
    }

    return (c.getX() - a.getX()) / (b.getX() - a.getX())
          == (c.getY() - a.getY()) / (b.getY() - a.getY());
  }

  /**
   * Checks if a list of points are collinear.
   *
   * @param points the list of points
   * @return true if the points are collinear, false otherwise
   */
  public boolean isCollinear(List<Point> points) {
    if (points.size() < 3) {
      return true;
    }

    for (int i = 0; i < points.size() - 2; i += 1) {
      Point a = points.get(i);
      Point b = points.get(i + 1);
      Point c = points.get(i + 2);

      if (!isCollinear(a, b, c)) {
        return false;
      }
    }

    return true;
  }
}
