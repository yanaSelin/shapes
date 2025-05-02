package lt.esdc.shapes.service.impl;

import static org.testng.Assert.assertEquals;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleCalculator;
import org.testng.annotations.Test;

public class TriangleCalculatorImplTest {
  private static TriangleCalculator getTriangleCalculator() {
    return new TriangleCalculatorImpl(new PointCalculatorImpl());
  }

  @Test
  public void calculatePerimeterWithValidTriangleReturnsCorrectPerimeter() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(3, 0);
    Point c = new Point(0, 4);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 12.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithCollinearPointsReturnsSumOfDistances() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 5.656, 0.001);
  }

  @Test
  public void calculatePerimeterWithNegativeCoordinatesReturnsCorrectPerimeter() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(-1, -1);
    Point b = new Point(-4, -1);
    Point c = new Point(-1, -5);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 12.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithSamePointsReturnsZero() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(0, 0);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 0.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithTwoSamePointsReturnsDistanceBetweenDifferentPoints() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(3, 4);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 10.0, 0.001);
  }

  @Test
  public void calculateAreaWithValidTriangleReturnsCorrectArea() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(4, 0);
    Point c = new Point(0, 3);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 6.0, 0.001);
  }

  @Test
  public void calculateAreaWithCollinearPointsReturnsZero() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(1, 1);
    Point c = new Point(2, 2);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void calculateAreaWithNegativeCoordinatesReturnsCorrectArea() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(-1, -1);
    Point b = new Point(-4, -1);
    Point c = new Point(-1, -5);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 6, 0.001);
  }

  @Test
  public void calculateAreaWithSamePointsReturnsZero() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(0, 0);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void calculateAreaWithTwoSamePointsReturnsZero() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(3, 4);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void getTriangleSidesWithValidReturnsCorrectSides() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(3, 0);
    Point c = new Point(0, 4);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(3.0, 5.0, 4.0));
  }

  @Test
  public void getSidesWithNegativeCoordinatesReturnsCorrectSides() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(-1, -1);
    Point b = new Point(-4, -1);
    Point c = new Point(-1, -5);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(3.0, 5.0, 4.0));
  }

  @Test
  public void getSidesWithSamePointsReturnsZeroSides() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(0, 0);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(0.0, 0.0, 0.0));
  }

  @Test
  public void getSidesWithTwoSamePointsReturnsCorrectSides() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(3, 4);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(5.0, 5.0, 0.0));
  }

  @Test
  public void calculateDistanceFromOriginWithValidTriangleReturnsCorrectDistance() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(0, 0);
    Point b = new Point(6, 0);
    Point c = new Point(0, 8);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double distance = calculator.calculateDistanceFromOrigin(triangle);
    assertEquals(distance, 4.0, 0.001);
  }

  @Test
  public void calculateDistanceFromOriginWithNegativeCoordinatesReturnsCorrectDistance() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(-3, -3);
    Point b = new Point(-6, -3);
    Point c = new Point(-3, -6);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double distance = calculator.calculateDistanceFromOrigin(triangle);
    assertEquals(distance, 4.242, 0.001);
  }

  @Test
  public void calculateDistanceFromOriginWithCentroidAtOriginReturnsZero() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(-1, 1);
    Point b = new Point(1, -1);
    Point c = new Point(0, 0);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double distance = calculator.calculateDistanceFromOrigin(triangle);
    assertEquals(distance, 0.0, 0.001);
  }

  @Test
  public void calculateDistanceFromOriginWithSamePointsReturnsCorrectDistance() {
    TriangleCalculator calculator = getTriangleCalculator();
    Point a = new Point(3, 4);
    Point b = new Point(3, 4);
    Point c = new Point(3, 4);
    Triangle triangle = new Triangle(1, List.of(a, b, c));
    double distance = calculator.calculateDistanceFromOrigin(triangle);
    assertEquals(distance, 5.0, 0.001);
  }
}