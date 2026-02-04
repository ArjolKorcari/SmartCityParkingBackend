package com.example.smart_city_parking.controller;

import com.example.smart_city_parking.dto.ParkingAreaDTO;
import com.example.smart_city_parking.models.ParkingArea;
import com.example.smart_city_parking.service.ParkingService;
import com.example.smart_city_parking.util.GeometryUtil;
import org.locationtech.jts.io.geojson.GeoJsonWriter;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin(origins = "*") // allow frontend access
public class ParkingController {

    private final ParkingService service;

    public ParkingController(ParkingService service) {
        this.service = service;
    }

    /* =========================
       ADMIN PANEL ENDPOINTS
       ========================= */

    // 1️⃣ Add new parking area (Admin)
    @PostMapping
    public ParkingArea create(@RequestBody ParkingAreaDTO dto) throws Exception {

        ParkingArea area = new ParkingArea();
        area.setName(dto.name);
        area.setType(dto.type);
        area.setTotalCapacity(dto.totalCapacity);
        area.setAvailableSpaces(dto.availableSpaces);
        area.setPricePerHour(dto.pricePerHour);

        String geoJson = new ObjectMapper().writeValueAsString(dto.geometry);
        area.setGeometry(GeometryUtil.geoJsonToPolygon(geoJson));

        return service.save(area);
    }

    // 2️⃣ Update parking area attributes or geometry (Admin)
    @PutMapping("/{id}")
    public ParkingArea update(
            @PathVariable Integer id,
            @RequestBody ParkingAreaDTO dto) throws Exception {

        ParkingArea existing = service.getById(id);

        existing.setName(dto.name);
        existing.setType(dto.type);
        existing.setTotalCapacity(dto.totalCapacity);
        existing.setAvailableSpaces(dto.availableSpaces);
        existing.setPricePerHour(dto.pricePerHour);

        if (dto.geometry != null) {
            String geoJson = new ObjectMapper().writeValueAsString(dto.geometry);
            existing.setGeometry(GeometryUtil.geoJsonToPolygon(geoJson));
        }

        return service.save(existing);
    }

    // 3️⃣ Delete parking area (Admin)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    /* =========================
       OPERATOR ENDPOINTS
       ========================= */

    // 4️⃣ Update availability in real time (Operator)
    @PatchMapping("/{id}/availability")
    public ParkingArea updateAvailability(
            @PathVariable Integer id,
            @RequestParam int availableSpaces) {

        ParkingArea area = service.getById(id);
        area.setAvailableSpaces(availableSpaces);

        return service.save(area);
    }

    /* =========================
       DRIVER (READ-ONLY)
       ========================= */

    // 5️⃣ View all parking areas
    @GetMapping
    public Map<String, Object> getAll() {
        return toGeoJsonFeatureCollection(service.getAll());
    }

    // 6️⃣ Find nearby parking areas (GIS query)
    @GetMapping("/nearby")
    public Map<String, Object> nearby(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam double radius) {
        return toGeoJsonFeatureCollection(service.findNearby(lat, lng, radius));
    }

    /* =========================
       OPTIONAL UPGRADES (EXTRA POINTS)
       ========================= */

    // 7️⃣ Nearest available parking
    @GetMapping("/nearest")
    public Map<String, Object> nearest(
            @RequestParam double lat,
            @RequestParam double lng) {
        ParkingArea nearest = service.findNearestAvailable(lat, lng);
        return toGeoJsonFeatureCollection(List.of(nearest)); // Wrap single item as collection
    }

    // 8️⃣ Filter by parking type (public/private/disabled)
    @GetMapping("/type/{type}")
    public List<ParkingArea> byType(@PathVariable String type) {
        return service.findByType(type);
    }

    // Helper method to convert List<ParkingArea> to GeoJSON FeatureCollection
    private Map<String, Object> toGeoJsonFeatureCollection(List<ParkingArea> areas) {
        List<Map<String, Object>> features = new ArrayList<>();
        GeoJsonWriter geoJsonWriter = new GeoJsonWriter();
        ObjectMapper mapper = new ObjectMapper();

        for (ParkingArea area : areas) {
            try {
                // Convert geometry to GeoJSON string, then parse to Map for proper JSON object
                String geomJsonString = geoJsonWriter.write(area.getGeometry());
                Map<String, Object> geometry = mapper.readValue(geomJsonString, Map.class);

                // Build properties
                Map<String, Object> properties = new HashMap<>();
                properties.put("id", area.getParkingAreaId());
                properties.put("name", area.getName());
                properties.put("type", area.getType());
                properties.put("totalCapacity", area.getTotalCapacity());
                properties.put("availableSpaces", area.getAvailableSpaces());
                properties.put("pricePerHour", area.getPricePerHour());

                // Build feature
                Map<String, Object> feature = new HashMap<>();
                feature.put("type", "Feature");
                feature.put("geometry", geometry);
                feature.put("properties", properties);

                features.add(feature);
            } catch (Exception e) {
                // Handle error (e.g., log it), skip invalid areas
            }
        }

        // Build collection
        Map<String, Object> collection = new HashMap<>();
        collection.put("type", "FeatureCollection");
        collection.put("features", features);

        return collection;
    }
}