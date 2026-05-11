package webshop.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;



@Entity
public class Filter_Categories {
	
	  @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private int id;
	  
      private String name;
      
	  
     
	  public Filter_Categories() {
		
	  }


	  public Filter_Categories(String name) {
		
		this.name = name;
		
	  }




	  public int getId() {
		return id;
	  }


	  public void setId(int id) {
		  this.id = id;
	  }


	  public String getName() {
		  return name;
	  }


	  public void setName(String name) {
		  this.name = name;
	  }

	  
}

    


 