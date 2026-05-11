package webshop.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import jakarta.persistence.EntityManager;
import webshop.models.Countries;
import webshop.repositories.CountriesRepository;
import webshop.repositories.DrillsRepository;

@Service
public class CountriesService {

    private final CountriesRepository countriesRepository;

	
	
	
	@Autowired
	public CountriesService(CountriesRepository countriesRepository, EntityManager entityManager) {
        this.countriesRepository = countriesRepository;


    }
	
	
	@Transactional
	public List<Countries> getAllCountries() {
		
			
	   return this.countriesRepository.findAll();	
	}

}
