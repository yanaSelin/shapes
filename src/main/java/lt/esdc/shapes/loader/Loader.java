package lt.esdc.shapes.loader;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.exeption.FailedToLoadTrianglesException;
import lt.esdc.shapes.factory.PointFactory;
import lt.esdc.shapes.factory.TriangleFactory;
import lt.esdc.shapes.io.CoordinatesReader;
import lt.esdc.shapes.validator.CoordinatesValidator;
import lt.esdc.shapes.validator.TriangleValidator;

/**
 * Service class for loading triangles from a file.
 */
public class Loader {
  private final CoordinatesValidator coordinatesValidator = new CoordinatesValidator();
  private final TriangleValidator triangleValidator = new TriangleValidator();
  private final CoordinatesParser parser = new CoordinatesParser();
  private final PointFactory pointFactory = new PointFactory();
  private final TriangleFactory triangleFactory = new TriangleFactory();

  /**
   * Converts a list of coordinates to a list of points.
   *
   * @param coordinates the list of coordinates
   * @return a list of points
   */
  private List<Point> coordinatesToPoints(List<Double> coordinates) {
    List<Point> points = new ArrayList<>();
    for (int i = 0; i < coordinates.size(); i += 2) {
      double x = coordinates.get(i);
      double y = coordinates.get(i + 1);
      points.add(pointFactory.getPoint(x, y));
    }

    return points;
  }

  /**
   * Loads triangles from a file.
   *
   * @param path the path to the file containing the coordinates
   * @return a list of triangles
   * @throws FailedToLoadTrianglesException if the triangles cannot be loaded
   */
  public List<Triangle> loadTriangles(String path) throws FailedToLoadTrianglesException {
    try (CoordinatesReader reader = new CoordinatesReader()) {
      Stream<String> lines = reader.getCoordinatesStream(path);

      return lines
            .filter(coordinatesValidator::isValidCoordinateLine)
            .map(parser::parseCoordinates)
            .map(this::coordinatesToPoints)
            .filter(triangleValidator::isValidTriangle)
            .map(triangleFactory::getTriangle)
            .toList();
    } catch (Exception e) {
      throw new FailedToLoadTrianglesException("Failed to load triangles from file: " + path, e);
    }
  }
}