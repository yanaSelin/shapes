package lt.esdc.shapes.service.impl;

import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.observer.Observer;
import lt.esdc.shapes.repository.TriangleRepository;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.service.TriangleService;
import lt.esdc.shapes.warehouse.TriangleParameters;
import lt.esdc.shapes.warehouse.Warehouse;

/**
 * Implementation of the TriangleService interface.
 * This class provides methods to save Triangle entities and calculate their properties.
 */
public class TriangleServiceImpl implements TriangleService {
  private final TriangleRepository repository;

  private final Observer<Triangle> observer;

  private final TriangleCalculator triangleCalculator;

  /**
   * Constructor for TriangleServiceImpl.
   *
   * @param repository        the repository used to store triangles
   * @param observer          the observer that will be notified of changes to triangles
   * @param triangleCalculator the calculator used to calculate properties of triangles
   */
  public TriangleServiceImpl(
        TriangleRepository repository,
        Observer<Triangle> observer,
        TriangleCalculator triangleCalculator) {
    this.repository = repository;
    this.observer = observer;
    this.triangleCalculator = triangleCalculator;
  }

  @Override
  public void saveTriangle(Triangle triangle) {
    triangle.attach(observer);
    repository.add(triangle);
    Warehouse warehouse = Warehouse.getInstance();
    double perimeter = triangleCalculator.calculatePerimeter(triangle);
    double area = triangleCalculator.calculateArea(triangle);
    warehouse.put(triangle.getId(), new TriangleParameters(perimeter, area));
  }
}
