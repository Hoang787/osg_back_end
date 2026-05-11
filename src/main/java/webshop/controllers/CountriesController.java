package webshop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.CategoryDTO;
import webshop.models.Countries;
import webshop.models.Factories;
import webshop.repositories.CountriesRepository;
import webshop.services.CountriesService;

@RestController
@RequestMapping("/factories")
public class CountriesController {
	
	@Autowired
	private CountriesService countriesService;
	
	
	@GetMapping()
	public List<Countries> findAllFactories() {
			
		return this.countriesService.getAllCountries();
	}
	

}
