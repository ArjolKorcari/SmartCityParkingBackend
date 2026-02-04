package com.example.smart_city_parking.service;


import com.example.smart_city_parking.models.ParkingSpot;
import com.example.smart_city_parking.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingSpotService {

    private final ParkingSpotRepository repository;

    public ParkingSpotService(ParkingSpotRepository repository) {
        this.repository = repository;
    }

    // Save a parking spot (Admin)
    public ParkingSpot save(ParkingSpot spot) {
        return repository.save(spot);
    }

    // Get all spots for a specific parking area (Admin / Driver)
    public List<ParkingSpot> findByArea(Integer areaId) {
        return repository.findByParkingArea_ParkingAreaId(areaId);
    }
}

