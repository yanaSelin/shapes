package lt.esdc.shapes.entity;

import java.util.Objects;

/**
 * Represents a point in a 2D space with x and y coordinates.
 * This class is immutable and provides methods to access the coordinates.
 */
public class Point {
  @SuppressWarnings("checkstyle:MemberName")
  private final double x;

  @SuppressWarnings("checkstyle:MemberName")
  private final double y;

  /**
   * Constructs a Point with the specified coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   */
  public Point(double x, double y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Constructs a Point with the specified integer coordinates.
   *
   * @param x the x-coordinate of the point
   * @param y the y-coordinate of the point
   */
  public Point(int x, int y) {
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
    Point point = (Point) o;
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

  public double getX() {
    return x;
  }

  public double getY() {
    return y;
  }
}
