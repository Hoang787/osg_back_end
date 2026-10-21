package webshop.models;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Materials {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(length = 1000)
	private ArrayList<String> application_material_name;
	
	@Column(length = 1000)
	private ArrayList<String> application_material_path;
	
    private String material_name;
	
    @Column(length = 1000)
	private ArrayList<String> material_path;
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_tap", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Taps productTap;
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_drill", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Drills productDrill;

	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_mill", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Mills productEndMill;
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_reamer", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Reamers productReamer;
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_indexable", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Indexables productIndexable;
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_gauge", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Gauges productGauge;
	
	
	
	public Materials() {
		
	}


	

	public Materials(int id, ArrayList<String> application_material_name, ArrayList<String> application_material_path,
			String material_name, ArrayList<String> material_path, Taps productTap, Drills productDrill,
			Mills productEndMill, Reamers productReamer, Indexables productIndexable, Gauges productGauge) {
		
		this.id = id;
		this.application_material_name = application_material_name;
		this.application_material_path = application_material_path;
		this.material_name = material_name;
		this.material_path = material_path;
		this.productTap = productTap;
		this.productDrill = productDrill;
		this.productEndMill = productEndMill;
		this.productReamer = productReamer;
		this.productIndexable = productIndexable;
		this.productGauge = productGauge;
	}




	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
	}




	public ArrayList<String> getApplication_material_name() {
		return application_material_name;
	}




	public void setApplication_material_name(ArrayList<String> application_material_name) {
		this.application_material_name = application_material_name;
	}




	public ArrayList<String> getApplication_material_path() {
		return application_material_path;
	}




	public void setApplication_material_path(ArrayList<String> application_material_path) {
		this.application_material_path = application_material_path;
	}




	public String getMaterial_name() {
		return material_name;
	}




	public void setMaterial_name(String material_name) {
		this.material_name = material_name;
	}




	public ArrayList<String> getMaterial_path() {
		return material_path;
	}




	public void setMaterial_path(ArrayList<String> material_path) {
		this.material_path = material_path;
	}




	public Taps getProductTap() {
		return productTap;
	}




	public void setProductTap(Taps productTap) {
		this.productTap = productTap;
	}




	public Drills getProductDrill() {
		return productDrill;
	}




	public void setProductDrill(Drills productDrill) {
		this.productDrill = productDrill;
	}




	public Mills getProductEndMill() {
		return productEndMill;
	}




	public void setProductEndMill(Mills productEndMill) {
		this.productEndMill = productEndMill;
	}




	public Reamers getProductReamer() {
		return productReamer;
	}




	public void setProductReamer(Reamers productReamer) {
		this.productReamer = productReamer;
	}




	public Indexables getProductIndexable() {
		return productIndexable;
	}




	public void setProductIndexable(Indexables productIndexable) {
		this.productIndexable = productIndexable;
	}




	public Gauges getProductGauge() {
		return productGauge;
	}




	public void setProductGauge(Gauges productGauge) {
		this.productGauge = productGauge;
	}


}
