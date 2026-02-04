package com.example.smart_city_parking.repository;


import com.example.smart_city_parking.models.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Integer> {

    List<ParkingSpot> findByParkingArea_ParkingAreaId(Integer parkingAreaId);

}
