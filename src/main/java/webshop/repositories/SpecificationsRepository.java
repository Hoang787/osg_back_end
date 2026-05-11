package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import webshop.models.Categories;
import webshop.models.Specifications;


@Repository
public interface SpecificationsRepository extends JpaRepository<Specifications, Integer> {
    
}
