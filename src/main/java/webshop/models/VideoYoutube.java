package webshop.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class VideoYoutube {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String id;
		
	private String title;
	
	private String description;
	
	private String videoId;
	
	
	
	public VideoYoutube() {
		
	}

	
	public VideoYoutube(String id, String title, String description, String videoId) {
		
		this.id = id;
		this.title = title;
		this.description = description;
		this.videoId = videoId;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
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
	
	

}
