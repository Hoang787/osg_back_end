package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import webshop.models.Factories;


@Repository
public interface FactoriesRepository extends JpaRepository<Factories, Integer> {

}
