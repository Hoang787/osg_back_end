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
public class Countries {
	
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int id;
	
	private String country;
	
	@OneToMany(mappedBy="country", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Factories> factories = new ArrayList<>();



	public Countries() {
		
	}
	

	public Countries(String country, List<Factories> factories) {
		
		this.country = country;
		this.factories = factories;
	}





	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public List<Factories> getFactories() {
		return factories;
	}


	public void setFactories(List<Factories> factories) {
		this.factories = factories;
	}

	
}
