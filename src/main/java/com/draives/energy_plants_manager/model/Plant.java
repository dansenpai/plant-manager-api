package com.draives.energy_plants_manager.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "plants")
public class Plant {
    @Id
    private String id;
    private String energyType;
    private String projectName;
    private String operationType;
    private String pvsystFileUrl;
    private PlantLocation location;
    private PlantConfiguration configuration;
    private PlantClassification classification;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Plant() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEnergyType() { return energyType; }
    public void setEnergyType(String energyType) { this.energyType = energyType; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getOperationType() { return operationType; }
    public void setOperationType(String operationType) { this.operationType = operationType; }

    public String getPvsystFileUrl() { return pvsystFileUrl; }
    public void setPvsystFileUrl(String pvsystFileUrl) { this.pvsystFileUrl = pvsystFileUrl; }

    public PlantLocation getLocation() { return location; }
    public void setLocation(PlantLocation location) { this.location = location; }

    public PlantConfiguration getConfiguration() { return configuration; }
    public void setConfiguration(PlantConfiguration configuration) { this.configuration = configuration; }

    public PlantClassification getClassification() { return classification; }
    public void setClassification(PlantClassification classification) { this.classification = classification; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static class PlantLocation {
        private String state;
        private String city;
        private Double latitude;
        private Double longitude;

        public PlantLocation() {}

        public String getState() { return state; }
        public void setState(String state) { this.state = state; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public Double getLatitude() { return latitude; }
        public void setLatitude(Double latitude) { this.latitude = latitude; }

        public Double getLongitude() { return longitude; }
        public void setLongitude(Double longitude) { this.longitude = longitude; }
    }

    public static class PlantConfiguration {
        private String projectTypology;
        private String projectStage;
        private String connectionType;

        public PlantConfiguration() {}

        public String getProjectTypology() { return projectTypology; }
        public void setProjectTypology(String projectTypology) { this.projectTypology = projectTypology; }

        public String getProjectStage() { return projectStage; }
        public void setProjectStage(String projectStage) { this.projectStage = projectStage; }

        public String getConnectionType() { return connectionType; }
        public void setConnectionType(String connectionType) { this.connectionType = connectionType; }
    }

    public static class PlantClassification {
        private String classificationType;

        public PlantClassification() {}

        public String getClassificationType() { return classificationType; }
        public void setClassificationType(String classificationType) { this.classificationType = classificationType; }
    }
}
