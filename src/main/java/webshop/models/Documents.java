package webshop.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Documents {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String dxf_file;
	
	private String dxf_path;
	
	private String stp_file;
	
	private String stp_path;
	
	private String cutting_conditions;
	
	private String cutting_conditions_path;
	
	private String date_creation;
	
	private String date_update;
	
	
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
	

	public Documents() {
		
	}


	

	public Documents(int id, String dxf_file, String dxf_path, String stp_file, String stp_path,
			String cutting_conditions, String cutting_conditions_path, String date_creation, String date_update,
			Taps productTap, Drills productDrill, Mills productEndMill, Reamers productReamer,
			Indexables productIndexable, Gauges productGauge) {
		
		this.id = id;
		this.dxf_file = dxf_file;
		this.dxf_path = dxf_path;
		this.stp_file = stp_file;
		this.stp_path = stp_path;
		this.cutting_conditions = cutting_conditions;
		this.cutting_conditions_path = cutting_conditions_path;
		this.date_creation = date_creation;
		this.date_update = date_update;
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




	public String getDxf_file() {
		return dxf_file;
	}




	public void setDxf_file(String dxf_file) {
		this.dxf_file = dxf_file;
	}




	public String getDxf_path() {
		return dxf_path;
	}




	public void setDxf_path(String dxf_path) {
		this.dxf_path = dxf_path;
	}




	public String getStp_file() {
		return stp_file;
	}




	public void setStp_file(String stp_file) {
		this.stp_file = stp_file;
	}




	public String getStp_path() {
		return stp_path;
	}




	public void setStp_path(String stp_path) {
		this.stp_path = stp_path;
	}




	public String getCutting_conditions() {
		return cutting_conditions;
	}




	public void setCutting_conditions(String cutting_conditions) {
		this.cutting_conditions = cutting_conditions;
	}




	public String getCutting_conditions_path() {
		return cutting_conditions_path;
	}




	public void setCutting_conditions_path(String cutting_conditions_path) {
		this.cutting_conditions_path = cutting_conditions_path;
	}




	public String getDate_creation() {
		return date_creation;
	}




	public void setDate_creation(String date_creation) {
		this.date_creation = date_creation;
	}




	public String getDate_update() {
		return date_update;
	}




	public void setDate_update(String date_update) {
		this.date_update = date_update;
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
