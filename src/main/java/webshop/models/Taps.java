package webshop.models;

import java.util.ArrayList;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Taps extends Products {
	
	  private String sub_family;
	  
	  private String type;
	  
	  private String type_tap;
	  
	  private String thread_type;

	  private String thread_pitch;
	  
	  private String shank_diameter;
	  
	  private String din;
	  
	  private String square_dimension;
	  
	  private String hole_type_application;
	  
      private String functional_length;
	  
	  private String maximum_usefull_length;
	  
	  private String number_of_grooves;
	  
	  private String pilot_hole_diameter;
	  
	  private String thread_chamfer_length;
	  
      private String thread_chamfer_type;
	  
	  private String thread_tolerance;
	  
	  private String td;
	  
	  private String phd;
	  
	  private String phd_max;
	  
	  private String phd_min;
	  
      private String nominal_thread_inches;
      
      private String nominal_thread_diameter;
	  
	  private String coating;
	  
	  private String tool_material;
	  
	  private String internal_coolant_ic;
	  
	  private String cutting_direction;
	  
	  private String a_brand;
	  
	  private ArrayList<String> suggestions;
	  
	  
	  @OneToOne(mappedBy = "productTap", cascade = CascadeType.ALL)
	  private Images prod_images;
	  
	  @OneToOne(mappedBy = "productTap", cascade = CascadeType.ALL)
	  private Materials prod_materials;

	  @OneToOne(mappedBy = "productTap", cascade = CascadeType.ALL)
	  private Documents prod_documents;	  
	  
	  @OneToOne(mappedBy = "productTap", cascade = CascadeType.ALL)
      private Cutting_Speeds cutting_speeds;	  
	  
	  
	  public Taps() {
		
	  }
	  
      

	  public Taps(String sub_family, String type, String type_tap, String thread_type, String thread_pitch,
			String shank_diameter, String din, String square_dimension, String hole_type_application,
			String functional_length, String maximum_usefull_length, String number_of_grooves,
			String pilot_hole_diameter, String thread_chamfer_length, String thread_chamfer_type,
			String thread_tolerance, String td, String phd, String phd_max, String phd_min,
			String nominal_thread_inches, String nominal_thread_diameter, String coating, String tool_material,
			String internal_coolant_ic, String cutting_direction, String a_brand, ArrayList<String> suggestions,
			Images prod_images, Materials prod_materials, Documents prod_documents, Cutting_Speeds cutting_speeds) {
		
		this.sub_family = sub_family;
		this.type = type;
		this.type_tap = type_tap;
		this.thread_type = thread_type;
		this.thread_pitch = thread_pitch;
		this.shank_diameter = shank_diameter;
		this.din = din;
		this.square_dimension = square_dimension;
		this.hole_type_application = hole_type_application;
		this.functional_length = functional_length;
		this.maximum_usefull_length = maximum_usefull_length;
		this.number_of_grooves = number_of_grooves;
		this.pilot_hole_diameter = pilot_hole_diameter;
		this.thread_chamfer_length = thread_chamfer_length;
		this.thread_chamfer_type = thread_chamfer_type;
		this.thread_tolerance = thread_tolerance;
		this.td = td;
		this.phd = phd;
		this.phd_max = phd_max;
		this.phd_min = phd_min;
		this.nominal_thread_inches = nominal_thread_inches;
		this.nominal_thread_diameter = nominal_thread_diameter;
		this.coating = coating;
		this.tool_material = tool_material;
		this.internal_coolant_ic = internal_coolant_ic;
		this.cutting_direction = cutting_direction;
		this.a_brand = a_brand;
		this.suggestions = suggestions;
		this.prod_images = prod_images;
		this.prod_materials = prod_materials;
		this.prod_documents = prod_documents;
		this.cutting_speeds = cutting_speeds;
	}



	  public String getType() {
		  return type;
	  }



	  public void setType(String type) {
		  this.type = type;
	  }



	  public String getType_tap() {
		  return type_tap;
	  }



	  public void setType_tap(String type_tap) {
		  this.type_tap = type_tap;
	  }



	  public String getThread_type() {
		  return thread_type;
	  }



	  public void setThread_type(String thread_type) {
		  this.thread_type = thread_type;
	  }



	  public String getThread_pitch() {
		  return thread_pitch;
	  }



	  public void setThread_pitch(String thread_pitch) {
		  this.thread_pitch = thread_pitch;
	  }



	  public String getShank_diameter() {
		  return shank_diameter;
	  }



	  public void setShank_diameter(String shank_diameter) {
		  this.shank_diameter = shank_diameter;
	  }



	  public String getDin() {
		  return din;
	  }



	  public void setDin(String din) {
		  this.din = din;
	  }



	  public String getSquare_dimension() {
		  return square_dimension;
	  }



	  public void setSquare_dimension(String square_dimension) {
		  this.square_dimension = square_dimension;
	  }



	  public String getHole_type_application() {
		  return hole_type_application;
	  }



	  public void setHole_type_application(String hole_type_application) {
		  this.hole_type_application = hole_type_application;
	  }



	  public String getFunctional_length() {
		  return functional_length;
	  }



	  public void setFunctional_length(String functional_length) {
		  this.functional_length = functional_length;
	  }



	  public String getMaximum_usefull_length() {
		  return maximum_usefull_length;
	  }



	  public void setMaximum_usefull_length(String maximum_usefull_length) {
		  this.maximum_usefull_length = maximum_usefull_length;
	  }



	  public String getNumber_of_grooves() {
		  return number_of_grooves;
	  }



	  public void setNumber_of_grooves(String number_of_grooves) {
		  this.number_of_grooves = number_of_grooves;
	  }



	  public String getPilot_hole_diameter() {
		  return pilot_hole_diameter;
	  }



	  public void setPilot_hole_diameter(String pilot_hole_diameter) {
		  this.pilot_hole_diameter = pilot_hole_diameter;
	  }



	  public String getThread_chamfer_length() {
		  return thread_chamfer_length;
	  }



	  public void setThread_chamfer_length(String thread_chamfer_length) {
		  this.thread_chamfer_length = thread_chamfer_length;
	  }



	  public String getThread_chamfer_type() {
		  return thread_chamfer_type;
	  }



	  public void setThread_chamfer_type(String thread_chamfer_type) {
		  this.thread_chamfer_type = thread_chamfer_type;
	  }



	  public String getThread_tolerance() {
		  return thread_tolerance;
	  }



	  public void setThread_tolerance(String thread_tolerance) {
		  this.thread_tolerance = thread_tolerance;
	  }



	  public String getTd() {
		  return td;
	  }



	  public void setTd(String td) {
		  this.td = td;
	  }



	  public String getPhd() {
		  return phd;
	  }



	  public void setPhd(String phd) {
		  this.phd = phd;
	  }



	  public String getPhd_max() {
		  return phd_max;
	  }



	  public void setPhd_max(String phd_max) {
		  this.phd_max = phd_max;
	  }



	  public String getPhd_min() {
		  return phd_min;
	  }



	  public void setPhd_min(String phd_min) {
		  this.phd_min = phd_min;
	  }



	  public String getNominal_thread_inches() {
		  return nominal_thread_inches;
	  }



	  public void setNominal_thread_inches(String nominal_thread_inches) {
		  this.nominal_thread_inches = nominal_thread_inches;
	  }



	  public String getNominal_thread_diameter() {
		  return nominal_thread_diameter;
	  }



	  public void setNominal_thread_diameter(String nominal_thread_diameter) {
		  this.nominal_thread_diameter = nominal_thread_diameter;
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



	  public String getCutting_direction() {
		  return cutting_direction;
	  }



	  public void setCutting_direction(String cutting_direction) {
		  this.cutting_direction = cutting_direction;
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



	  public Cutting_Speeds getCutting_speeds() {
		  return cutting_speeds;
	  }



	  public void setCutting_speeds(Cutting_Speeds cutting_speeds) {
		  this.cutting_speeds = cutting_speeds;
	  }



	  public String getSub_family() {
		  return sub_family;
	  }



	  public void setSub_family(String sub_family) {
		  this.sub_family = sub_family;
	  }

 	  
  	  
}
