package webshop.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public class SnippetSubi {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String publishedAt;
    private String channelId;
    private String title;
    private String description;
    
    private Object thumbnails;
    
    private String channelTitle;
    private String liveBroadcastContent;       
    private String publishTime;
     
    @OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "youtube_id", referencedColumnName = "index")
	private YoutubeSubi youtube;
    
    
   
	public SnippetSubi() {
		
	}
	
	

	public SnippetSubi(int id, String publishedAt, String channelId, String title, String description,
			Object thumbnails, String channelTitle, String liveBroadcastContent, String publishTime,
			YoutubeSubi youtube) {
	
		this.id = id;
		this.publishedAt = publishedAt;
		this.channelId = channelId;
		this.title = title;
		this.description = description;
		this.thumbnails = thumbnails;
		this.channelTitle = channelTitle;
		this.liveBroadcastContent = liveBroadcastContent;
		this.publishTime = publishTime;
		this.youtube = youtube;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public Object getThumbnails() {
		return thumbnails;
	}

	public void setThumbnails(Object thumbnails) {
		this.thumbnails = thumbnails;
	}

	public String getChannelTitle() {
		return channelTitle;
	}

	public void setChannelTitle(String channelTitle) {
		this.channelTitle = channelTitle;
	}

	public String getLiveBroadcastContent() {
		return liveBroadcastContent;
	}

	public void setLiveBroadcastContent(String liveBroadcastContent) {
		this.liveBroadcastContent = liveBroadcastContent;
	}

	public String getPublishTime() {
		return publishTime;
	}

	public void setPublishTime(String publishTime) {
		this.publishTime = publishTime;
	}

	public YoutubeSubi getYoutube() {
		return youtube;
	}

	public void setYoutube(YoutubeSubi youtube) {
		this.youtube = youtube;
	}
    

}
