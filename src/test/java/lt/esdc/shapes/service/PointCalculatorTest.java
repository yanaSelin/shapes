package lt.esdc.shapes.service;

import static org.testng.Assert.assertEquals;

import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.PointImpl;
import org.testng.annotations.Test;

public class PointCalculatorTest {
  @Test
  public void calculateDistanceBetweenSamePointsReturnsZero() {
    PointCalculator calculator = new PointCalculator();
    Point p1 = new PointImpl(0, 0);
    assertEquals(calculator.calculateDistance(p1, p1), 0.0);
  }

  @Test
  public void calculateDistanceBetweenDifferentPointsReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculator();
    Point p1 = new PointImpl(0, 0);
    Point p2 = new PointImpl(3, 4);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }

  @Test
  public void calculateDistanceWithNegativeCoordinatesReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculator();
    Point p1 = new PointImpl(-1, -1);
    Point p2 = new PointImpl(-4, -5);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }

  @Test
  public void calculateDistanceWithFloatingPointCoordinatesReturnsCorrectDistance() {
    PointCalculator calculator = new PointCalculator();
    Point p1 = new PointImpl(1.5, 2.5);
    Point p2 = new PointImpl(4.5, 6.5);
    assertEquals(calculator.calculateDistance(p1, p2), 5.0);
  }
}