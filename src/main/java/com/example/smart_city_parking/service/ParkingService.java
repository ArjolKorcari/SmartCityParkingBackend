package com.example.smart_city_parking.service;


import com.example.smart_city_parking.models.ParkingArea;
import com.example.smart_city_parking.repository.ParkingAreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingService {

    private final ParkingAreaRepository repository;

    public ParkingService(ParkingAreaRepository repository) {
        this.repository = repository;
    }

    public ParkingArea save(ParkingArea area) {
        return repository.save(area);
    }

    public List<ParkingArea> getAll() {
        return repository.findAll();
    }

    public List<ParkingArea> findNearby(double lat, double lng, double radius) {
        return repository.findNearby(lat, lng, radius);
    }


    public ParkingArea getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking area not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }


    public ParkingArea findNearestAvailable(double lat, double lng) {
        return repository.findNearestAvailable(lat, lng);
    }

    public List<ParkingArea> findByType(String type) {
        return repository.findByType(type);
    }

}
