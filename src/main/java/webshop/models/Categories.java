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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;



@Entity
public class Categories {
   
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int id;
	
    private String category;
    
    private String description;
    
    private String image;
    
    private String imageCategory;
    
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
      name = "categorie_specs", 
      joinColumns = @JoinColumn(name = "categ_id"), 
      inverseJoinColumns = @JoinColumn(name = "spec_id"))   
    List<Specifications> specifications = new ArrayList<>();
             

	public Categories() {
	
	}


    
	public Categories(int id, String category, String description, String image, String imageCategory,
			ArrayList<Specifications> specifications) {
		
		this.id = id;
		this.category = category;
		this.description = description;
		this.image = image;
		this.imageCategory = imageCategory;
		this.specifications = specifications;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getCategory() {
		return category;
	}



	public void setCategory(String category) {
		this.category = category;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public String getImage() {
		return image;
	}



	public void setImage(String image) {
		this.image = image;
	}



	public String getImageCategory() {
		return imageCategory;
	}



	public void setImageCategory(String imageCategory) {
		this.imageCategory = imageCategory;
	}



	public List<Specifications> getSpecifications() {
		return specifications;
	}



	public void setSpecifications(ArrayList<Specifications> specifications) {
		this.specifications = specifications;
	}


}
