package com.example.smart_city_parking.controller;

import com.example.smart_city_parking.models.ParkingArea;
import com.example.smart_city_parking.service.ParkingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {

    private final ParkingService service;

    public ParkingController(ParkingService service) {
        this.service = service;
    }

    // Add new parking area (Admin)
    @PostMapping
    public ParkingArea create(@RequestBody ParkingArea area) {
        return service.save(area);
    }

    // View all parking areas (Driver)
    @GetMapping
    public List<ParkingArea> getAll() {
        return service.getAll();
    }

    // Find nearby parking (GIS query)
    @GetMapping("/nearby")
    public List<ParkingArea> nearby(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam double radius) {
        return service.findNearby(lat, lng, radius);
    }
}

