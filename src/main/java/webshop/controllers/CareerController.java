package webshop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.Career;
import webshop.models.CategoryDTO;
import webshop.services.CareerService;
import webshop.services.CategoryService;

@RestController
@RequestMapping("/career")
public class CareerController {

	
	@Autowired
	private CareerService careerService;
	
	
	@GetMapping("/{company}")
	public Career findCareerByCountry(@PathVariable String company) {
			
		return this.careerService.getCareer(company);
	}
	
	
}
