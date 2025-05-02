package lt.esdc.shapes.repository.comparator.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.comparator.TriangleComparator;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Comparator for comparing triangles based on their longest side.
 * This class implements the {@link TriangleComparator} interface and provides
 * a method to compare two {@link Triangle} objects based on their longest side.
 */
public class LongestSideTriangleComparator implements TriangleComparator {

  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TriangleLongestSideComparator.
   *
   * @param triangleCalculator the triangle calculator used to calculate
   *                           the triangle's sides
   */
  public LongestSideTriangleComparator(TriangleCalculator triangleCalculator) {
    this.triangleCalculator = triangleCalculator;
  }

  @Override
  public int compare(Triangle o1, Triangle o2) {
    double longestSide1 = triangleCalculator.getSides(o1).stream()
          .mapToDouble(Double::doubleValue)
          .max()
          .orElse(0);
    double longestSide2 = triangleCalculator.getSides(o2).stream()
          .mapToDouble(Double::doubleValue)
          .max()
          .orElse(0);
    return Double.compare(longestSide1, longestSide2);
  }
}
