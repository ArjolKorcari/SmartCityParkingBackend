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


    @Query(value = """
    SELECT * FROM parking_area
    WHERE available_spaces > 0
    ORDER BY geometry <-> ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)
    LIMIT 1
    """, nativeQuery = true)
    ParkingArea findNearestAvailable(double lat, double lng);

    List<ParkingArea> findByType(String type);

}
