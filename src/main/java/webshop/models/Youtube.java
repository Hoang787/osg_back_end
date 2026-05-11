package webshop.models;

import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public class Youtube {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String id;
		
	private String kind;
	
	private String etag;
	
	
	@OneToOne(mappedBy = "youtube")
	private Snippet snippet;
	
	public Youtube() {
		
	}



	public Youtube(String id, String kind, String etag, Snippet snippet) {
		
		this.id = id;
		this.kind = kind;
		this.etag = etag;
		this.snippet = snippet;
	}



	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public String getKind() {
		return kind;
	}



	public void setKind(String kind) {
		this.kind = kind;
	}



	public String getEtag() {
		return etag;
	}



	public void setEtag(String etag) {
		this.etag = etag;
	}
	
	
	public Snippet getSnippet() {
		return snippet;
	}



	public void setSnippet(Snippet snippet) {
		this.snippet = snippet;
	}

	
  
}
