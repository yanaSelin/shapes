package lt.esdc.shapes.service.impl;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointProperties;

/**
 * Service class for validating points.
 */
public class PointPropertiesImpl implements PointProperties {

  /**
   * Checks if a list of points are collinear.
   *
   * @param points the list of points
   * @return true if the points are collinear, false otherwise
   */
  @Override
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
