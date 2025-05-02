package lt.esdc.shapes.repository.predicate.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.predicate.TrianglePredicate;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * This class implements the TrianglePredicate interface and checks
 * if a triangle's distance from the origin is within a specified range.
 */
public class DistanceFromOriginTrianglePredicate implements TrianglePredicate {
  private final TriangleCalculator triangleCalculator;

  private final double minDistance;

  private final double maxDistance;

  /**
   * Constructor for DistanceFromOriginTrianglePredicate.
   *
   * @param triangleCalculator the triangle calculator used to calculate
   *                           the distance from the origin
   * @param minDistance the minimum distance from the origin
   * @param maxDistance the maximum distance from the origin
   */
  public DistanceFromOriginTrianglePredicate(
        TriangleCalculator triangleCalculator, double minDistance, double maxDistance) {
    this.triangleCalculator = triangleCalculator;
    this.minDistance = minDistance;
    this.maxDistance = maxDistance;
  }

  @Override
  public boolean test(Triangle triangle) {
    double distance = triangleCalculator.calculateDistanceFromOrigin(triangle);
    return distance >= minDistance && distance <= maxDistance;
  }
}
