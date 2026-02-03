package com.example.smart_city_parking.models;


import jakarta.persistence.*;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vehicleId;

    private String licensePlate;
    private String vehicleType;

    // getters & setters
}
