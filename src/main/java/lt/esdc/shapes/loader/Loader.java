package lt.esdc.shapes.loader;

import java.util.ArrayList;
import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.exception.FailedToLoadTrianglesException;
import lt.esdc.shapes.exception.InvalidCoordinatesException;
import lt.esdc.shapes.exception.InvalidSourceFileException;
import lt.esdc.shapes.factory.PointFactory;
import lt.esdc.shapes.factory.TriangleFactory;
import lt.esdc.shapes.io.CoordinatesReader;
import lt.esdc.shapes.observer.Observer;
import lt.esdc.shapes.parser.CoordinatesParser;
import lt.esdc.shapes.repository.TriangleRepository;
import lt.esdc.shapes.validator.CoordinatesValidator;
import lt.esdc.shapes.validator.TriangleValidator;

/**
 * The Loader class is responsible for loading triangles from a file.
 * It validates the coordinates, parses them, and creates Triangle objects.
 * It also notifies an observer when a triangle is loaded.
 */
public class Loader {
  private final CoordinatesValidator coordinatesValidator;

  private final TriangleValidator triangleValidator;

  private final CoordinatesParser parser;

  private final PointFactory pointFactory;

  private final TriangleFactory triangleFactory;

  private final CoordinatesReader reader;

  private final TriangleRepository repository;

  private final Observer<Triangle> observer;

  /**
   * Constructs a Loader instance with the required dependencies.
   *
   * @param coordinatesValidator the validator for coordinate lines
   * @param triangleValidator the validator for triangles
   * @param parser the parser for coordinate lines
   * @param pointFactory the factory for creating Point objects
   * @param triangleFactory the factory for creating Triangle objects
   * @param reader the reader for reading coordinate lines from a file
   * @param repository the repository to store triangles
   * @param observer the observer to track changes in triangles
   */
  public Loader(CoordinatesValidator coordinatesValidator,
                TriangleValidator triangleValidator,
                CoordinatesParser parser,
                PointFactory pointFactory,
                TriangleFactory triangleFactory,
                CoordinatesReader reader,
                TriangleRepository repository,
                Observer<Triangle> observer) {
    this.coordinatesValidator = coordinatesValidator;
    this.triangleValidator = triangleValidator;
    this.parser = parser;
    this.pointFactory = pointFactory;
    this.triangleFactory = triangleFactory;
    this.reader = reader;
    this.repository = repository;
    this.observer = observer;
  }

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
   * @throws FailedToLoadTrianglesException if the triangles cannot be loaded
   */
  public void loadTriangles(String path) throws FailedToLoadTrianglesException {
    try {
      reader.getCoordinatesLines(path).stream()
            .filter(coordinatesValidator::isValidCoordinateLine)
            .map(parser::parseCoordinates)
            .map(this::coordinatesToPoints)
            .filter(triangleValidator::isValidTriangle)
            .map(triangleFactory::getTriangle)
            .forEach((triangle) -> {
              triangle.attach(observer);
              repository.add(triangle);
            });
    } catch (InvalidCoordinatesException | InvalidSourceFileException e) {
      throw new FailedToLoadTrianglesException("Failed to load triangles from file: " + path, e);
    }
  }
}