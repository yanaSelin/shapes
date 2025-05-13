package lt.esdc.shapes.repository.predicate;

import java.util.function.Predicate;
import lt.esdc.shapes.entity.Triangle;

/**
 * Predicate interface for filtering triangles.
 * This interface extends the {@link Predicate} interface and is used to define custom conditions
 * for filtering triangles in a collection.
 */
public interface TrianglePredicate extends Predicate<Triangle> {
}
