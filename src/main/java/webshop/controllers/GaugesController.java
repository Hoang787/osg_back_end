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
import webshop.models.Gauges;
import webshop.models.ProductByCategory;
import webshop.models.Reamers;
import webshop.services.FilterCategService;
import webshop.services.GaugesService;
import webshop.services.TapsService;


@RestController
@RequestMapping("/product/gauges")
public class GaugesController {
	
	
	@Autowired
	GaugesService gaugesService; 
	

	@Autowired
	private FilterCategService filterCategService;
	
	
	@Autowired
	private SanitizeFilters sanitizefilters;



	@GetMapping()
	public ProductByCategory findProductsByCateg() {
						   
		 
		 return this.gaugesService.getProductsByCategory();		  		   
	} 
	
	
	
	
	@GetMapping("/{sku}")
	public Gauges getProductBySku(@PathVariable String sku) throws JsonMappingException, JsonProcessingException, JSONException {
		
		 System.out.println(sku);
	     return this.gaugesService.getProductDetailsBySku(sku);
	}
	
	

	 
	@GetMapping("/filters")
	public List<Filter_Specs> getFiltersByCateg() {
			    
		String categ = "Gauges";
		
		return this.filterCategService.getListFilterByCateg(categ);	
		
	}
	
	
	@PostMapping(value = "/filterByCriterias", consumes = {"application/json"}) 
	public List<Filter_Specs> getFiltersByCriterias(@RequestBody Filter_Selected_Categ filtersCateg) {
		
	   sanitizefilters.sanitize(filtersCateg);
		
	   return this.gaugesService.getFiltersByCriterias(filtersCateg);
	}
	
	
	
	@PostMapping(value = "/filter", consumes = {"application/json"})
	public ProductByCategory getProductsByFilters(@RequestBody Filter_Selected_Categ filtersCateg) throws JsonMappingException, JsonProcessingException {
	
		  filtersCateg.getFilters_Selected().forEach(fi -> System.out.println(fi.getFilterSelected()));
		  		  
	      sanitizefilters.sanitize(filtersCateg);
	      
	      System.out.println(filtersCateg);
	           		  
		  return this.gaugesService.getProductsByFilters(filtersCateg);				  
	}
	
	

	
	@PostMapping("/compare")
	public List<Gauges> getProductsToCompare(@RequestBody List<String> products) {
		  
	   return this.gaugesService.getProductsCompare(products);
	}

}
