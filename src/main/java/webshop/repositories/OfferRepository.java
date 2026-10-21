package webshop.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import webshop.models.Career;
import webshop.models.Offer;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Integer> {

	
	@Query("Select c from Career c inner join c.offers o where c.company = :company")
    List<Offer> getOffersByCompany(@Param("company") String companyNamme);
    
}
