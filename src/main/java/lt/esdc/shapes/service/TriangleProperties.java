package lt.esdc.shapes.service;

import lt.esdc.shapes.entity.Triangle;

/**
 * Service class for determining properties of a triangle.
 */
public interface TriangleProperties {
  /**
   * Checks if the triangle is right-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is right-angled, false otherwise
   */
  boolean isRightAngled(Triangle triangle);

  /**
   * Checks if the triangle is isosceles.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is isosceles, false otherwise
   */
  boolean isIsosceles(Triangle triangle);

  /**
   * Checks if the triangle is equilateral.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is equilateral, false otherwise
   */
  boolean isEquilateral(Triangle triangle);

  /**
   * Checks if the triangle is acute-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is acute-angled, false otherwise
   */
  boolean isAcuteAngled(Triangle triangle);

  /**
   * Checks if the triangle is obtuse-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is obtuse-angled, false otherwise
   */
  boolean isObtuseAngled(Triangle triangle);
}
