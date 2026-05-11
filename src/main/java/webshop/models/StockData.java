package webshop.models;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StockData {
	
	  @JsonProperty("PRODUCT_ID")
	  private String product_id;
	    
	  @JsonProperty("PRODUCT_CODE")
	  private String product_code;
	  
	  @JsonProperty("PRODUCT_NAME")
      private String product_name;
      
	  @JsonProperty("PACK_QTY")
      private String pack_qty; 
	
	  @JsonProperty("STOCK")
      private ArrayList<Stock> stock;
	
	
	  public StockData() {
		
	  }

    
	  public StockData(String product_id, String product_code, String product_name, String pack_qty, ArrayList<Stock> stock) {
		
		this.product_id = product_id;
		this.product_code = product_code;
		this.product_name = product_name;
		this.pack_qty = pack_qty;
		this.stock = stock;
	}



	  public String getProduct_id() {
		  return this.product_id;
	  }



	  public void setProduct_id(String product_id) {
		  this.product_id = product_id;
	  }



	  public String getProduct_code() {
		  return this.product_code;
	  }



	  public void setProduct_code(String product_code) {
		  this.product_code = product_code;
	  }



	  public String getProduct_name() {
		  return this.product_name;
	  }



	  public void setProduct_name(String product_name) {
		  this.product_name = product_name;
	  }



	  public String getPack_qty() {
		  return this.pack_qty;
	  }



	  public void setPack_qty(String pack_qty) {
		  this.pack_qty = pack_qty;
	  }



	  public ArrayList<Stock> getStock() {
		  return this.stock;
	  }



	  public void setStock(ArrayList<Stock> stock) {
		  this.stock = stock;
	  }

    
}