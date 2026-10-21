package webshop.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import webshop.models.Career;
import webshop.models.CategoryDTO;
import webshop.models.Offer;
import webshop.repositories.CareerRepository;
import webshop.repositories.CategoryRepository;
import webshop.repositories.OfferRepository;

@Service
public class OfferService {

	
	
	@Autowired
	private OfferRepository offerRepository;
	
	
	@Transactional
	public Optional<Offer> getOfferById(int id) {
					
	    return this.offerRepository.findById(id);	    	   
	}

	
		
}
