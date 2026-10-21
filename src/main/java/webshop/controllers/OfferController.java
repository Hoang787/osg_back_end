package webshop.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.Career;
import webshop.models.CategoryDTO;
import webshop.models.Offer;
import webshop.services.CareerService;
import webshop.services.CategoryService;
import webshop.services.OfferService;

@RestController
@RequestMapping("/offer")
public class OfferController {

	
	@Autowired
	private OfferService offerService;
	
	
	@GetMapping("/{id}")
	public Optional<Offer> findOfferById(@PathVariable int id) {
			
		return this.offerService.getOfferById(id);
	}
	
	
}