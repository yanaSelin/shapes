package lt.esdc.shapes.repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import lt.esdc.shapes.entity.Triangle;

/**
 * Repository for storing and managing Triangle objects.
 */
public class TriangleRepository {
  private final List<Triangle> triangles = new ArrayList<>();

  /**
   * Adds a triangle to the repository.
   *
   * @param triangle the triangle to add
   * @return true if the triangle was added successfully, false otherwise
   */
  public boolean add(Triangle triangle) {
    return triangles.add(triangle);
  }

  /**
   * Retrieves all triangles from the repository.
   *
   * @return the list of triangles
   */
  public List<Triangle> getAll() {
    return new ArrayList<>(triangles);
  }

  /**
   * Removes all triangles from the repository.
   */
  public void clear() {
    triangles.clear();
  }

  /**
   * Removes a triangle from the repository by its index.
   *
   * @param index the index of the triangle to remove
   * @return the removed triangle
   */
  public Triangle remove(int index) {
    return triangles.remove(index);
  }

  /**
   * Removes a triangle from the repository.
   *
   * @param triangle the triangle to remove
   * @return true if the triangle was removed successfully, false otherwise
   */
  public boolean remove(Triangle triangle) {
    return triangles.remove(triangle);
  }

  /**
   * Sorts the triangles in the repository using the provided comparator.
   *
   * @param comparator the comparator to use for sorting
   * @return the sorted list of triangles
   */
  public List<Triangle> sort(Comparator<Triangle> comparator) {
    return triangles.stream()
          .sorted(comparator)
          .toList();
  }

  /**
   * Queries the triangles in the repository using the provided predicate.
   *
   * @param predicate the predicate to use for querying
   * @return the list of triangles that match the predicate
   */
  public List<Triangle> query(Predicate<Triangle> predicate) {
    return triangles.stream()
          .filter(predicate)
          .toList();
  }
}
