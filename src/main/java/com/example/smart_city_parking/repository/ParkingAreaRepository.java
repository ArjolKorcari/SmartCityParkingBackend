package com.example.smart_city_parking.repository;


import com.example.smart_city_parking.models.ParkingArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ParkingAreaRepository extends JpaRepository<ParkingArea, Integer> {

    @Query(value = """
        SELECT * FROM parking_area
        WHERE ST_DWithin(
            geometry::geography,
            ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
            :radius
        )
        """, nativeQuery = true)
    List<ParkingArea> findNearby(double lat, double lng, double radius);
}
