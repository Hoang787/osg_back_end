package webshop.models;

public class CategoryDTO {
	
	private int id;
	
    private String category;
    
    private String description;
    
    private String image;
    
    private String imageCategory;
    
   
    
	public CategoryDTO() {
		
	}


	public CategoryDTO(String category, String description, String image, String imageCategory) {
		
		this.category = category;
		this.description = description;
		this.image = image;
		this.imageCategory = imageCategory;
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


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}
    
    
    

}
