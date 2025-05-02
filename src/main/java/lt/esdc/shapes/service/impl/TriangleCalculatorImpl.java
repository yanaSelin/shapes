package lt.esdc.shapes.service.impl;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.PointCalculator;
import lt.esdc.shapes.service.TriangleCalculator;

/**
 * Service class for calculating properties of a triangle.
 * Implements the TriangleCalculator interface and provides methods
 * to calculate the sides, perimeter, and area of a triangle.
 */
public class TriangleCalculatorImpl implements TriangleCalculator {
  private final PointCalculator pointCalculator;

  /**
   * Constructor for TriangleCalculatorImpl.
   *
   * @param pointCalculator an instance of PointCalculator
   *                        used to calculate distances between points
   */
  public TriangleCalculatorImpl(PointCalculator pointCalculator) {
    this.pointCalculator = pointCalculator;
  }

  /**
   * Calculates the lengths of the sides of a given triangle.
   *
   * @param triangle the triangle for which to calculate the side lengths
   * @return a list containing the lengths of the sides of the triangle
   */
  @Override
  public List<Double> getSides(Triangle triangle) {
    List<Point> points = triangle.getVertices();
    double a = pointCalculator.calculateDistance(points.get(0), points.get(1));
    double b = pointCalculator.calculateDistance(points.get(1), points.get(2));
    double c = pointCalculator.calculateDistance(points.get(2), points.get(0));

    return List.of(a, b, c);
  }

  /**
   * Calculates the perimeter of a triangle given the lengths of its sides.
   *
   * @param sides a list containing the lengths of the sides of the triangle
   * @return the perimeter of the triangle
   */
  private double calculatePerimeter(List<Double> sides) {
    return sides.stream().mapToDouble(Double::doubleValue).sum();
  }

  /**
   * Calculates the perimeter of a given triangle.
   *
   * @param triangle the triangle for which to calculate the perimeter
   * @return the perimeter of the triangle
   */
  @Override
  public double calculatePerimeter(Triangle triangle) {
    List<Double> sides = getSides(triangle);

    return calculatePerimeter(sides);
  }

  /**
   * Calculates the area of a given triangle using Heron's formula.
   *
   * @param triangle the triangle for which to calculate the area
   * @return the area of the triangle
   */
  @Override
  public double calculateArea(Triangle triangle) {
    List<Double> sides = getSides(triangle);
    double p = calculatePerimeter(sides) / 2.0;

    return Math.sqrt(sides.stream()
          .map((side) -> p - side)
          .reduce(p, (acc, num) -> acc * num));
  }

  private Point getCentroid(Triangle triangle) {
    List<Point> points = triangle.getVertices();
    double x = points.stream().mapToDouble(Point::getX).sum() / 3;
    double y = points.stream().mapToDouble(Point::getY).sum() / 3;

    return new Point(x, y);
  }

  @Override
  public double calculateDistanceFromOrigin(Triangle triangle) {
    Point centroid = getCentroid(triangle);
    return Math.sqrt(centroid.getX() * centroid.getX()
          + centroid.getY() * centroid.getY());
  }
}
