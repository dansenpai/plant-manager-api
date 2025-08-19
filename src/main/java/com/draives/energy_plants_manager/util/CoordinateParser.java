package com.draives.energy_plants_manager.util;

public class CoordinateParser {

  public static Double parseCoordinate(String coordinate) {
    if (coordinate == null || coordinate.trim().isEmpty()) {
      throw new IllegalArgumentException("Coordenada não pode ser nula ou vazia");
    }

    String normalized = coordinate.trim().replace(",", ".");

    try {
      return Double.parseDouble(normalized);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Formato de coordenada inválido: " + coordinate);
    }
  }
}
