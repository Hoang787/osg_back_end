package webshop.repositories;

import java.util.stream.Stream;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import webshop.models.Indexables;
import webshop.models.ProductDTO;
import webshop.models.Taps;


public interface IndexablesRepository extends JpaRepository<Indexables, String>, PagingAndSortingRepository<Indexables, String>, JpaSpecificationExecutor<Indexables> {
	
	
	 @Query("Select new webshop.models.ProductDTO(p.sku, p.name, p.compiere_product_id, p.prod_images) from Indexables p")
	 Stream<ProductDTO> getProductByCategorie(Specification spec, Pageable pageable);
	 
	 
	 @Query("Select p from Indexables p where p.sku = :sku")
	 Indexables getProductBySku(@Param("sku") String sku);
	 
	 
	 @Query("Select count(*) from Indexables p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc")
	 int getCountProductByCateg();

}
