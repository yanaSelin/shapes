package lt.esdc.shapes.repository.predicate.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.predicate.TrianglePredicate;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Predicate that checks if the longest side of a triangle is within a specified range.
 */
public class LongestSideTrianglePredicate implements TrianglePredicate {
  private final TriangleCalculator triangleCalculator;

  private final double minLongestSide;

  private final double maxLongestSide;

  /**
   * Constructor for LongestSideTrianglePredicate.
   *
   * @param triangleCalculator the triangle calculator used to calculate the sides of triangles
   * @param minLongestSide the minimum length of the longest side
   * @param maxLongestSide the maximum length of the longest side
   */
  public LongestSideTrianglePredicate(
        TriangleCalculator triangleCalculator, double minLongestSide, double maxLongestSide
  ) {
    this.triangleCalculator = triangleCalculator;
    this.minLongestSide = minLongestSide;
    this.maxLongestSide = maxLongestSide;
  }

  @Override
  public boolean test(Triangle triangle) {
    double longestSide = triangleCalculator.getSides(triangle)
          .stream().max(Double::compare).orElse(0.0);
    return longestSide >= minLongestSide && longestSide <= maxLongestSide;
  }
}
