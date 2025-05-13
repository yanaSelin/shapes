package lt.esdc.shapes.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lt.esdc.shapes.observer.Observable;
import lt.esdc.shapes.observer.Observer;

/**
 * The Triangle class represents a triangle shape with a unique identifier and a list of vertices.
 * It implements the Observable interface to allow observers to be notified of changes.
 */
public class Triangle implements Observable<Triangle> {
  private final List<Observer<Triangle>> observers = new ArrayList<>();

  private final long id;

  private List<Point> vertices;

  /**
   * Constructs a Triangle with the specified id and vertices.
   *
   * @param id       the unique identifier of the triangle
   * @param vertices the list of vertices of the triangle
   */
  public Triangle(long id, List<Point> vertices) {
    this.id = id;
    this.vertices = vertices;
  }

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

  @Override
  public int hashCode() {
    return Objects.hash(id, vertices);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Triangle{")
          .append("id=").append(id)
          .append(", vertices=").append(vertices)
          .append('}');
    return sb.toString();
  }

  public List<Point> getVertices() {
    return vertices;
  }

  /**
   * Sets the vertices of the triangle and notifies observers of the change.
   *
   * @param vertices the new list of vertices
   */
  public void setVertices(List<Point> vertices) {
    this.vertices = vertices;
    this.notifyObservers();
  }

  public long getId() {
    return id;
  }

  @Override
  public void attach(Observer<Triangle> observer) {
    observers.add(observer);
  }

  @Override
  public void detach(Observer<Triangle> observer) {
    observers.remove(observer);
  }

  @Override
  public void notifyObservers() {
    observers.forEach(observer -> observer.update(this));
  }
}
