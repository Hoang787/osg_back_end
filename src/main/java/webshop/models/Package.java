package webshop.models;

public class Package {
	
	private String documentno;
    
	private String info;
	
    private String url;
    

	public Package() {
		
	}


	public Package(String documentno, String info, String url) {
		
		this.documentno = documentno;
		this.info = info;
		this.url = url;
	}


	public String getDocumentno() {
		return documentno;
	}


	public void setDocumentno(String documentno) {
		this.documentno = documentno;
	}


	public String getInfo() {
		return info;
	}


	public void setInfo(String info) {
		this.info = info;
	}


	public String getUrl() {
		return url;
	}


	public void setUrl(String url) {
		this.url = url;
	}
    
    
}
