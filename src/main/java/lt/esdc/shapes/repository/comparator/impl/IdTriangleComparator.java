package lt.esdc.shapes.repository.comparator.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.repository.comparator.TriangleComparator;

/**
 * Comparator for comparing triangles based on their ID.
 * This class implements the {@link TriangleComparator} interface and provides a method to compare
 * two triangles based on their ID.
 */
public class IdTriangleComparator implements TriangleComparator {
  @Override
  public int compare(Triangle o1, Triangle o2) {
    return Long.compare(o1.getId(), o2.getId());
  }
}
