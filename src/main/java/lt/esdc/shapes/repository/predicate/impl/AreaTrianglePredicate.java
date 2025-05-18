package lt.esdc.shapes.repository.predicate.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.predicate.TrianglePredicate;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Predicate for filtering triangles based on their area.
 * This class implements the {@link TrianglePredicate} interface and provides a method to test
 * if a triangle's area falls within a specified interval.
 */
public class AreaTrianglePredicate implements TrianglePredicate {
  private final TriangleCalculator triangleCalculator;

  private final double minArea;

  private final double maxArea;

  /**
   * Constructor for AreaIntervalTrianglePredicate.
   *
   * @param triangleCalculator the triangle calculator used to calculate the area of triangles
   * @param minArea the minimum area of the interval
   * @param maxArea the maximum area of the interval
   */
  public AreaTrianglePredicate(
        TriangleCalculator triangleCalculator, double minArea, double maxArea) {
    this.triangleCalculator = triangleCalculator;
    this.minArea = minArea;
    this.maxArea = maxArea;
  }

  @Override
  public boolean test(Triangle triangle) {
    double area = triangleCalculator.calculateArea(triangle);
    return area >= minArea && area <= maxArea;
  }
}
