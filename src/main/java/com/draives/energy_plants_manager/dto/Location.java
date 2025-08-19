package com.draives.energy_plants_manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Location {

    public LocationResponse toLocationResponse() {
        return new LocationResponse(this);
    }

    @NotBlank(message = "State é obrigatório")
    private String state;

    @NotBlank(message = "City é obrigatório")
    private String city;

    @NotBlank(message = "Latitude é obrigatória")
    @Pattern(regexp = "^-?([1-8]?[0-9]|90)([\\.,]\\d+)?$", message = "Latitude deve ser um número válido entre -90 e 90")
    private String latitude;

    @NotBlank(message = "Longitude é obrigatória")
    @Pattern(regexp = "^-?((1[0-7][0-9])|([0-9]?[0-9]))([\\.,]\\d+)?$", message = "Longitude deve ser um número válido entre -180 e 180")
    private String longitude;

    public Location() {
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

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }
}
