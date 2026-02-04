package com.example.smart_city_parking.models;

import jakarta.persistence.*;
import org.locationtech.jts.geom.Polygon;


import java.math.BigDecimal;

@Entity
@Table(name = "parking_area")
public class ParkingArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer parkingAreaId;

    private String name;
    private String type;
    private Integer totalCapacity;
    private Integer availableSpaces;
    private BigDecimal pricePerHour;

    @Column(columnDefinition = "geometry(Polygon,4326)")
    private Polygon geometry;


    public Integer getParkingAreaId() {
        return parkingAreaId;
    }

    public void setParkingAreaId(Integer parkingAreaId) {
        this.parkingAreaId = parkingAreaId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(Integer totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public Integer getAvailableSpaces() {
        return availableSpaces;
    }

    public void setAvailableSpaces(Integer availableSpaces) {
        this.availableSpaces = availableSpaces;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public Polygon getGeometry() {
        return geometry;
    }

    public void setGeometry(org.locationtech.jts.geom.Polygon geometry) {
        this.geometry = geometry;
    }
}
