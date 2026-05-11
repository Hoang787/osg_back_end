package webshop.controllers;

import java.util.List;

import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import webshop.models.Drills;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Filter_Specs;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.Reamers;
import webshop.models.Taps;
import webshop.services.FilterCategService;
import webshop.services.ReamersService;


@RestController
@RequestMapping("/product/reamers")
public class ReamersController {

	
	
	@Autowired
	private ReamersService reamersService; 
	

	@Autowired
	private FilterCategService filterCategService;
	
	
	@Autowired
	private SanitizeFilters sanitizefilters;
	
	
	
	@GetMapping()
	public ProductByCategory findProductsByCateg() {
						   
		 
		 return this.reamersService.getProductsByCategory();		  		   
	} 
	

	 
	@GetMapping("/filters")
	public List<Filter_Specs> getFiltersByCateg() {
			    
		String categ = "Reamers";
				
		return this.filterCategService.getListFilterByCateg(categ);	
		
	}
	
	
	
	@GetMapping("/{sku}")
	public Reamers getProductBySku(@PathVariable String sku) throws JsonMappingException, JsonProcessingException, JSONException {
		
		 System.out.println(sku);
	     return this.reamersService.getProductDetailsBySku(sku);
	}
	
	
	@PostMapping(value = "/filterByCriterias", consumes = {"application/json"}) 
	public List<Filter_Specs> getFiltersByCriterias(@RequestBody Filter_Selected_Categ filtersCateg) {
		
	   sanitizefilters.sanitize(filtersCateg);
		
	   return this.reamersService.getFiltersByCriterias(filtersCateg);
	}
	
	
	
	@PostMapping(value = "/filter", consumes = {"application/json"})
	public ProductByCategory getProductsByFilters(@RequestBody Filter_Selected_Categ filtersCateg) throws JsonMappingException, JsonProcessingException {
	
		  filtersCateg.getFilters_Selected().forEach(fi -> System.out.println(fi.getFilterSelected()));
		  		  
	      sanitizefilters.sanitize(filtersCateg);
	      
	      System.out.println(filtersCateg);
	           		  
		  return this.reamersService.getProductsByFilters(filtersCateg);				  
	}
	
	
	
	@PostMapping("/compare")
	public List<Reamers> getProductsToCompare(@RequestBody List<String> products) {
		
	   
	   return this.reamersService.getProductsCompare(products);
	}
	
	
}
