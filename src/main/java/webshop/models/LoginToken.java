package webshop.models;

public class LoginToken {
	
	
	private String key;
	
	private int error;
	
	private String error_desc;
	
	

	public LoginToken() {
		
	}


	public LoginToken(String key, int error, String error_desc) {
		
		this.key = key;
		this.error = error;
		this.error_desc = error_desc;
	}


	public String getKey() {
		return key;
	}


	public void setKey(String key) {
		this.key = key;
	}


	public int getError() {
		return error;
	}


	public void setError(int i) {
		this.error = i;
	}


	public String getError_desc() {
		return error_desc;
	}


	public void setError_desc(String error_desc) {
		this.error_desc = error_desc;
	}
	
	
	

}
