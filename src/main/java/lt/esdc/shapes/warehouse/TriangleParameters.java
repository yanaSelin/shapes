package lt.esdc.shapes.warehouse;

/**
 * Parameters class represents the parameters of a shape, specifically its perimeter and area.
 * This class is immutable and provides methods to access the perimeter and area values.
 */
public class TriangleParameters {
  private final double perimeter;

  private final double area;

  /**
   * Constructor for Parameters.
   *
   * @param perimeter the perimeter of the shape
   * @param area      the area of the shape
   */
  public TriangleParameters(double perimeter, double area) {
    this.perimeter = perimeter;
    this.area = area;
  }

  public double getPerimeter() {
    return perimeter;
  }

  public double getArea() {
    return area;
  }

  @Override
  public String toString() {
    return "Parameters{perimeter=" + perimeter + ", area=" + area + '}';
  }
}
