package webshop.controllers;

import java.util.List;

import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import webshop.models.Filter_Selected_Categ;
import webshop.models.Filter_Specs;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.Products;
import webshop.models.Taps;
import webshop.services.FilterCategService;
import webshop.services.TapsService;

@RestController
@RequestMapping("/product/taps")
public class TapsController {


		
		@Autowired
		private TapsService tapsService; 
		

		@Autowired
		private FilterCategService filterCategService;
		
		
		@Autowired
		private SanitizeFilters sanitizefilters;

		
		
		@GetMapping("/{sku}")
		public Taps getProductBySku(@PathVariable String sku) throws JsonProcessingException, JSONException {
			
			 System.out.println(sku);
		     return this.tapsService.getProductDetailsBySku(sku);
		}


		@GetMapping()
		public ProductByCategory getProductsByCateg() throws Exception {
							   
			 
			 return this.tapsService.getProductsByCategory();		  		   
		} 
		
	
		 
		@GetMapping("/filters")
		public List<Filter_Specs> getFiltersByCateg() {
				    
		    String categ = "Taps";
		    return this.filterCategService.getListFilterByCateg(categ);	
			
		}
		
		
		
		@PostMapping(value = "/filterByCriterias", consumes = {"application/json"}) 
		public List<Filter_Specs> getFiltersByCriterias(@RequestBody Filter_Selected_Categ filtersCateg) throws Exception {
			
		   sanitizefilters.sanitize(filtersCateg);
			
		   return this.tapsService.getFiltersByCriterias(filtersCateg);
		}
		
		
		
		@PostMapping(value = "/filter", consumes = {"application/json"})
		public ProductByCategory getProductsByFilters(@RequestBody Filter_Selected_Categ filtersCateg) throws JsonMappingException, JsonProcessingException {
					 
			  		  
		      sanitizefilters.sanitize(filtersCateg);		      
		           		  
			  return this.tapsService.getProductsByFilters(filtersCateg);				  
		}
		
		
		
		@PostMapping("/compare")
		public List<Taps> getProductsToCompare(@RequestBody List<String> products) {
			
		   products.forEach(prod -> System.out.println(prod));
		   
		   return this.tapsService.getProductsCompare(products);
		}
		
		

}
