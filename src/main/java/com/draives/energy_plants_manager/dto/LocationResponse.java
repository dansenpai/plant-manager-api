package com.draives.energy_plants_manager.dto;

import com.draives.energy_plants_manager.util.CoordinateParser;

public class LocationResponse {
    private String state;
    private String city;
    private Double latitude;
    private Double longitude;

    public LocationResponse() {
    }

    public LocationResponse(Location location) {
        this.state = location.getState();
        this.city = location.getCity();
        this.latitude = CoordinateParser.parseCoordinate(location.getLatitude());
        this.longitude = CoordinateParser.parseCoordinate(location.getLongitude());
    }

    public LocationResponse(String state, String city, Double latitude, Double longitude) {
        this.state = state;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
