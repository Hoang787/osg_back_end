package webshop.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Career {

	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int id;
	
    private String company;	
   
    private String linkBenefits;
   
    private String responsable;
    
    @OneToMany(mappedBy="career", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Offer> offers = new ArrayList<>();

    
	public Career() {
		
	}


	
	public Career(String factory, String linkBenefits, String responsable, List<Offer> offers) {
		
	
		this.company = factory;
		this.linkBenefits = linkBenefits;
		this.responsable = responsable;
		this.offers = offers;
	}





	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getFactory() {
		return this.company;
	}


	public void setFactory(String factory) {
		this.company = factory;
	}


	public String getLinkBenefits() {
		return linkBenefits;
	}


	public void setLinkBenefits(String linkBenefits) {
		this.linkBenefits = linkBenefits;
	}


	public String getResponsable() {
		return responsable;
	}


	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}



	public List<Offer> getOffers() {
		return offers;
	}



	public void setOffers(List<Offer> offers) {
		this.offers = offers;
	}



	public String getCompany() {
		return company;
	}



	public void setCompany(String company) {
		this.company = company;
	}
   
   
	
	
}
