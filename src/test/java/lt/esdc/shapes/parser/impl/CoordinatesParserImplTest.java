package lt.esdc.shapes.parser.impl;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

import java.util.Arrays;
import java.util.List;
import lt.esdc.shapes.exception.InvalidCoordinatesException;
import lt.esdc.shapes.parser.CoordinatesParser;
import org.testng.annotations.Test;

public class CoordinatesParserImplTest {
  @Test
  public void parseCoordinatesValidLineReturnsListOfDoubles() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    List<Double> result = parser.parseCoordinates("1.1 2.23423434 3 4.0");
    assertEquals(result, Arrays.asList(1.1, 2.23423434, 3.0, 4.0));
  }

  @Test
  public void parseCoordinatesEmptyStringThrowsInvalidCoordinatesException() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    assertThrows(InvalidCoordinatesException.class, () -> parser.parseCoordinates(""));
  }

  @Test
  public void parseCoordinatesNonNumericValuesThrowsInvalidCoordinatesException() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    assertThrows(InvalidCoordinatesException.class, () -> parser.parseCoordinates("a b c d"));
  }

  @Test
  public void parseCoordinatesMixedValidAndInvalidValuesThrowsInvalidCoordinatesException() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    assertThrows(InvalidCoordinatesException.class, () -> parser.parseCoordinates("1.0 2.0 a b"));
  }

  @Test
  public void parseCoordinatesNegativeValuesReturnsListOfDoubles() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    List<Double> result = parser.parseCoordinates("-1.0 -2.0 -3.0 -4.0");
    assertEquals(result, Arrays.asList(-1.0, -2.0, -3.0, -4.0));
  }

  @Test
  public void parseCoordinatesExtraSpacesBetweenValuesReturnsListOfDoubles() {
    CoordinatesParser parser = new CoordinatesParserImpl();
    List<Double> result = parser.parseCoordinates("1.0  2.0   3.0    4.0");
    assertEquals(result, Arrays.asList(1.0, 2.0, 3.0, 4.0));
  }
}