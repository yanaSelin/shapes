package lt.esdc.shapes.repository.comparator.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.comparator.TriangleComparator;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Comparator for comparing triangles based on their distance from the origin.
 * This class implements the {@link TriangleComparator} interface and provides
 * a method to compare two {@link Triangle} objects based on their distance from the origin.
 */
public class DistanceFromOriginTriangleComparator implements TriangleComparator {

  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TriangleDistanceFromOriginComparator.
   *
   * @param triangleCalculator the triangle calculator used to calculate
   *                           the distance from the origin
   */
  public DistanceFromOriginTriangleComparator(TriangleCalculator triangleCalculator) {
    this.triangleCalculator = triangleCalculator;
  }

  @Override
  public int compare(Triangle o1, Triangle o2) {
    double distance1 = triangleCalculator.calculateDistanceFromOrigin(o1);
    double distance2 = triangleCalculator.calculateDistanceFromOrigin(o2);
    return Double.compare(distance1, distance2);
  }
}
