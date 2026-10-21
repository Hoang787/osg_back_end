package webshop.repositories;

import java.util.stream.Stream;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import webshop.models.ProductDTO;
import webshop.models.Reamers;
import webshop.models.Taps;


public interface ReamersRepository extends JpaRepository<Reamers, String>, PagingAndSortingRepository<Reamers, String>, JpaSpecificationExecutor<Reamers> {
	
	
	 @Query("Select new webshop.models.ProductDTO(p.sku, p.name, p.compiere_product_id, p.prod_images) from Reamers p")
	 Stream<ProductDTO> getProductByCategorie(Specification spec, Pageable pageable);
	 
	 
	 @Query("Select p from Reamers p where p.sku = :sku")
	 Reamers getProductBySku(@Param("sku") String sku);
	 
	 
	 @Query("Select count(*) from Reamers p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc")
	 int getCountProductByCateg();

}
