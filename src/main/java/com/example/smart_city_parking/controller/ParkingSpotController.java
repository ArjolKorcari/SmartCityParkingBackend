package com.example.smart_city_parking.controller;

import com.example.smart_city_parking.models.ParkingSpot;
import com.example.smart_city_parking.service.ParkingSpotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking-spots")
@CrossOrigin(origins = "*")
public class ParkingSpotController {

    private final ParkingSpotService service;

    public ParkingSpotController(ParkingSpotService service) {
        this.service = service;
    }

    @PostMapping
    public ParkingSpot create(@RequestBody ParkingSpot spot) {
        return service.save(spot);
    }

    @GetMapping("/area/{areaId}")
    public List<ParkingSpot> byArea(@PathVariable Integer areaId) {
        return service.findByArea(areaId);
    }
}
