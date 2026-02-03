package com.example.smart_city_parking.models;


import jakarta.persistence.*;
import org.locationtech.jts.geom.Point;

@Entity
@Table(name = "parking_spot")
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer spotId;

    private String status;

    @ManyToOne
    @JoinColumn(name = "parking_area_id")
    private ParkingArea parkingArea;

    @Column(columnDefinition = "geometry(Point,4326)")
    private Point geometry;

    // getters & setters
}
