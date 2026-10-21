package webshop.services;

import java.net.InetAddress;
import java.util.Optional;

import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;

import com.maxmind.db.CHMCache;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import com.maxmind.geoip2.model.CountryResponse;

import io.jsonwebtoken.io.IOException;
import java.io.File;
import java.io.InputStream;



@Service
public class GeoIpService {
	
	 @Value("${geoip.db-path}") 
	 private String pathDb;
	
	 private DatabaseReader reader;

	   public GeoIpService() {
	        
	   }  
	   
	   public void initializeReader() throws java.io.IOException {
		   
		   System.out.println(this.pathDb);
		   try (InputStream in = new ClassPathResource(pathDb).getInputStream()) {
			    this.reader = new DatabaseReader.Builder(in)
			            .withCache(new CHMCache())
			            .build();
		   }
	   }

	   
	   public Optional<CountryResponse> lookup(String ip) {
	        try { 
	        	
	        	return Optional.of(reader.country(InetAddress.getByName(ip))); 	        
	        }
	        catch (Exception e) { 
	        	return Optional.empty(); 
	        } 
	   }  

}
