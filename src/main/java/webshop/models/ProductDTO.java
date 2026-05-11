package webshop.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

public class ProductDTO {
	
	  private String sku;
		 
	  private String name;
	  
	  @Column(length = 1000)
	  private ArrayList<String> features;
	  
	  private String compiere_product_id;
	  
	  private String stock;
	  
	  private Images images;
	  
	  private Materials materials;
	  
	 	  	  	  	  
	  public ProductDTO() {
		
	  }
	  
	  
	  public ProductDTO(String sku) {
		  this.sku = sku;
	  }


	  public ProductDTO(String sku, String name) {
		 this.sku = sku;
		 this.name = name;
	  }


	  public ProductDTO(String sku, String name, String compiere_product_id, Images images) {
		
		this.sku = sku;
		this.name = name;
		this.compiere_product_id = compiere_product_id;
		this.images = images;
	  }
	  
	  
	  public ProductDTO(String sku, String name, String compiere_product_id, String stock, Images images) {
			
			this.sku = sku;
			this.name = name;
			this.compiere_product_id = compiere_product_id;
			this.stock = stock;
			this.images = images;
	  }
	  
	  

	  public ProductDTO(String sku, String name, ArrayList<String> features, String compiere_product_id, String stock,
			Images images, Materials materials) {
		
		this.sku = sku;
		this.name = name;
		this.features = features;
		this.compiere_product_id = compiere_product_id;
		this.stock = stock;
		this.images = images;
		this.materials = materials;
	}
	  
	  
	 

	 


	  public ProductDTO(Products prod) {
		    this.sku = prod.getSku();
			this.name = prod.getName();
			this.images = null;
	  }
	  
	  

	  public String getSku() {
		  return sku;
	  }

	  public void setSku(String sku) {
		  this.sku = sku;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public Images getImages() {
		  return images;
	  }

	  public void setImages(Images images) {
		  this.images = images;
	  }


	  public String getCompiere_product_id() {
		  return compiere_product_id;
	  }


	  public void setCompiere_product_id(String compiere_product_id) {
		  this.compiere_product_id = compiere_product_id;
	  }


	  public String getStock() {
		  return stock;
	  }


	  public void setStock(String stock) {
		  this.stock = stock;
	  }


	  public Materials getMaterials() {
		  return materials;
	  }


	  public void setMaterials(Materials materials) {
		  this.materials = materials;
	  }


	  public List<String> getFeatures() {
		  return features;
	  }


	  public void setFeatures(ArrayList<String> features) {
		  this.features = features;
	  }

	  
	  
}
