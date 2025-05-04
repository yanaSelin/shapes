package lt.esdc.shapes.observer.impl;

import static org.mockito.Mockito.when;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

import java.util.List;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleCalculator;
import lt.esdc.shapes.warehouse.TriangleParameters;
import lt.esdc.shapes.warehouse.Warehouse;
import org.mockito.Mock;
import org.mockito.testng.MockitoTestNGListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MockitoTestNGListener.class)
public class TriangleObserverImplTest {

  @Mock
  private TriangleCalculator calculator;

  private TriangleObserverImpl observer;

  private Warehouse warehouse;

  @BeforeMethod
  public void setUp() {
    observer = new TriangleObserverImpl(calculator);
    warehouse = Warehouse.getInstance();
    warehouse.clear();
  }

  @Test
  public void testUpdate() {
    Triangle triangle = createTriangle(1L);
    double expectedPerimeter = 12.0;
    double expectedArea = 6.0;

    when(calculator.calculatePerimeter(triangle)).thenReturn(expectedPerimeter);
    when(calculator.calculateArea(triangle)).thenReturn(expectedArea);

    observer.update(triangle);

    TriangleParameters parameters = warehouse.get(triangle.getId());
    assertNotNull(parameters, "Parameters should be stored in warehouse");
    assertEquals(parameters.getPerimeter(), expectedPerimeter, 0.001);
    assertEquals(parameters.getArea(), expectedArea, 0.001);
  }

  @Test
  public void testUpdateMultipleTriangles() {
    Triangle triangle1 = createTriangle(1L);
    Triangle triangle2 = createTriangle(2L);

    double expectedPerimeter1 = 10.0;
    double expectedArea1 = 5.0;
    double expectedPerimeter2 = 20.0;
    double expectedArea2 = 15.0;

    when(calculator.calculatePerimeter(triangle1)).thenReturn(expectedPerimeter1);
    when(calculator.calculateArea(triangle1)).thenReturn(expectedArea1);
    when(calculator.calculatePerimeter(triangle2)).thenReturn(expectedPerimeter2);
    when(calculator.calculateArea(triangle2)).thenReturn(expectedArea2);

    observer.update(triangle1);
    observer.update(triangle2);

    TriangleParameters parameters1 = warehouse.get(1L);
    TriangleParameters parameters2 = warehouse.get(2L);

    assertEquals(parameters1.getPerimeter(), expectedPerimeter1, 0.001);
    assertEquals(parameters1.getArea(), expectedArea1, 0.001);

    assertEquals(parameters2.getPerimeter(), expectedPerimeter2, 0.001);
    assertEquals(parameters2.getArea(), expectedArea2, 0.001);
  }

  private Triangle createTriangle(long id) {
    return new Triangle(id, List.of(
          new Point(0, 0),
          new Point(0, 3),
          new Point(4, 0)
    ));
  }
}
