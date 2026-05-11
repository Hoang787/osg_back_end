package webshop.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Stock {

	 @JsonProperty("WAREHOUSE_ID")
	 private String warehouse_id;
     
	 @JsonProperty("WAREHOUSE_NAME")
	 private String warehouse_name;
     
	 @JsonProperty("STOCK_QTY")
	 private String stock_qty; 
	
	
	  public Stock() {
		
	  }


	  public Stock(String warehouse_id, String warehouse_name, String stock_qty) {
		
		this.warehouse_id = warehouse_id;
		this.warehouse_name = warehouse_name;
		this.stock_qty = stock_qty;
	  }


	  public String getWarehouse_id() {
		  return warehouse_id;
	  }


	  public void setWarehouse_id(String warehouse_id) {
		  this.warehouse_id = warehouse_id;
	  }


	  public String getWarehouse_name() {
		  return warehouse_name;
	  }


	  public void setWarehouse_name(String warehouse_name) {
		  this.warehouse_name = warehouse_name;
	  }


	  public String getStock_qty() {
		  return stock_qty;
	  }


	  public void setStock_qty(String stock_qty) {
		  this.stock_qty = stock_qty;
	  }
	  
	  
	  
}
