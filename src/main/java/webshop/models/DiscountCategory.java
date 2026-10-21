package webshop.models;

public class DiscountCategory {
	
	
    private String product_category;
    
    
    private String description;
 
 
 
     public DiscountCategory() {
 	
     }




	 public DiscountCategory(String product_category, String description) {
		
		this.product_category = product_category;
		this.description = description;
	}




	 public String getProduct_category() {
		return product_category;
	}




	 public void setProduct_category(String product_category) {
		 this.product_category = product_category;
	 }




	 public String getDescription() {
		 return description;
	 }




	 public void setDescription(String description) {
		 this.description = description;
	 }



}
