package lt.esdc.shapes.service;

import java.util.List;
import lt.esdc.shapes.entity.Triangle;

/**
 * Service class for calculating properties of a triangle.
 */
public interface TriangleCalculator {
  /**
   * Calculates the lengths of the sides of a given triangle.
   *
   * @param triangle the triangle for which to calculate the side lengths
   * @return a list containing the lengths of the sides of the triangle
   */
  List<Double> getSides(Triangle triangle);

  /**
   * Calculates the perimeter of a given triangle.
   *
   * @param triangle the triangle for which to calculate the perimeter
   * @return the perimeter of the triangle
   */
  double calculatePerimeter(Triangle triangle);

  /**
   * Calculates the area of a given triangle using Heron's formula.
   *
   * @param triangle the triangle for which to calculate the area
   * @return the area of the triangle
   */
  double calculateArea(Triangle triangle);
}
