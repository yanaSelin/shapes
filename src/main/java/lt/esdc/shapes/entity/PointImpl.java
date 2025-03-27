package lt.esdc.shapes.entity;

import java.util.Objects;

/**
 * Implementation of the Point interface using.
 */
public class PointImpl implements Point {
  @SuppressWarnings("checkstyle:MemberName")
  private final double x;
  @SuppressWarnings("checkstyle:MemberName")
  private final double y;

  /**
   * Constructs a PointImpl with the specified coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   */
  public PointImpl(double x, double y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Constructs a PointImpl with the specified integer coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   */
  public PointImpl(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Checks if this point is equal to another object.
   *
   * @param o the object to compare with
   * @return true if the objects are equal, false otherwise
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PointImpl point = (PointImpl) o;
    return Objects.equals(x, point.x) && Objects.equals(y, point.y);
  }

  /**
   * Returns the hash code of this point.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    return Objects.hash(x, y);
  }

  /**
   * Returns a string representation of this point.
   *
   * @return a string representation of the point
   */
  @Override
  public String toString() {
    return "Point{" + "x=" + x + ", y=" + y + '}';
  }

  @Override
  public double getX() {
    return x;
  }

  @Override
  public double getY() {
    return y;
  }
}
