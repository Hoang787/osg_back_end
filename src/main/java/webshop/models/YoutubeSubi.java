package webshop.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

public class YoutubeSubi {
	

	@Id
	private String index;
		
	private String kind;
	
	private String etag;
	
	@OneToOne(mappedBy = "snippetsubi")
    private ResourceId id;
	
	
	@OneToOne(mappedBy = "youtube")
	private SnippetSubi snippet;


	
	public YoutubeSubi() {
		
	}



	public YoutubeSubi(String index, String kind, String etag, ResourceId id, SnippetSubi snippet) {
	
		this.index = index;
		this.kind = kind;
		this.etag = etag;
		this.id = id;
		this.snippet = snippet;
	}



	public String getIndex() {
		return index;
	}



	public void setIndex(String index) {
		this.index = index;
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



	public ResourceId getId() {
		return id;
	}



	public void setId(ResourceId id) {
		this.id = id;
	}



	public SnippetSubi getSnippet() {
		return snippet;
	}



	public void setSnippet(SnippetSubi snippet) {
		this.snippet = snippet;
	}


}
