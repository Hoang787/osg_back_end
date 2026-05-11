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
import webshop.models.Indexables;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.Suggestions;
import webshop.models.Taps;
import webshop.services.FilterCategService;
import webshop.services.IndexablesService;
import webshop.services.ReamersService;


@RestController
@RequestMapping("/product/indexables")
public class IndexablesController {

	
	@Autowired
	IndexablesService indexablesService; 
	

	@Autowired
	private FilterCategService filterCategService;
	
	
	@Autowired
	private SanitizeFilters sanitizefilters;
	
	
	
	@GetMapping()
	public ProductByCategory findProductsByCateg() {
						   
		 
		 return this.indexablesService.getProductsByCategory();		  		   
	} 
	

	 
	@GetMapping("/filters")
	public List<Filter_Specs> getFiltersByCateg() throws Exception {
			    
		String categ = "Indexables";
	 
		return this.filterCategService.getListFilterByCateg(categ);		
		
	}
	
	
	
	@GetMapping("/{sku}")
	public Indexables getProductBySku(@PathVariable String sku) throws JsonMappingException, JsonProcessingException, JSONException {
		
		 System.out.println(sku);
	     return this.indexablesService.getProductDetailsBySku(sku);
	}
	
	
	@PostMapping(value = "/filterByCriterias", consumes = {"application/json"}) 
	public List<Filter_Specs> getFiltersByCriterias(@RequestBody Filter_Selected_Categ filtersCateg) {
		
	   sanitizefilters.sanitize(filtersCateg);
		
	   return this.indexablesService.getFiltersByCriterias(filtersCateg);
	}
	
	
	@PostMapping(value = "/filter", consumes = {"application/json"})
	public ProductByCategory getProductsByFilters(@RequestBody Filter_Selected_Categ filtersCateg) throws JsonMappingException, JsonProcessingException {
	
		  filtersCateg.getFilters_Selected().forEach(fi -> System.out.println(fi.getFilterSelected()));
		  		  
	      sanitizefilters.sanitize(filtersCateg);
	      
	      System.out.println(filtersCateg);
	           		  
		  return this.indexablesService.getProductsByFilters(filtersCateg);				  
	}
	
	
	
	@PostMapping(value = "/suggestions", consumes = {"application/json"})
	public List<ProductDTO> getProductsSuggestions(@RequestBody Suggestions suggestions) {
	
		  suggestions.getSuggestions().forEach(s -> System.out.println(s));
		  		  
	           		  
		  return this.indexablesService.getSuggestionsByProduct(suggestions);				  
	}
	
	
	@PostMapping("/compare")
	public List<Indexables> getProductsToCompare(@RequestBody List<String> products) {
		
	   products.forEach(prod -> System.out.println(prod));
	   
	   return this.indexablesService.getProductsCompare(products);
	}
}
