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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;


@Entity
public class Images {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(length = 1000)
	private ArrayList<String> product_icons;
	
	@Column(length = 1000)
	private ArrayList<String> product_icons_file_path;

    private String product_images;
	
	private ArrayList<String> product_images_file_path;
	
    private String drawings;
	
    @Column(length = 1000)
	private ArrayList<String> drawings_file_path;
	
	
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
	

	public Images() {
		
	}


   

	public Images(int id, ArrayList<String> product_icons, ArrayList<String> product_icons_file_path,
			String product_images, ArrayList<String> product_images_file_path, String drawings,
			ArrayList<String> drawings_file_path, Taps productTap, Drills productDrill, Mills productEndMill,
			Reamers productReamer, Indexables productIndexable, Gauges productGauge) {
		
		this.id = id;
		this.product_icons = product_icons;
		this.product_icons_file_path = product_icons_file_path;
		this.product_images = product_images;
		this.product_images_file_path = product_images_file_path;
		this.drawings = drawings;
		this.drawings_file_path = drawings_file_path;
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



	public ArrayList<String> getProduct_icons() {
		return product_icons;
	}




	public void setProduct_icons(ArrayList<String> product_icons) {
		this.product_icons = product_icons;
	}




	public ArrayList<String> getProduct_icons_file_path() {
		return product_icons_file_path;
	}




	public void setProduct_icons_file_path(ArrayList<String> product_icons_file_path) {
		this.product_icons_file_path = product_icons_file_path;
	}




	public String getProduct_images() {
		return product_images;
	}




	public void setProduct_images(String product_images) {
		this.product_images = product_images;
	}




	public ArrayList<String> getProduct_images_file_path() {
		return product_images_file_path;
	}




	public void setProduct_images_file_path(ArrayList<String> product_images_file_path) {
		this.product_images_file_path = product_images_file_path;
	}




	public String getDrawings() {
		return drawings;
	}




	public void setDrawings(String drawings) {
		this.drawings = drawings;
	}




	public ArrayList<String> getDrawings_file_path() {
		return drawings_file_path;
	}




	public void setDrawings_file_path(ArrayList<String> drawings_file_path) {
		this.drawings_file_path = drawings_file_path;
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
