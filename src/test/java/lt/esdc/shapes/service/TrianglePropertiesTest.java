package lt.esdc.shapes.service;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import lt.esdc.shapes.entity.PointImpl;
import lt.esdc.shapes.entity.Triangle;
import lt.esdc.shapes.entity.TriangleImpl;
import org.testng.annotations.Test;


public class TrianglePropertiesTest {

  private final TriangleProperties triangleProperties = new TriangleProperties();

  @Test
  public void isRightAngledWithRightAngledTriangleReturnsTrue() {
    Triangle triangle = new TriangleImpl(1, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(3, 0),
          new PointImpl(0, 4)
    ));
    assertTrue(triangleProperties.isRightAngled(triangle));
  }

  @Test
  public void isRightAngledWithNonRightAngledTriangleReturnsFalse() {
    Triangle triangle = new TriangleImpl(2, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 2),
          new PointImpl(4, 0)
    ));
    assertFalse(triangleProperties.isRightAngled(triangle));
  }

  @Test
  public void isIsoscelesWithIsoscelesTriangleReturnsTrue() {
    Triangle triangle = new TriangleImpl(3, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 2),
          new PointImpl(4, 0)
    ));
    assertTrue(triangleProperties.isIsosceles(triangle));
  }

  @Test
  public void isIsoscelesWithNonIsoscelesTriangleReturnsFalse() {
    Triangle triangle = new TriangleImpl(4, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(3, 1),
          new PointImpl(4, 0)
    ));
    assertFalse(triangleProperties.isIsosceles(triangle));
  }

  @Test
  public void isEquilateralWithEquilateralTriangleReturnsTrue() {
    Triangle triangle = new TriangleImpl(5, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(1, Math.sqrt(3)),
          new PointImpl(2, 0)
    ));
    assertTrue(triangleProperties.isEquilateral(triangle));
  }

  @Test
  public void isEquilateralWithNonEquilateralTriangleReturnsFalse() {
    Triangle triangle = new TriangleImpl(6, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 2),
          new PointImpl(4, 0)
    ));
    assertFalse(triangleProperties.isEquilateral(triangle));
  }

  @Test
  public void isAcuteAngledWithAcuteAngledTriangleReturnsTrue() {
    Triangle triangle = new TriangleImpl(7, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 3),
          new PointImpl(4, 0)
    ));
    assertTrue(triangleProperties.isAcuteAngled(triangle));
  }

  @Test
  public void isAcuteAngledWithNonAcuteAngledTriangleReturnsFalse() {
    Triangle triangle = new TriangleImpl(8, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(3, 0),
          new PointImpl(0, 4)
    ));
    assertFalse(triangleProperties.isAcuteAngled(triangle));
  }

  @Test
  public void isObtuseAngledWithObtuseAngledTriangleReturnsTrue() {
    Triangle triangle = new TriangleImpl(9, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 1),
          new PointImpl(4, 0)
    ));
    assertTrue(triangleProperties.isObtuseAngled(triangle));
  }

  @Test
  public void isObtuseAngledWithNonObtuseAngledTriangleReturnsFalse() {
    Triangle triangle = new TriangleImpl(10, Arrays.asList(
          new PointImpl(0, 0),
          new PointImpl(2, 3),
          new PointImpl(4, 0)
    ));
    assertFalse(triangleProperties.isObtuseAngled(triangle));
  }
}