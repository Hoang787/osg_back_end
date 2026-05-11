package webshop.repositories;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import webshop.models.Categories;
import webshop.models.CategoryDTO;


@Repository
public interface CategoryRepository extends JpaRepository<Categories, Integer> {


		
	 @Query("Select new webshop.models.CategoryDTO(c.category, c.description, c.image, c.imageCategory) from Categories c where c.category = :categorie")
     CategoryDTO getCategory(@Param("categorie")String categ);
		
	
		
	 @Query("Select new webshop.models.CategoryDTO(c.category, c.description, c.image, c.imageCategory) from Categories c")
     List<CategoryDTO> getAllCategories();
	 
	 
	 Categories getByCategory(String categ);
	
}
