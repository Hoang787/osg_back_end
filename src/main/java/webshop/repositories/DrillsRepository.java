package webshop.repositories;

import java.util.List;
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
	 
	 
	 
	 @Query("Select count(*) from Drills p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc")
	 int getCountProductByCateg();
	 
	 
	 @Query("Select p from Drills p where p.sku = :sku")
	 Drills getProductBySku(@Param("sku") String sku);
	 
	 
	 @Query("Select p from Drills p LEFT JOIN p.prod_images i LEFT JOIN p.prod_materials m where p.usable_length >= :hole_depth") 
	 /* @Query("Select p.sku, p.name from Drills p LEFT JOIN p.prod_images i LEFT JOIN p.prod_materials m where p.usable_length >= :hole_depth") */
	 List<Drills> getProductByUsableLength(@Param("hole_depth") double hole_depth, Pageable pageable);
	 

}
