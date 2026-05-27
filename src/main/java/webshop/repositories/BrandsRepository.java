package webshop.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import webshop.models.Brands;



@Repository
public interface BrandsRepository extends JpaRepository<Brands, Integer> {
	
    
}
