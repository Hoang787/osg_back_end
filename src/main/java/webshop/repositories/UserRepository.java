package webshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import webshop.models.Users;



@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {
   
	 Users findByUsername(String username);
	 boolean existsByUsername(String username);
}
