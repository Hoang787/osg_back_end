package webshop.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;


@Entity
public class Reamers extends Products  {
	
	
	
	private String cutting_diameter;
	
	private String usable_length;
	
	private String total_length;  
	
	private String tool_material;
	
	private String coating;
	
	private String shank_diameter;
	
    private String thread_chamfer_length;
    
    private String depth_cut_maximum;
    
    private String peripheral_cutting_edge;
    
    private String a_brand;
    
    
    @OneToOne(mappedBy = "productReamer", cascade = CascadeType.ALL)
	private Images prod_images;
	  
	@OneToOne(mappedBy = "productReamer", cascade = CascadeType.ALL)
	private Materials prod_materials;
    
	@OneToOne(mappedBy = "productReamer", cascade = CascadeType.ALL)
	private Documents prod_documents;
    
	public Reamers() {
		
	}
	



	public Reamers(String cutting_diameter, String usable_length, String total_length, String tool_material,
			String coating, String shank_diameter, String thread_chamfer_length, String depth_cut_maximum,
			String peripheral_cutting_edge, String a_brand, Images prod_images, Materials prod_materials,
			Documents prod_documents) {
		
		this.cutting_diameter = cutting_diameter;
		this.usable_length = usable_length;
		this.total_length = total_length;
		this.tool_material = tool_material;
		this.coating = coating;
		this.shank_diameter = shank_diameter;
		this.thread_chamfer_length = thread_chamfer_length;
		this.depth_cut_maximum = depth_cut_maximum;
		this.peripheral_cutting_edge = peripheral_cutting_edge;
		this.a_brand = a_brand;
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




	public String getUsable_length() {
		return usable_length;
	}




	public void setUsable_length(String usable_length) {
		this.usable_length = usable_length;
	}




	public String getTotal_length() {
		return total_length;
	}




	public void setTotal_length(String total_length) {
		this.total_length = total_length;
	}




	public String getTool_material() {
		return tool_material;
	}




	public void setTool_material(String tool_material) {
		this.tool_material = tool_material;
	}




	public String getCoating() {
		return coating;
	}




	public void setCoating(String coating) {
		this.coating = coating;
	}




	public String getShank_diameter() {
		return shank_diameter;
	}




	public void setShank_diameter(String shank_diameter) {
		this.shank_diameter = shank_diameter;
	}




	public String getThread_chamfer_length() {
		return thread_chamfer_length;
	}




	public void setThread_chamfer_length(String thread_chamfer_length) {
		this.thread_chamfer_length = thread_chamfer_length;
	}




	public String getDepth_cut_maximum() {
		return depth_cut_maximum;
	}




	public void setDepth_cut_maximum(String depth_cut_maximum) {
		this.depth_cut_maximum = depth_cut_maximum;
	}




	public String getPeripheral_cutting_edge() {
		return peripheral_cutting_edge;
	}




	public void setPeripheral_cutting_edge(String peripheral_cutting_edge) {
		this.peripheral_cutting_edge = peripheral_cutting_edge;
	}




	public String getA_brand() {
		return a_brand;
	}




	public void setA_brand(String a_brand) {
		this.a_brand = a_brand;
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
