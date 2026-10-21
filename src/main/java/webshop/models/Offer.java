package webshop.models;

import java.time.LocalDate;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Offer {
	
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private int id;
	
	private String title;
	
	private String subtitle;
	
	@Column(length = 1000)
	private String description;
	
	private String city;
	
	@Column(length = 700)
	private ArrayList<String> profile;
	
	@Column(length = 700)
	private ArrayList<String> tasks;
	
	@Column(length = 700)
	private ArrayList<String> whatOffer;
	
	
	private LocalDate created;
		
	private LocalDate updated;
	
	
	@JsonIgnore
	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "career_id", referencedColumnName = "id")
	private Career career;


	public Offer() {
		
	}


	


	public Offer(int id, String title, String subtitle, String description, String city, ArrayList<String> profile,
			ArrayList<String> tasks, ArrayList<String> whatOffer, LocalDate created, LocalDate updated, Career career) {
		
		this.id = id;
		this.title = title;
		this.subtitle = subtitle;
		this.description = description;
		this.city = city;
		this.profile = profile;
		this.tasks = tasks;
		this.whatOffer = whatOffer;
		this.created = created;
		this.updated = updated;
		this.career = career;
	}





	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getSubtitle() {
		return subtitle;
	}


	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public ArrayList<String> getProfile() {
		return profile;
	}


	public void setProfile(ArrayList<String> profile) {
		this.profile = profile;
	}


	public ArrayList<String> getTasks() {
		return tasks;
	}


	public void setTasks(ArrayList<String> tasks) {
		this.tasks = tasks;
	}


	public ArrayList<String> getWhatOffer() {
		return whatOffer;
	}


	public void setWhatOffer(ArrayList<String> whatOffer) {
		this.whatOffer = whatOffer;
	}


	public LocalDate getCreated() {
		return created;
	}


	public void setCreated(LocalDate created) {
		this.created = created;
	}


	public LocalDate getUpdated() {
		return updated;
	}


	public void setUpdated(LocalDate updated) {
		this.updated = updated;
	}


	public Career getCareer() {
		return career;
	}


	public void setCareer(Career career) {
		this.career = career;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
