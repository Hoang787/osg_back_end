package webshop.repositories;

import java.util.stream.Stream;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import webshop.models.Drills;
import webshop.models.ProductDTO;
import webshop.models.Taps;


public interface DrillsRepository extends JpaRepository<Drills, String>, PagingAndSortingRepository<Drills, String>, JpaSpecificationExecutor<Drills> {

	
	
	 @Query("Select new webshop.models.ProductDTO(p.sku, p.name, p.compiere_product_id, p.prod_images) from Drills p where p.family = 'Drills'")
	 Stream<ProductDTO> getProductByCategorie(Pageable pageable);
	 
	 
	 
	 @Query("Select count(*) from Drills d where d.family = 'Drills'")
	 int getCountProductByCateg();
	 
	 
	 @Query("Select p from Drills p where p.sku = :sku")
	 Drills getProductBySku(@Param("sku") String sku);
	 

}
