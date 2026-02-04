package com.example.smart_city_parking.util;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.geojson.GeoJsonReader;

public class GeometryUtil {

    private static final GeometryFactory factory =
            new GeometryFactory(new PrecisionModel(), 4326);

    public static Polygon geoJsonToPolygon(String geoJson) throws Exception {
        GeoJsonReader reader = new GeoJsonReader(factory);
        Geometry geometry = reader.read(geoJson);
        geometry.setSRID(4326);
        return (Polygon) geometry;
    }
}
