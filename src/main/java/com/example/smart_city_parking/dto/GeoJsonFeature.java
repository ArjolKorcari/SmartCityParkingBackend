package com.example.smart_city_parking.dto;


import java.util.Map;

public class GeoJsonFeature {
    private final String type = "Feature";
    private Object geometry;
    private Map<String, Object> properties;

    public GeoJsonFeature(Object geometry, Map<String, Object> properties) {
        this.geometry = geometry;
        this.properties = properties;
    }

    public String getType() { return type; }
    public Object getGeometry() { return geometry; }
    public Map<String, Object> getProperties() { return properties; }
}
