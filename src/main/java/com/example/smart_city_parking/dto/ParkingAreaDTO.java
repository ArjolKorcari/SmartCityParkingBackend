package com.example.smart_city_parking.dto;

import java.math.BigDecimal;

public class ParkingAreaDTO {

    public String name;
    public String type;
    public int totalCapacity;
    public int availableSpaces;
    public BigDecimal pricePerHour;

    public Object geometry; // GeoJSON from frontend
}
