package lt.esdc.shapes.observer.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.observer.Observer;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.warehouse.TriangleParameters;
import lt.esdc.shapes.warehouse.Warehouse;

/**
 * Observer implementation for the Triangle entity.
 * This class implements the {@link Observer} interface and updates the warehouse with the perimeter
 * and area of the triangle whenever it is notified of a change.
 */
public class TriangleObserverImpl implements Observer<Triangle> {
  private final TriangleCalculator calculator;

  /**
   * Constructor for TriangleObserverImpl.
   *
   * @param calculator the calculator used to calculate the perimeter and area of the triangle
   */
  public TriangleObserverImpl(TriangleCalculator calculator) {
    this.calculator = calculator;
  }

  @Override
  public void update(Triangle triangle) {
    double perimeter = calculator.calculatePerimeter(triangle);
    double area = calculator.calculateArea(triangle);
    long key = triangle.getId();
    Warehouse warehouse = Warehouse.getInstance();
    warehouse.put(key, new TriangleParameters(perimeter, area));
  }
}
