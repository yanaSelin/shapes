package lt.esdc.shapes.warehouse;

/**
 * Parameters class represents the parameters of a shape, specifically its perimeter and area.
 * This class is immutable and provides methods to access the perimeter and area values.
 */
public record TriangleParameters(double perimeter, double area) {
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Parameters{")
          .append("perimeter=").append(perimeter)
          .append(", area=").append(area)
          .append('}');
    return sb.toString();
  }
}
