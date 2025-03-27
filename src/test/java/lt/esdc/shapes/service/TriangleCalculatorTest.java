package lt.esdc.shapes.service;

import static org.testng.Assert.assertEquals;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.PointImpl;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.entity.TriangleImpl;
import org.testng.annotations.Test;

public class TriangleCalculatorTest {
  @Test
  public void calculatePerimeterWithValidTriangleReturnsCorrectPerimeter() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(3, 0);
    Point c = new PointImpl(0, 4);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 12.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithCollinearPointsReturnsSumOfDistances() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(1, 1);
    Point c = new PointImpl(2, 2);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 5.656, 0.001);
  }

  @Test
  public void calculatePerimeterWithNegativeCoordinatesReturnsCorrectPerimeter() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(-1, -1);
    Point b = new PointImpl(-4, -1);
    Point c = new PointImpl(-1, -5);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 12.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithSamePointsReturnsZero() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(0, 0);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 0.0, 0.001);
  }

  @Test
  public void calculatePerimeterWithTwoSamePointsReturnsDistanceBetweenDifferentPoints() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(3, 4);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double perimeter = calculator.calculatePerimeter(triangle);
    assertEquals(perimeter, 10.0, 0.001);
  }

  @Test
  public void calculateAreaWithValidTriangleReturnsCorrectArea() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(4, 0);
    Point c = new PointImpl(0, 3);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 6.0, 0.001);
  }

  @Test
  public void calculateAreaWithCollinearPointsReturnsZero() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(1, 1);
    Point c = new PointImpl(2, 2);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void calculateAreaWithNegativeCoordinatesReturnsCorrectArea() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(-1, -1);
    Point b = new PointImpl(-4, -1);
    Point c = new PointImpl(-1, -5);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 6, 0.001);
  }

  @Test
  public void calculateAreaWithSamePointsReturnsZero() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(0, 0);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void calculateAreaWithTwoSamePointsReturnsZero() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(3, 4);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    double area = calculator.calculateArea(triangle);
    assertEquals(area, 0.0, 0.001);
  }

  @Test
  public void getTriangleSidesWithValidReturnsCorrectSides() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(3, 0);
    Point c = new PointImpl(0, 4);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(3.0, 5.0, 4.0));
  }

  @Test
  public void getSidesWithNegativeCoordinatesReturnsCorrectSides() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(-1, -1);
    Point b = new PointImpl(-4, -1);
    Point c = new PointImpl(-1, -5);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(3.0, 5.0, 4.0));
  }

  @Test
  public void getSidesWithSamePointsReturnsZeroSides() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(0, 0);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(0.0, 0.0, 0.0));
  }

  @Test
  public void getSidesWithTwoSamePointsReturnsCorrectSides() {
    TriangleCalculator calculator = new TriangleCalculator();
    Point a = new PointImpl(0, 0);
    Point b = new PointImpl(3, 4);
    Point c = new PointImpl(0, 0);
    Triangle triangle = new TriangleImpl(1, List.of(a, b, c));
    List<Double> sides = calculator.getSides(triangle);
    assertEquals(sides, List.of(5.0, 5.0, 0.0));
  }
}