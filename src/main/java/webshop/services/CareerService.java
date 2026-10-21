package webshop.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import webshop.models.Career;
import webshop.models.CategoryDTO;
import webshop.repositories.CareerRepository;
import webshop.repositories.CategoryRepository;

@Service
public class CareerService {

	
	
	@Autowired
	private CareerRepository careerRepository;
	
	
	@Transactional
	public Career getCareer(String company) {
			
	   return this.careerRepository.getCareerFromCompany(company);
	}
	
	
		
}
