package webshop.models;

public class AccountInfo {
	
    private String cust_id;
    
    private String session_id;
    
    private int rows;
    
    private int currentPage;
    
    private String date_from;
    
    private String date_to;

    
    
	public AccountInfo() {
		
	}



	public AccountInfo(String cust_id, String session_id, int rows, int currentPage, String date_from, String date_to) {
		
		this.cust_id = cust_id;
		this.session_id = session_id;
		this.rows = rows;
		this.currentPage = currentPage;
		this.date_from = date_from;
		this.date_to = date_to;
	}



	public String getCust_id() {
		return cust_id;
	}



	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}



	public String getSession_id() {
		return session_id;
	}



	public void setSession_id(String session_id) {
		this.session_id = session_id;
	}



	public int getRows() {
		return rows;
	}



	public void setRows(int rows) {
		this.rows = rows;
	}



	public int getCurrentPage() {
		return currentPage;
	}



	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}



	public String getDate_from() {
		return date_from;
	}



	public void setDate_from(String date_from) {
		this.date_from = date_from;
	}



	public String getDate_to() {
		return date_to;
	}



	public void setDate_to(String date_to) {
		this.date_to = date_to;
	}
    
	
	
}
