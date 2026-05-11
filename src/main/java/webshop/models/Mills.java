package webshop.models;

import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
public class Mills extends Products {

	

	  private String cutting_diameter;
	  
	  private String groove_length;
	  
	  private String shank_diameter;
	  
	  private String usable_length;
	  
	  private String corner_radius;
	  
	  private String geometry;
	  
      private String peripheral_cutting_edge;
	  
	  private String functional_length;
	  
	  private String shank_type;
	  
	  private String depth_cut_maximum;
	  
	  private String tool_material;
	  
	  private String internal_coolant_ic;
	  
	  private String a_brand;
	  
	  private String usable_length_diameter_rate;
	    
	  private ArrayList<String> suggestions;
	  
	  @OneToOne(mappedBy = "productEndMill", cascade = CascadeType.ALL)
	  private Images prod_images;
	  
	  @OneToOne(mappedBy = "productEndMill", cascade = CascadeType.ALL)
	  private Materials prod_materials;
	  
	  @OneToOne(mappedBy = "productEndMill", cascade = CascadeType.ALL)
	  private Documents prod_documents;
	   
	  public Mills() {
		
	}



	  public Mills(String cutting_diameter, String groove_length, String shank_diameter, String usable_length,
			String corner_radius, String geometry, String peripheral_cutting_edge, String functional_length,
			String shank_type, String depth_cut_maximum, String tool_material, String internal_coolant_ic,
			String a_brand, String usable_length_diameter_rate, ArrayList<String> suggestions, Images prod_images,
			Materials prod_materials, Documents prod_documents) {
		
		this.cutting_diameter = cutting_diameter;
		this.groove_length = groove_length;
		this.shank_diameter = shank_diameter;
		this.usable_length = usable_length;
		this.corner_radius = corner_radius;
		this.geometry = geometry;
		this.peripheral_cutting_edge = peripheral_cutting_edge;
		this.functional_length = functional_length;
		this.shank_type = shank_type;
		this.depth_cut_maximum = depth_cut_maximum;
		this.tool_material = tool_material;
		this.internal_coolant_ic = internal_coolant_ic;
		this.a_brand = a_brand;
		this.usable_length_diameter_rate = usable_length_diameter_rate;
		this.suggestions = suggestions;
		this.prod_images = prod_images;
		this.prod_materials = prod_materials;
		this.prod_documents = prod_documents;
	}



	  public String getCutting_diameter() {
		  return cutting_diameter;
	  }



	  public void setCutting_diameter(String cutting_diameter) {
		  this.cutting_diameter = cutting_diameter;
	  }



	  public String getGroove_length() {
		  return groove_length;
	  }



	  public void setGroove_length(String groove_length) {
		  this.groove_length = groove_length;
	  }



	  public String getShank_diameter() {
		  return shank_diameter;
	  }



	  public void setShank_diameter(String shank_diameter) {
		  this.shank_diameter = shank_diameter;
	  }



	  public String getUsable_length() {
		  return usable_length;
	  }



	  public void setUsable_length(String usable_length) {
		  this.usable_length = usable_length;
	  }



	  public String getCorner_radius() {
		  return corner_radius;
	  }



	  public void setCorner_radius(String corner_radius) {
		  this.corner_radius = corner_radius;
	  }



	  public String getGeometry() {
		  return geometry;
	  }



	  public void setGeometry(String geometry) {
		  this.geometry = geometry;
	  }



	  public String getPeripheral_cutting_edge() {
		  return peripheral_cutting_edge;
	  }



	  public void setPeripheral_cutting_edge(String peripheral_cutting_edge) {
		  this.peripheral_cutting_edge = peripheral_cutting_edge;
	  }



	  public String getFunctional_length() {
		  return functional_length;
	  }



	  public void setFunctional_length(String functional_length) {
		  this.functional_length = functional_length;
	  }



	  public String getShank_type() {
		  return shank_type;
	  }



	  public void setShank_type(String shank_type) {
		  this.shank_type = shank_type;
	  }



	  public String getDepth_cut_maximum() {
		  return depth_cut_maximum;
	  }



	  public void setDepth_cut_maximum(String depth_cut_maximum) {
		  this.depth_cut_maximum = depth_cut_maximum;
	  }



	  public String getTool_material() {
		  return tool_material;
	  }



	  public void setTool_material(String tool_material) {
		  this.tool_material = tool_material;
	  }



	  public String getInternal_coolant_ic() {
		  return internal_coolant_ic;
	  }



	  public void setInternal_coolant_ic(String internal_coolant_ic) {
		  this.internal_coolant_ic = internal_coolant_ic;
	  }



	  public String getA_brand() {
		  return a_brand;
	  }



	  public void setA_brand(String a_brand) {
		  this.a_brand = a_brand;
	  }



	  public String getUsable_length_diameter_rate() {
		  return usable_length_diameter_rate;
	  }



	  public void setUsable_length_diameter_rate(String usable_length_diameter_rate) {
		  this.usable_length_diameter_rate = usable_length_diameter_rate;
	  }



	  public ArrayList<String> getSuggestions() {
		  return suggestions;
	  }



	  public void setSuggestions(ArrayList<String> suggestions) {
		  this.suggestions = suggestions;
	  }



	  public Images getProd_images() {
		  return prod_images;
	  }



	  public void setProd_images(Images prod_images) {
		  this.prod_images = prod_images;
	  }



	  public Materials getProd_materials() {
		  return prod_materials;
	  }



	  public void setProd_materials(Materials prod_materials) {
		  this.prod_materials = prod_materials;
	  }



	  public Documents getProd_documents() {
		  return prod_documents;
	  }



	  public void setProd_documents(Documents prod_documents) {
		  this.prod_documents = prod_documents;
	  }

	  
}
