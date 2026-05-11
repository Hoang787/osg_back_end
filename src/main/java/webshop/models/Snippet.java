package webshop.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public class Snippet {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String publishedAt;
    private String channelId;
    private String title;
    private String description;
    
    private Object thumbnails;
    
    private String channelTitle;
    private String playlistId;
    private String position;       
    private String videoOwnerChannelTitle;
    private String videoOwnerChannelId;
        
    @OneToOne(mappedBy = "snippet")
	private ResourceId resourceId;
	    
    @OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "youtube_id", referencedColumnName = "id")
	private Youtube youtube;
	
    
    public Snippet() {
		
	}
    


	public Snippet(int id, String publishedAt, String channelId, String title, String description, Object thumbnails,
			String channelTitle, String playlistId, String position, String videoOwnerChannelTitle,
			String videoOwnerChannelId, ResourceId resourceId, Youtube youtube) {
		
		this.id = id;
		this.publishedAt = publishedAt;
		this.channelId = channelId;
		this.title = title;
		this.description = description;
		this.thumbnails = thumbnails;
		this.channelTitle = channelTitle;
		this.playlistId = playlistId;
		this.position = position;
		this.videoOwnerChannelTitle = videoOwnerChannelTitle;
		this.videoOwnerChannelId = videoOwnerChannelId;
		this.resourceId = resourceId;
		this.youtube = youtube;
	}



	public String getPublishedAt() {
		return publishedAt;
	}


	public void setPublishedAt(String publishedAt) {
		this.publishedAt = publishedAt;
	}


	public String getChannelId() {
		return channelId;
	}


	public void setChannelId(String channelId) {
		this.channelId = channelId;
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



	public String getChannelTitle() {
		return channelTitle;
	}


	public void setChannelTitle(String channelTitle) {
		this.channelTitle = channelTitle;
	}


	public String getPlaylistId() {
		return playlistId;
	}


	public void setPlaylistId(String playlistId) {
		this.playlistId = playlistId;
	}


	public String getPosition() {
		return position;
	}


	public void setPosition(String position) {
		this.position = position;
	}


	public String getVideoOwnerChannelTitle() {
		return videoOwnerChannelTitle;
	}


	public void setVideoOwnerChannelTitle(String videoOwnerChannelTitle) {
		this.videoOwnerChannelTitle = videoOwnerChannelTitle;
	}


	public String getVideoOwnerChannelId() {
		return videoOwnerChannelId;
	}


	public void setVideoOwnerChannelId(String videoOwnerChannelId) {
		this.videoOwnerChannelId = videoOwnerChannelId;
	}


	public Youtube getYoutube() {
		return youtube;
	}


	public void setYoutube(Youtube youtube) {
		this.youtube = youtube;
	}




	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public ResourceId getResourceId() {
		return resourceId;
	}



	public void setResourceId(ResourceId resourceId) {
		this.resourceId = resourceId;
	}



	public ResourceId getRessourceId() {
		return resourceId;
	}


	public void setRessourceId(ResourceId resourceId) {
		this.resourceId = resourceId;
	}



	public Object getThumbnails() {
		return thumbnails;
	}



	public void setThumbnails(Object thumbnails) {
		this.thumbnails = thumbnails;
	}
    
		
    
}
