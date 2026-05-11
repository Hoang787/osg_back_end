package webshop.models;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Families {

	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int id;
	 
	  private String name;
	    
       
	  public Families() {
		
	  }


	  public Families(int id, String name) {
		super();
		this.id = id;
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
