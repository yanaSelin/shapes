package lt.esdc.shapes.repository.comparator.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.comparator.TriangleComparator;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Comparator for comparing triangles based on their area.
 * This class implements the {@link TriangleComparator} interface and provides a method to compare
 * two triangles based on their area.
 */
public class AreaTriangleComparator implements TriangleComparator {

  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TriangleAreaComparator.
   *
   * @param triangleCalculator the triangle calculator used to calculate the area of triangles
   */
  public AreaTriangleComparator(TriangleCalculator triangleCalculator) {
    this.triangleCalculator = triangleCalculator;
  }

  @Override
  public int compare(Triangle o1, Triangle o2) {
    double area1 = triangleCalculator.calculateArea(o1);
    double area2 = triangleCalculator.calculateArea(o2);
    return Double.compare(area1, area2);
  }
}
