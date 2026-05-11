package webshop.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import webshop.models.Filter_Categories;
import webshop.models.Filter_Specs;


public interface FilterCategRepository extends JpaRepository<Filter_Categories, Integer> {
	
	
	
	

}
