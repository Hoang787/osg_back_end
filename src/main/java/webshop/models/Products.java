package webshop.models;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.api.client.json.Json;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;


	

@MappedSuperclass
public class Products {

	  	 
	  @Id
	  private String sku;
	 	 
	  private String name;
	  
	  private String categories;
	  
	  private String family;

	  private String size;
	  
	 
	  @Column(length = 2000)
	  private ArrayList<String> features;

	  private String description;
	  
	  private String shipment;

	  private String brand;
	  
	  private String country;

	  private String enabled;

	  private String compiere_product_id;
	  
	  private String w_store;
	  
	  private String webshop_show_stores;
	  
	  @Column(name = "ranking_by_edp")
	  private String rankingByEdp;
	  
	  @Column(name = "ranking_h")
	  private String rankingByh;
	  
	  @Column(name = "ranking_k")
	  private String rankingByk;
	  
	  @Column(name = "ranking_m")
	  private String rankingBym;
	  
	  @Column(name = "ranking_n")
	  private String rankingByn;
	  
	  @Column(name = "ranking_o")
	  private String rankingByo;
	  
	  @Column(name = "ranking_p")
	  private String rankingByp;
	  
	  @Column(name = "ranking_s")
	  private String rankingBys;
	  
      private String created;
	  
	  private String updated;
	  
	  private String stock;
	  	  
	  private String price;
	  

	  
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


	  public String getCategories() {
		  return categories;
	  }


	  public void setCategories(String categories) {
		  this.categories = categories;
	  }


	  public String getFamily() {
		  return family;
	  }


	  public void setFamily(String family) {
		  this.family = family;
	  }


	  public String getSize() {
		  return size;
	  }


	  public void setSize(String size) {
		  this.size = size;
	  }


	  public ArrayList<String> getFeatures() {
		  return features;
	  }


	  public void setFeatures(ArrayList<String> features) {
		  this.features = features;
	  }


	  public String getDescription() {
		  return description;
	  }


	  public void setDescription(String description) {
		  this.description = description;
	  }


	  public String getShipment() {
		  return shipment;
	  }


	  public void setShipment(String shipment) {
		  this.shipment = shipment;
	  }


	  public String getBrand() {
		  return brand;
	  }


	  public void setBrand(String brand) {
		  this.brand = brand;
	  }


	  public String getCountry() {
		  return country;
	  }


	  public void setCountry(String country) {
		  this.country = country;
	  }


	  public String getEnabled() {
		  return enabled;
	  }


	  public void setEnabled(String enabled) {
		  this.enabled = enabled;
	  }


	  public String getCompiere_product_id() {
		  return compiere_product_id;
	  }


	  public void setCompiere_product_id(String compiere_product_id) {
		  this.compiere_product_id = compiere_product_id;
	  }


	  public String getW_store() {
		  return w_store;
	  }


	  public void setW_store(String w_store) {
		  this.w_store = w_store;
	  }


	  public String getWebshop_show_stores() {
		  return webshop_show_stores;
	  }


	  public void setWebshop_show_stores(String webshop_show_stores) {
		  this.webshop_show_stores = webshop_show_stores;
	  }


	  public String getCreated() {
		  return created;
	  }


	  public void setCreated(String created) {
		  this.created = created;
	  }


	  public String getUpdated() {
		  return updated;
	  }


	  public void setUpdated(String updated) {
		  this.updated = updated;
	  }




	  public String getRankingByEdp() {
		  return rankingByEdp;
	  }


	  public void setRankingByEdp(String rankingByEdp) {
		  this.rankingByEdp = rankingByEdp;
	  }


	  public String getRankingByh() {
		  return rankingByh;
	  }


	  public void setRankingByh(String rankingByh) {
		  this.rankingByh = rankingByh;
	  }


	  public String getRankingByk() {
		  return rankingByk;
	  }


	  public void setRankingByk(String rankingByk) {
		  this.rankingByk = rankingByk;
	  }


	  public String getRankingBym() {
		  return rankingBym;
	  }


	  public void setRankingBym(String rankingBym) {
		  this.rankingBym = rankingBym;
	  }


	  public String getRankingByn() {
		  return rankingByn;
	  }


	  public void setRankingByn(String rankingByn) {
		  this.rankingByn = rankingByn;
	  }


	  public String getRankingByo() {
		  return rankingByo;
	  }


	  public void setRankingByo(String rankingByo) {
		  this.rankingByo = rankingByo;
	  }


	  public String getRankingByp() {
		  return rankingByp;
	  }


	  public void setRankingByp(String rankingByp) {
		  this.rankingByp = rankingByp;
	  }


	  public String getRankingBys() {
		  return rankingBys;
	  }


	  public void setRankingBys(String rankingBys) {
		  this.rankingBys = rankingBys;
	  }


	  public String getStock() {
		  return stock;
	  }


	  public void setStock(String stock) {
		  this.stock = stock;
	  }


	  public String getPrice() {
		  return price;
	  }


	  public void setPrice(String price) {
		  this.price = price;
	  }

	  
	 
}
