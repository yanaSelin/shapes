package lt.esdc.shapes.repository.predicate.impl;

import lt.esdc.shapes.repository.predicate.TrianglePredicate;

/**
 * Predicate for filtering triangles based on a specified ID interval.
 * This class implements the {@link TrianglePredicate} interface and provides a method to test
 * if a triangle's ID falls within a specified range.
 */
public class IdTrianglePredicate implements TrianglePredicate {
  private final long minId;

  private final long maxId;

  /**
   * Constructor for IdIntervalTrianglePredicate.
   *
   * @param minId the minimum ID of the interval
   * @param maxId the maximum ID of the interval
   */
  public IdTrianglePredicate(long minId, long maxId) {
    this.minId = minId;
    this.maxId = maxId;
  }

  @Override
  public boolean test(lt.esdc.shapes.entity.Triangle triangle) {
    return triangle.getId() >= minId && triangle.getId() <= maxId;
  }
}
