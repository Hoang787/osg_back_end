package webshop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.Filter_Selected_Categ;
import webshop.models.ProductDTO;
import webshop.models.Products;
import webshop.models.Taps;
import webshop.services.ProductsService;


@RestController
@RequestMapping("/product")
public class ProductController {


	@Autowired
	private ProductsService productsService;
	
 
	@PostMapping("/search")
	public List<ProductDTO> getProductBySku(@RequestBody Filter_Selected_Categ filtersCateg) {
		
		 List<ProductDTO> listProducts = new ArrayList<>();
		
		 System.out.println(filtersCateg);
		 
		 
	     return this.productsService.getProductsBySearch(filtersCateg);
	}

	
	
	@GetMapping("/search/{sku}")
	public Products getProductBySku(@PathVariable String sku) {
		
		
		 System.out.println(sku);
	     return this.productsService.getProductDetailsBySku(sku);
	}
	
	

}
