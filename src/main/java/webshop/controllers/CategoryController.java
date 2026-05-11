package webshop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.Categories;
import webshop.models.CategoryDTO;
import webshop.models.Specifications;
import webshop.services.CategoryService;


@RestController
@RequestMapping("/category")
public class CategoryController {
	
	
	
	@Autowired
	private CategoryService categoryService;
	
	
	@GetMapping()
	public List<CategoryDTO> findCateg() {
			
		return this.categoryService.getAllCategory();
	}
	
	
	 
	@GetMapping("/{categ}")
	public CategoryDTO findCateg(@PathVariable String categ) {
		
		System.out.println(categ);
		return this.categoryService.getCategory(categ);
	}
	
	
	@GetMapping("/specifications/{categ}")
	public ArrayList<Specifications> getSpecifications(@PathVariable String categ) {
		
		return this.categoryService.getSpecsByCateg(categ);
	}
	

}
