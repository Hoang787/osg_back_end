package webshop.models;

public class DiscountProduct {
	
	
	 private String item;
	    
	    
	 private String description;
	 
	 

	 public DiscountProduct() {
		
	}


	 public DiscountProduct(String item, String description) {
		
		this.item = item;
		this.description = description;
	 }


	 public String getItem() {
		 return item;
	 }


	 public void setItem(String item) {
		 this.item = item;
	 }


	 public String getDescription() {
		 return description;
	 }


	 public void setDescription(String description) {
		 this.description = description;
	 }
	 
	 
	
}
