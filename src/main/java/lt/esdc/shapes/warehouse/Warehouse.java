package lt.esdc.shapes.warehouse;

import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Warehouse class is a singleton that stores the parameters of triangles.
 * It provides methods to get and put triangle parameters in the warehouse.
 */
public class Warehouse {
  private static Warehouse instance;

  private final Map<Long, TriangleParameters> storage = new HashMap<>();

  private Warehouse() {
    // Private constructor to prevent instantiation
  }

  /**
   * Returns the singleton instance of the Warehouse.
   *
   * @return the singleton instance of the Warehouse
   */
  public static synchronized Warehouse getInstance() {
    if (instance == null) {
      instance = new Warehouse();
    }
    return instance;
  }

  /**
   * Returns the parameters of a triangle given its ID.
   *
   * @param key the ID of the triangle
   * @return the parameters of the triangle
   */
  public TriangleParameters get(long key) {
    return storage.get(key);
  }

  /**
   * Puts the parameters of a triangle into the warehouse.
   *
   * @param key   the ID of the triangle
   * @param value the parameters of the triangle
   * @return the previous value associated with the key, or null if there was no mapping for the key
   */
  public TriangleParameters put(long key, TriangleParameters value) {
    return storage.put(key, value);
  }

  /**
   * Clears the warehouse by removing all stored parameters.
   */
  public void clear() {
    storage.clear();
  }

  @Override
  public String toString() {
    return new StringJoiner(", ", Warehouse.class.getSimpleName() + "[", "]")
          .add("storage=" + storage)
          .toString();
  }
}
