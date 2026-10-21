package webshop.models;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Video {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
		
	private String title;
	
	@Column(length = 1000)
	private String description;
	
	private String videoId;
	
	private LocalDate created_day;
	
	
	public Video() {
		
	}

	
   
	public Video(int id, String title, String description, String videoId, LocalDate created_day) {
		
		this.id = id;
		this.title = title;
		this.description = description;
		this.videoId = videoId;
		this.created_day = created_day;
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



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public String getVideoId() {
		return videoId;
	}



	public void setVideoId(String videoId) {
		this.videoId = videoId;
	}



	public LocalDate getCreated_day() {
		return created_day;
	}



	public void setCreated_day(LocalDate created_day) {
		this.created_day = created_day;
	}


	
}
