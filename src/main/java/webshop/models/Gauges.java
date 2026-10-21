package webshop.models;

import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;


@Entity
public class Gauges extends Products{
    
	
	private String gauge_size;
	
	private String gauge_pitch;
	
	private String gauge_sleeve;
	
	private String gauge_measurable_depth;
	
	private String total_length;
	
	private String shank_diameter;
	
	private String applicable_body;
	
	private String geometry;
	
	private String thread_length;
	
	private String a_brand;
		
	private ArrayList<String> suggestions = new ArrayList<>();
	
	
	  @OneToOne(mappedBy = "productGauge", cascade = CascadeType.ALL)
	  private Images prod_images;
	  
	  @OneToOne(mappedBy = "productGauge", cascade = CascadeType.ALL)
	  private Materials prod_materials;
	  
	  
	  @OneToOne(mappedBy = "productGauge", cascade = CascadeType.ALL)
	  private Documents prod_documents;
	

	public Gauges() {
		
	}



	public Gauges(String gauge_size, String gauge_pitch, String gauge_sleeve, String gauge_measurable_depth,
			String total_length, String shank_diameter, String applicable_body, String geometry, String thread_length,
			String a_brand, ArrayList<String> suggestions, Images prod_images, Materials prod_materials,
			Documents prod_documents) {
		
		this.gauge_size = gauge_size;
		this.gauge_pitch = gauge_pitch;
		this.gauge_sleeve = gauge_sleeve;
		this.gauge_measurable_depth = gauge_measurable_depth;
		this.total_length = total_length;
		this.shank_diameter = shank_diameter;
		this.applicable_body = applicable_body;
		this.geometry = geometry;
		this.thread_length = thread_length;
		this.a_brand = a_brand;
		this.suggestions = suggestions;
		this.prod_images = prod_images;
		this.prod_materials = prod_materials;
		this.prod_documents = prod_documents;
	}



	public String getGauge_size() {
		return gauge_size;
	}



	public void setGauge_size(String gauge_size) {
		this.gauge_size = gauge_size;
	}



	public String getGauge_pitch() {
		return gauge_pitch;
	}



	public void setGauge_pitch(String gauge_pitch) {
		this.gauge_pitch = gauge_pitch;
	}



	public String getGauge_sleeve() {
		return gauge_sleeve;
	}



	public void setGauge_sleeve(String gauge_sleeve) {
		this.gauge_sleeve = gauge_sleeve;
	}



	public String getGauge_measurable_depth() {
		return gauge_measurable_depth;
	}



	public void setGauge_measurable_depth(String gauge_measurable_depth) {
		this.gauge_measurable_depth = gauge_measurable_depth;
	}



	public String getTotal_length() {
		return total_length;
	}



	public void setTotal_length(String total_length) {
		this.total_length = total_length;
	}



	public String getShank_diameter() {
		return shank_diameter;
	}



	public void setShank_diameter(String shank_diameter) {
		this.shank_diameter = shank_diameter;
	}



	public String getApplicable_body() {
		return applicable_body;
	}



	public void setApplicable_body(String applicable_body) {
		this.applicable_body = applicable_body;
	}



	public String getGeometry() {
		return geometry;
	}



	public void setGeometry(String geometry) {
		this.geometry = geometry;
	}



	public String getThread_length() {
		return thread_length;
	}



	public void setThread_length(String thread_length) {
		this.thread_length = thread_length;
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
