package lt.esdc.shapes.service.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import lt.esdc.shapes.entity.Point;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.service.TriangleProperties;
import org.testng.annotations.Test;

public class TrianglePropertiesImplTest {
  private static TriangleProperties getTriangleProperties() {
    return new TrianglePropertiesImpl(new TriangleCalculatorImpl(new PointCalculatorImpl()));
  }

  @Test
  public void isRightAngledWithRightAngledTriangleReturnsTrue() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(1, Arrays.asList(
          new Point(0, 0),
          new Point(3, 0),
          new Point(0, 4)
    ));
    assertTrue(triangleProperties.isRightAngled(triangle));
  }

  @Test
  public void isRightAngledWithNonRightAngledTriangleReturnsFalse() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(2, Arrays.asList(
          new Point(0, 0),
          new Point(2, 2),
          new Point(4, 0)
    ));
    assertFalse(triangleProperties.isRightAngled(triangle));
  }

  @Test
  public void isIsoscelesWithIsoscelesTriangleReturnsTrue() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(3, Arrays.asList(
          new Point(0, 0),
          new Point(2, 2),
          new Point(4, 0)
    ));
    assertTrue(triangleProperties.isIsosceles(triangle));
  }

  @Test
  public void isIsoscelesWithNonIsoscelesTriangleReturnsFalse() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(4, Arrays.asList(
          new Point(0, 0),
          new Point(3, 1),
          new Point(4, 0)
    ));
    assertFalse(triangleProperties.isIsosceles(triangle));
  }

  @Test
  public void isEquilateralWithEquilateralTriangleReturnsTrue() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(5, Arrays.asList(
          new Point(0, 0),
          new Point(1, Math.sqrt(3)),
          new Point(2, 0)
    ));
    assertTrue(triangleProperties.isEquilateral(triangle));
  }

  @Test
  public void isEquilateralWithNonEquilateralTriangleReturnsFalse() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(6, Arrays.asList(
          new Point(0, 0),
          new Point(2, 2),
          new Point(4, 0)
    ));
    assertFalse(triangleProperties.isEquilateral(triangle));
  }

  @Test
  public void isAcuteAngledWithAcuteAngledTriangleReturnsTrue() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(7, Arrays.asList(
          new Point(0, 0),
          new Point(2, 3),
          new Point(4, 0)
    ));
    assertTrue(triangleProperties.isAcuteAngled(triangle));
  }

  @Test
  public void isAcuteAngledWithNonAcuteAngledTriangleReturnsFalse() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(8, Arrays.asList(
          new Point(0, 0),
          new Point(3, 0),
          new Point(0, 4)
    ));
    assertFalse(triangleProperties.isAcuteAngled(triangle));
  }

  @Test
  public void isObtuseAngledWithObtuseAngledTriangleReturnsTrue() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(9, Arrays.asList(
          new Point(0, 0),
          new Point(2, 1),
          new Point(4, 0)
    ));
    assertTrue(triangleProperties.isObtuseAngled(triangle));
  }

  @Test
  public void isObtuseAngledWithNonObtuseAngledTriangleReturnsFalse() {
    TriangleProperties triangleProperties = getTriangleProperties();
    Triangle triangle = new Triangle(10, Arrays.asList(
          new Point(0, 0),
          new Point(2, 3),
          new Point(4, 0)
    ));
    assertFalse(triangleProperties.isObtuseAngled(triangle));
  }
}