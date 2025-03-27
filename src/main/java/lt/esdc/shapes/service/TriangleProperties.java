package lt.esdc.shapes.service;

import java.util.List;
import java.util.Objects;
import lt.esdc.shapes.entity.Triangle;

/**
 * Service class for determining properties of a triangle.
 */
public class TriangleProperties {
  private final TriangleCalculator triangleCalculator = new TriangleCalculator();

  /**
   * Checks if the triangle is right-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is right-angled, false otherwise
   */
  public boolean isRightAngled(Triangle triangle) {
    List<Double> sidesSquared = getSidesSquared(triangle);
    return sidesSquared.get(0) + sidesSquared.get(1) == sidesSquared.get(2)
          || sidesSquared.get(1) + sidesSquared.get(2) == sidesSquared.get(0)
          || sidesSquared.get(2) + sidesSquared.get(0) == sidesSquared.get(1);
  }

  /**
   * Checks if the triangle is isosceles.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is isosceles, false otherwise
   */
  public boolean isIsosceles(Triangle triangle) {
    List<Double> sides = triangleCalculator.getSides(triangle);
    return Objects.equals(sides.get(0), sides.get(1))
          || Objects.equals(sides.get(1), sides.get(2))
          || Objects.equals(sides.get(2), sides.get(0));
  }

  /**
   * Checks if the triangle is equilateral.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is equilateral, false otherwise
   */
  public boolean isEquilateral(Triangle triangle) {
    List<Double> sides = triangleCalculator.getSides(triangle);
    return Objects.equals(sides.get(0), sides.get(1))
          && Objects.equals(sides.get(1), sides.get(2));
  }

  /**
   * Checks if the triangle is acute-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is acute-angled, false otherwise
   */
  public boolean isAcuteAngled(Triangle triangle) {
    List<Double> sidesSquared = getSidesSquared(triangle);
    return sidesSquared.get(0) + sidesSquared.get(1) > sidesSquared.get(2)
          && sidesSquared.get(1) + sidesSquared.get(2) > sidesSquared.get(0)
          && sidesSquared.get(2) + sidesSquared.get(0) > sidesSquared.get(1);
  }

  /**
   * Checks if the triangle is obtuse-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is obtuse-angled, false otherwise
   */
  public boolean isObtuseAngled(Triangle triangle) {
    List<Double> sidesSquared = getSidesSquared(triangle);
    return sidesSquared.get(0) + sidesSquared.get(1) < sidesSquared.get(2)
          || sidesSquared.get(1) + sidesSquared.get(2) < sidesSquared.get(0)
          || sidesSquared.get(2) + sidesSquared.get(0) < sidesSquared.get(1);
  }

  private List<Double> getSidesSquared(Triangle triangle) {
    List<Double> sides = triangleCalculator.getSides(triangle);
    return sides.stream()
          .map((side) -> Math.pow(side, 2))
          .toList();
  }
}