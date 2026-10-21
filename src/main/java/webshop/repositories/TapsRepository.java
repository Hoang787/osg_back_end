package webshop.repositories;

import java.util.List;
import java.util.stream.Stream;

import org.hibernate.jpa.AvailableHints;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.QueryHint;
import webshop.models.ProductDTO;
import webshop.models.Products;
import webshop.models.Taps;

public interface TapsRepository extends JpaRepository<Taps, String>, PagingAndSortingRepository<Taps, String>, JpaSpecificationExecutor<Taps> {

	
	
	 @Query("Select new webshop.models.ProductDTO(p.sku, p.name, p.compiere_product_id, p.prod_images) from Taps p")
	 Stream<ProductDTO> getProductByCategorie(Specification spec, Pageable pageable);
	 	 
	 
	 @Query("Select p from Taps p where p.sku = :sku")
	 Taps getProductBySku(@Param("sku") String sku);
	 
	 
	 @Query("Select count(*) from Taps p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc")
	 int getCountProductByCateg();
	 
	 	 
}
