package com.draives.energy_plants_manager.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoordinateParserTest {

  @Test
  public void testParseCoordinateWithDot() {
    Double result = CoordinateParser.parseCoordinate("-23.5505");
    assertEquals(-23.5505, result, 0.0001);
  }

  @Test
  public void testParseCoordinateWithComma() {
    Double result = CoordinateParser.parseCoordinate("-23,5505");
    assertEquals(-23.5505, result, 0.0001);
  }

  @Test
  public void testParseCoordinateWithSpaces() {
    Double result = CoordinateParser.parseCoordinate("  -46,6333  ");
    assertEquals(-46.6333, result, 0.0001);
  }

  @Test
  public void testParseCoordinateWithPositiveValue() {
    Double result = CoordinateParser.parseCoordinate("40,7128");
    assertEquals(40.7128, result, 0.0001);
  }

  @Test
  public void testParseCoordinateWithNullValue() {
    assertThrows(IllegalArgumentException.class, () -> {
      CoordinateParser.parseCoordinate(null);
    });
  }

  @Test
  public void testParseCoordinateWithEmptyValue() {
    assertThrows(IllegalArgumentException.class, () -> {
      CoordinateParser.parseCoordinate("");
    });
  }

  @Test
  public void testParseCoordinateWithInvalidValue() {
    assertThrows(IllegalArgumentException.class, () -> {
      CoordinateParser.parseCoordinate("invalid");
    });
  }
}
