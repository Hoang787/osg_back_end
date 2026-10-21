package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import webshop.models.Career;
import webshop.models.Categories;
import webshop.models.CategoryDTO;


@Repository
public interface CareerRepository extends JpaRepository<Career, Integer> {

	
	@Query("Select c from Career c where c.company = :company")
    Career getCareerFromCompany(@Param("company")String companyOSG);
	
	
}
