package lt.esdc.shapes.repository.comparator.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.comparator.TriangleComparator;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Comparator for comparing triangles based on their perimeter.
 * This class implements the {@link TriangleComparator} interface and provides
 * a method to compare two {@link Triangle} objects based on their perimeter.
 */
public class PerimeterTriangleComparator implements TriangleComparator {

  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TrianglePerimeterComparator.
   *
   * @param triangleCalculator the triangle calculator used to calculate the perimeter of triangles
   */
  public PerimeterTriangleComparator(TriangleCalculator triangleCalculator) {
    this.triangleCalculator = triangleCalculator;
  }

  @Override
  public int compare(Triangle o1, Triangle o2) {
    double perimeter1 = triangleCalculator.calculatePerimeter(o1);
    double perimeter2 = triangleCalculator.calculatePerimeter(o2);
    return Double.compare(perimeter1, perimeter2);
  }
}
