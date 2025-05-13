package lt.esdc.shapes.observer;

/**
 * Represents an observable entity in the Observer design pattern.
 *
 * @param <T> the type of data or state being observed
 */
public interface Observable<T> {

  /**
   * Attaches an observer to this observable.
   *
   * @param observer the observer to be attached
   */
  void attach(Observer<T> observer);

  /**
   * Detaches an observer from this observable.
   *
   * @param observer the observer to be detached
   */
  void detach(Observer<T> observer);

  /**
   * Notifies all attached observers of a change in state.
   */
  void notifyObservers();
}