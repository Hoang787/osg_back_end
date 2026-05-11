package webshop.services;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import webshop.models.Categories;
import webshop.models.CategoryDTO;
import webshop.models.ProductDTO;
import webshop.models.Specifications;
import webshop.repositories.CategoryRepository;


@Service
public class CategoryService {

	
	@Autowired
	private CategoryRepository categoryRepository;
	
	

	@Transactional
	public List<CategoryDTO> getAllCategory() {
			
	   return this.categoryRepository.getAllCategories();		   
	}
	
	
	
	@Transactional
	public CategoryDTO getCategory(String categ) {
			
	    try {
	    	
	      return this.categoryRepository.getCategory(categ);	
	      
	    } catch (Exception exc) {
	    	
	      throw exc;
	    }
	}
	
	
	@Transactional 
	public ArrayList<Specifications> getSpecsByCateg(String categ) {
		
	    
	   Categories category = this.categoryRepository.getByCategory(categ);
	   
	   for(Specifications spec : category.getSpecifications()) {
		   spec.setCategories(null);
	   }
	   
	   return new ArrayList<>(category.getSpecifications()); 
				
	}
	
}
