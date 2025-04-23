package lt.esdc.shapes.service.impl;

import java.math.BigDecimal;
import java.math.MathContext;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.service.PointCalculator;

/**
 * Service class for performing calculations on points.
 */
public class PointCalculatorImpl implements PointCalculator {

  /**
   * Calculates the distance between two points.
   *
   * @param p1 the first point
   * @param p2 the second point
   * @return the distance between the two points
   */
  public double calculateDistance(Point p1, Point p2) {
    BigDecimal dx = BigDecimal.valueOf(p2.getX()).subtract(BigDecimal.valueOf(p1.getX()));
    BigDecimal dy = BigDecimal.valueOf(p2.getY()).subtract(BigDecimal.valueOf(p1.getY()));
    return dx.multiply(dx).add(dy.multiply(dy)).sqrt(MathContext.DECIMAL64).doubleValue();
  }

}