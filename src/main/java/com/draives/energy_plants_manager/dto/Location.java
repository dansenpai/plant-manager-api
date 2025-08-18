package com.draives.energy_plants_manager.dto;

public class Location {
    
    public LocationResponse toLocationResponse() {
        return new LocationResponse(this);
    }
    private String state;
    private String city;
    private String latitude;
    private String longitude;
    
    public Location() {}
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }
    
    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }
}
