package lt.esdc.shapes.observer;

/**
 * Observer interface for the Observer design pattern.
 * This interface defines a method to update the observer with new data.
 *
 * @param <T> the type of object to be observed
 */
public interface Observer<T> {
  /**
   * Update the observer with new data.
   *
   * @param obj the object to be observed
   */
  void update(T obj);
}
