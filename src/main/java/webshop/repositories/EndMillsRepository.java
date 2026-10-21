package webshop.repositories;

import java.util.stream.Stream;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import webshop.models.Mills;
import webshop.models.ProductDTO;
import webshop.models.Taps;


public interface EndMillsRepository extends JpaRepository<Mills, String>, PagingAndSortingRepository<Mills, String>, JpaSpecificationExecutor<Mills>  {

	 @Query("Select new webshop.models.ProductDTO(p.sku, p.name, p.compiere_product_id, p.prod_images) from Mills p")
	 Stream<ProductDTO> getProductByCategorie(Pageable pageable);
	 
	 
	 @Query("Select p from Mills p where p.sku = :sku")
	 Mills getProductBySku(@Param("sku") String sku);
	 
	 
	 @Query("Select count(*) from Mills p Where p.webshop_show_stores = 'All' order by p.rankingByEdp asc")
	 int getCountProductByCateg();
	 
}
