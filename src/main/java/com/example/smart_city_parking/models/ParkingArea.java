package com.example.smart_city_parking.models;

import jakarta.persistence.*;

import java.awt.*;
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
}
