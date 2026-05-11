package webshop.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public class ResourceId {

	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private int id;
	
	 private String kind;
     private String videoId;
     
     
     @OneToOne(cascade = CascadeType.ALL)
 	 @JoinColumn(name = "snippet_id", referencedColumnName = "id")
 	 private Snippet snippet;
     
     
     @OneToOne(cascade = CascadeType.ALL)
 	 @JoinColumn(name = "snippetSubi_id", referencedColumnName = "id")
 	 private SnippetSubi snippetsubi;
     
         
	 public ResourceId() {
	
	}

	

	 public ResourceId(int id, String kind, String videoId, Snippet snippet) {
		
		this.id = id;
		this.kind = kind;
		this.videoId = videoId;
		this.snippet = snippet;
	}



	 public String getKind() {
		 return kind;
	 }


	 public void setKind(String kind) {
		 this.kind = kind;
	 }


	 public String getVideoId() {
		 return videoId;
	 }


	 public void setVideoId(String videoId) {
		 this.videoId = videoId;
	 }



	 public int getId() {
		return id;
	}



	 public void setId(int id) {
		 this.id = id;
	 }



	 public Snippet getSnippet() {
		 return snippet;
	 }



	 public void setSnippet(Snippet snippet) {
		 this.snippet = snippet;
	 }
	 
	      	 
}
