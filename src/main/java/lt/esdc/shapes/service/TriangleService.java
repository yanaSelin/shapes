package lt.esdc.shapes.service;

import lt.esdc.shapes.entity.Triangle;

/**
 * Service interface for managing Triangle entities.
 * Provides methods for saving Triangle objects.
 */
public interface TriangleService {

  /**
   * Saves the given Triangle entity.
   *
   * @param triangle the Triangle object to be saved
   */
  void saveTriangle(Triangle triangle);
}
