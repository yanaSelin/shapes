package lt.esdc.shapes.entity;

import java.util.List;
import java.util.Objects;

/**
 * Implementation of the Triangle interface.
 */
public class Triangle {
  private final long id;

  private final List<Point> vertices;

  /**
   * Constructs a TriangleImpl with the specified id and vertices.
   *
   * @param id       the unique identifier of the triangle
   * @param vertices the list of vertices of the triangle
   */
  public Triangle(long id, List<Point> vertices) {
    this.id = id;
    this.vertices = vertices;
  }

  /**
   * Checks if this triangle is equal to another object.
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
    Triangle triangle = (Triangle) o;
    return Objects.equals(id, triangle.id)
          && Objects.equals(vertices, triangle.vertices);
  }

  /**
   * Returns the hash code of this triangle.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    return Objects.hash(id, vertices);
  }

  /**
   * Returns a string representation of this triangle.
   *
   * @return a string representation of the triangle
   */
  @Override
  public String toString() {
    return "Triangle{" + "id=" + id + ", vertices=" + vertices + '}';
  }

  /**
   * Returns the list of vertices of the triangle.
   *
   * @return the list of vertices
   */
  public List<Point> getVertices() {
    return vertices;
  }

  /**
   * Returns the id of the triangle.
   *
   * @return the id
   */
  public long getId() {
    return id;
  }
}