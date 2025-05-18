package lt.esdc.shapes.factory.impl;

import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.factory.PointFactory;

/**
 * Factory class for creating Point instances.
 */
public class PointFactoryImpl implements PointFactory {
  @Override
  public Point getPoint(Double x, Double y) {
    return new Point(x, y);
  }
}
