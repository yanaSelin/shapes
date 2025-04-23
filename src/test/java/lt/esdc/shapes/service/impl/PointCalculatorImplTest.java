package lt.esdc.shapes.service.impl;

import static org.testng.Assert.assertEquals;

import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointCalculator;
import org.testng.annotations.Test;

public class PointCalculatorImplTest {
  @Test
  public void calculateDistanceBetweenSamePointsReturnsZero() {
    PointCalculator calculator = new PointCalculatorImpl();
    Point p1 = new Point(0, 0);
    assertEquals(calculator.calculateDistance(p1, p1), 0.0);
  }

  @Test
  public void calculateDistanceBetweenDifferentPointsReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculatorImpl();
    Point p1 = new Point(0, 0);
    Point p2 = new Point(3, 4);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }

  @Test
  public void calculateDistanceWithNegativeCoordinatesReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculatorImpl();
    Point p1 = new Point(-1, -1);
    Point p2 = new Point(-4, -5);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }

  @Test
  public void calculateDistanceWithFloatingPointCoordinatesReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculatorImpl();
    Point p1 = new Point(1.5, 2.5);
    Point p2 = new Point(4.5, 6.5);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }
}