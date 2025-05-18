package lt.esdc.shapes.validator.impl;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointProperties;
import lt.esdc.shapes.validator.TriangleValidator;

/**
 * Implementation of the TriangleValidator interface.
 * This class provides functionality to validate if a given set of points forms a valid triangle.
 */
public class TriangleValidatorImpl implements TriangleValidator {
  private final PointProperties pointProperties;

  /**
   * Constructs a TriangleValidatorImpl with the specified PointProperties implementation.
   *
   * @param pointProperties an implementation of the PointProperties interface
   *                        used to perform operations on points
   */
  public TriangleValidatorImpl(PointProperties pointProperties) {
    this.pointProperties = pointProperties;
  }

  /**
   * Checks if the given list of points forms a valid triangle.
   *
   * @param points the list of points representing the vertices of the triangle
   * @return true if the points form a valid triangle, false otherwise
   */
  @Override
  public boolean isValidTriangle(List<Point> points) {
    return !pointProperties.isCollinear(points);
  }
}
