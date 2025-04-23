package lt.esdc.shapes.service.impl;

import java.util.List;
import java.util.Objects;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.service.TriangleProperties;

/**
 * Service class for determining properties of a triangle.
 */
public class TrianglePropertiesImpl implements TriangleProperties {
  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TrianglePropertiesImpl.
   *
   * @param triangleCalculator the calculator used to retrieve triangle sides
   */
  public TrianglePropertiesImpl(TriangleCalculator triangleCalculator) {
    this.triangleCalculator = triangleCalculator;
  }

  /**
   * Checks if the triangle is right-angled.
   *
   * @param triangle the triangle to check
   * @return true if the triangle is right-angled, false otherwise
   */
  @Override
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
  @Override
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
  @Override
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
  @Override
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
  @Override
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