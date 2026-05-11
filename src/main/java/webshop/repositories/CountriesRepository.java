package webshop.repositories;

import java.util.stream.Stream;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import webshop.models.Countries;


public interface CountriesRepository extends JpaRepository<Countries, Integer> {

	
}
