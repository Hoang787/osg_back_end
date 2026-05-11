package webshop.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;


@Entity
public class Specifications {
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int id;
	
    private String name;
    
    private String specValue;
       
    @ManyToMany(mappedBy = "specifications", fetch = FetchType.LAZY)
    List<Categories> categories = new ArrayList<>();
       
	public Specifications() {
		
	}

	
   
	public Specifications(int id, String name, String specValue, ArrayList<Categories> categories) {
		
		this.id = id;
		this.name = name;
		this.specValue = specValue;
		this.categories = categories;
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

	public String getSpecValue() {
		return specValue;
	}

	public void setSpecValue(String specValue) {
		this.specValue = specValue;
	}



	public List<Categories> getCategories() {
		return categories;
	}



	public void setCategories(ArrayList<Categories> categories) {
		this.categories = categories;
	}
	
	
	  
}
