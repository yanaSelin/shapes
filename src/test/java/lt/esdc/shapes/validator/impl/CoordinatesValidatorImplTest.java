package lt.esdc.shapes.validator.impl;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import lt.esdc.shapes.validator.CoordinatesValidator;
import org.testng.annotations.Test;

public class CoordinatesValidatorImplTest {

  @Test
  public void isValidCoordinateLineValidCoordinatesReturnsTrue() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("1.0 2.0 3.0 4.0 5.0 6.0");
    assertTrue(result);
  }

  @Test
  public void isValidCoordinateLineValidCoordinatesWithExtraSpacesReturnsTrue() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("1.0  2.0 3.0 4.0 5.0 6.0");
    assertTrue(result);
  }

  @Test
  public void isValidCoordinateLineNotEnoughCoordinatesReturnsFalse() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("1.1231242345 2.3 23434663234.0 5 6.3234");
    assertFalse(result);
  }

  @Test
  public void isValidCoordinateLineEmptyStringReturnsFalse() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("");
    assertFalse(result);
  }

  @Test
  public void isValidCoordinateLineNonNumericValuesReturnsFalse() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("a b c d e f");
    assertFalse(result);
  }

  @Test
  public void isValidCoordinateLineMixedValuesReturnsFalse() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("5 -1 d -5 1 5");
    assertFalse(result);
  }

  @Test
  public void isValidCoordinateLineLargeValuesReturnsFalse() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("11.0 2.0 3.0 4.0 5.0 12222.0");
    assertFalse(result);
  }

  @Test
  public void isValidCoordinateLineNegativeCoordinatesReturnsTrue() {
    CoordinatesValidator validator = new CoordinatesValidatorImpl();
    boolean result = validator.isValidCoordinateLine("-1.0 -2.0 -3.0 -4.0 -5.0 -6.0");
    assertTrue(result);
  }
}