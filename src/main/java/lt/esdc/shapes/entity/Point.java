package lt.esdc.shapes.entity;

/**
 * Represents a point in a 2D space with x and y coordinates.
 * This class is immutable and provides methods to access the coordinates.
 */
public record Point(double x, double y) {
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Point{")
          .append("x=").append(x)
          .append(", y=").append(y)
          .append('}');
    return sb.toString();
  }
}
