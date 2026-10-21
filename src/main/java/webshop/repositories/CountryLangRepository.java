package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import webshop.models.Countries;
import webshop.models.Country_Language;

public interface CountryLangRepository extends JpaRepository<Country_Language, Integer> {

}
