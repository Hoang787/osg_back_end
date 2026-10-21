package webshop.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;


@Service
public class GeoLocationService {
	
	private record Country(String name, String iso, Geometry shape) {}
    private final List<Country> countries = new ArrayList<>();
    private final GeometryFactory gf = new GeometryFactory();

    @PostConstruct
    void load() throws Exception {
        JsonNode root = new ObjectMapper().readTree(new ClassPathResource("countries.geojson").getInputStream());
        GeoJsonReader reader = new GeoJsonReader();
        for (JsonNode f : root.get("features")) {
            countries.add(new Country(
                f.get("properties").get("ADMIN").asText(),
                f.get("properties").get("ISO_A2_EH").asText(),
                reader.read(f.get("geometry").toString())));
        }
    }

    public Optional<String> findCountry(double lat, double lng) {
        Point p = gf.createPoint(new Coordinate(lng, lat)); 
        return countries.stream().filter(c -> c.shape().contains(p)).map(Country::name).findFirst();
    }

}
