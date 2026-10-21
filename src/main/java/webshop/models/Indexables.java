package webshop.models;

import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;

@Entity
public class Indexables extends Products {


	
	private String cutting_diameter;	
	
    private String shank_diameter;
    
    private String usable_length;
    
    private String number_cutting_edge;
	  
    private String functional_length;
    
    private String head_length;
    
    private String full_cutting_length;
	  
	private String total_length;
	  
	private String depth_cut_maximum;
	
	private String groove_length;
	
	private String tool_type;
	
	private String internal_coolant_ic;
	
	private String a_brand;
	
	
	@Column(length = 1000)
	private ArrayList<String> suggestions;
	

	  @OneToOne(mappedBy = "productIndexable", cascade = CascadeType.ALL)
	  private Images prod_images;
		  
		
	  @OneToOne(mappedBy = "productIndexable", cascade = CascadeType.ALL)
	  private Materials prod_materials;
	  
	  @OneToOne(mappedBy = "productIndexable", cascade = CascadeType.ALL)
	  private Documents prod_documents;
	
	

	public Indexables() {
		
	}


	
  
	public Indexables(String cutting_diameter, String shank_diameter, String usable_length,
			String peripheral_cutting_edge, String functional_length, String head_length, String full_cutting_length,
			String total_length, String depth_cut_maximum, String groove_length, String tool_type,
			String internal_coolant_ic, String a_brand, ArrayList<String> suggestions, Images prod_images,
			Materials prod_materials, Documents prod_documents) {
		
		this.cutting_diameter = cutting_diameter;
		this.shank_diameter = shank_diameter;
		this.usable_length = usable_length;
		this.number_cutting_edge = peripheral_cutting_edge;
		this.functional_length = functional_length;
		this.head_length = head_length;
		this.full_cutting_length = full_cutting_length;
		this.total_length = total_length;
		this.depth_cut_maximum = depth_cut_maximum;
		this.groove_length = groove_length;
		this.tool_type = tool_type;
		this.internal_coolant_ic = internal_coolant_ic;
		this.a_brand = a_brand;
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



   
	public String getNumber_cutting_edge() {
		return number_cutting_edge;
	}




	public void setNumber_cutting_edge(String number_cutting_edge) {
		this.number_cutting_edge = number_cutting_edge;
	}




	public String getFunctional_length() {
		return functional_length;
	}




	public void setFunctional_length(String functional_length) {
		this.functional_length = functional_length;
	}




	public String getHead_length() {
		return head_length;
	}




	public void setHead_length(String head_length) {
		this.head_length = head_length;
	}




	public String getFull_cutting_length() {
		return full_cutting_length;
	}




	public void setFull_cutting_length(String full_cutting_length) {
		this.full_cutting_length = full_cutting_length;
	}




	public String getTotal_length() {
		return total_length;
	}




	public void setTotal_length(String total_length) {
		this.total_length = total_length;
	}




	public String getDepth_cut_maximum() {
		return depth_cut_maximum;
	}




	public void setDepth_cut_maximum(String depth_cut_maximum) {
		this.depth_cut_maximum = depth_cut_maximum;
	}




	public String getGroove_length() {
		return groove_length;
	}




	public void setGroove_length(String groove_length) {
		this.groove_length = groove_length;
	}




	public String getTool_type() {
		return tool_type;
	}




	public void setTool_type(String tool_type) {
		this.tool_type = tool_type;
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



	
}
