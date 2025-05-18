package lt.esdc.shapes.util;

import java.util.concurrent.atomic.AtomicLong;

/**
 * A utility class for generating unique IDs in a thread-safe manner.
 * This class uses an {@link AtomicLong} to ensure that ID generation
 * is atomic and can be safely used in multi-threaded environments.
 */
public class IdGenerator {
  private static final AtomicLong counter = new AtomicLong(1);

  /**
   * Generates a unique ID.
   * Each call to this method returns a new ID, incremented atomically.
   *
   * @return a unique long value representing the generated ID
   */
  public long generateId() {
    return counter.getAndIncrement();
  }
}
