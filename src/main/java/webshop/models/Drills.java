package webshop.models;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;


@Entity
public class Drills extends Products {
	 
	      private String sub_family;
		  		  
		  private String total_length;

		  private String cutting_diameter;
		  
		  private String groove_length;
		  
		  private String shank_diameter;
		  
		  private String usable_length;
		  
		  private String geometry;
		  
	      private String point_angle;
		  
		  private String tolerance_cutting_diameter;
		  
		  private String shank_type;
		  
		  private String hole_depth;
		  	  
		  private String coating;
		  
		  private String tool_material;
		  
		  private String internal_coolant_ic;
		  
		  private String a_brand;
		  	  
		  private ArrayList<String> suggestions; 
		  
		  
		  @OneToOne(mappedBy = "productDrill", cascade = CascadeType.ALL)
		  private Images prod_images;
		  
		  @OneToOne(mappedBy = "productDrill", cascade = CascadeType.ALL)
		  private Materials prod_materials;
		  
		  
		  @OneToOne(mappedBy = "productDrill", cascade = CascadeType.ALL)
		  private Documents prod_documents;
		  
		  
		   
		  public Drills() {
				
		  }
		  


		  public Drills(String sub_family, String total_length, String cutting_diameter, String groove_length,
				String shank_diameter, String usable_length, String geometry, String point_angle,
				String tolerance_cutting_diameter, String shank_type, String hole_depth, String coating,
				String tool_material, String internal_coolant_ic, String a_brand, ArrayList<String> suggestions,
				Images prod_images, Materials prod_materials, Documents prod_documents) {
			
			this.sub_family = sub_family;
			this.total_length = total_length;
			this.cutting_diameter = cutting_diameter;
			this.groove_length = groove_length;
			this.shank_diameter = shank_diameter;
			this.usable_length = usable_length;
			this.geometry = geometry;
			this.point_angle = point_angle;
			this.tolerance_cutting_diameter = tolerance_cutting_diameter;
			this.shank_type = shank_type;
			this.hole_depth = hole_depth;
			this.coating = coating;
			this.tool_material = tool_material;
			this.internal_coolant_ic = internal_coolant_ic;
			this.a_brand = a_brand;
			this.suggestions = suggestions;
			this.prod_images = prod_images;
			this.prod_materials = prod_materials;
			this.prod_documents = prod_documents;
		}






		  public String getTotal_length() {
			  return total_length;
		  }



		  public void setTotal_length(String total_length) {
			  this.total_length = total_length;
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



		  public String getGeometry() {
			  return geometry;
		  }



		  public void setGeometry(String geometry) {
			  this.geometry = geometry;
		  }



		  public String getPoint_angle() {
			  return point_angle;
		  }



		  public void setPoint_angle(String point_angle) {
			  this.point_angle = point_angle;
		  }



		  public String getTolerance_cutting_diameter() {
			  return tolerance_cutting_diameter;
		  }



		  public void setTolerance_cutting_diameter(String tolerance_cutting_diameter) {
			  this.tolerance_cutting_diameter = tolerance_cutting_diameter;
		  }



		  public String getShank_type() {
			  return shank_type;
		  }



		  public void setShank_type(String shank_type) {
			  this.shank_type = shank_type;
		  }



		  public String getHole_depth() {
			  return hole_depth;
		  }



		  public void setHole_depth(String hole_depth) {
			  this.hole_depth = hole_depth;
		  }



		  public String getCoating() {
			  return coating;
		  }



		  public void setCoating(String coating) {
			  this.coating = coating;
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



		  public String getSub_family() {
			  return sub_family;
		  }



		  public void setSub_family(String sub_family) {
			  this.sub_family = sub_family;
		  }
		  
	

}
