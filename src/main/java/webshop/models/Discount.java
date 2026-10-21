package webshop.models;

public class Discount {
	
	
   private String name;
 
   private String description;
 
   private DiscountCategory product_category;
   
   private DiscountProduct item;
 
   private String discount;
 
   private String break_value;
 
   private String valid_from;
   
   private String valid_to;
 
   private String discount1;
 
   private String discount2;
   

     public Discount() {
 	
     }

     


	 public Discount(String name, String description, DiscountCategory product_category, DiscountProduct item,
			String discount, String break_value, String valid_from, String valid_to, String discount1,
			String discount2) {
		
		this.name = name;
		this.description = description;
		this.product_category = product_category;
		this.item = item;
		this.discount = discount;
		this.break_value = break_value;
		this.valid_from = valid_from;
		this.valid_to = valid_to;
		this.discount1 = discount1;
		this.discount2 = discount2;
	}




	 public String getName() {
		 return name;
	 }




	 public void setName(String name) {
		 this.name = name;
	 }




	 public String getDescription() {
		 return description;
	 }




	 public void setDescription(String description) {
		 this.description = description;
	 }




	 public DiscountCategory getProduct_category() {
		 return product_category;
	 }




	 public void setProduct_category(DiscountCategory product_category) {
		 this.product_category = product_category;
	 }




	 public DiscountProduct getItem() {
		 return item;
	 }




	 public void setItem(DiscountProduct item) {
		 this.item = item;
	 }




	 public String getDiscount() {
		 return discount;
	 }




	 public void setDiscount(String discount) {
		 this.discount = discount;
	 }




	 public String getBreak_value() {
		 return break_value;
	 }




	 public void setBreak_value(String break_value) {
		 this.break_value = break_value;
	 }




	 public String getValid_from() {
		 return valid_from;
	 }




	 public void setValid_from(String valid_from) {
		 this.valid_from = valid_from;
	 }




	 public String getValid_to() {
		 return valid_to;
	 }




	 public void setValid_to(String valid_to) {
		 this.valid_to = valid_to;
	 }




	 public String getDiscount1() {
		 return discount1;
	 }




	 public void setDiscount1(String discount1) {
		 this.discount1 = discount1;
	 }




	 public String getDiscount2() {
		 return discount2;
	 }




	 public void setDiscount2(String discount2) {
		 this.discount2 = discount2;
	 }



}
