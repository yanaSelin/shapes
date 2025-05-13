package lt.esdc.shapes.repository.predicate.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.predicate.TrianglePredicate;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Predicate for filtering triangles based on their perimeter.
 * This class implements the {@link TrianglePredicate} interface and provides a method to test
 * if a triangle's perimeter is within a specified interval.
 */
public class PerimeterTrianglePredicate implements TrianglePredicate {
  private final TriangleCalculator triangleCalculator;

  private final double minPerimeter;

  private final double maxPerimeter;

  /**
   * Constructs a PerimeterIntervalTrianglePredicate with the specified minimum
   * and maximum perimeter.
   *
   * @param minPerimeter the minimum perimeter
   * @param maxPerimeter the maximum perimeter
   */
  public PerimeterTrianglePredicate(
        TriangleCalculator triangleCalculator, double minPerimeter, double maxPerimeter) {
    this.triangleCalculator = triangleCalculator;
    this.minPerimeter = minPerimeter;
    this.maxPerimeter = maxPerimeter;
  }

  @Override
  public boolean test(Triangle triangle) {
    double perimeter = triangleCalculator.calculatePerimeter(triangle);
    return perimeter >= minPerimeter && perimeter <= maxPerimeter;
  }
}
