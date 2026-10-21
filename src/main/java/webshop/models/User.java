package webshop.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



public class User {
	
	 
	  private String last_name;
	  private String user_id;
	  private List<String> roles;
	  private String session_id;
	  private String last_session_date;
	  private String cust_id;
	  private String price_list_id;
	  private String org_id;
	  private String language;
	  private List<String> brands;
	  
	  
	  public User() {
			
	  }
	  


	  public User(String last_name, String user_id, ArrayList<String> roles, String session_id,
			String last_session_date, String cust_id, String price_list_id, String org_id, String language,
			ArrayList<String> brands) {
		
		
		this.last_name = last_name;
		this.user_id = user_id;
		this.roles = roles;
		this.session_id = session_id;
		this.last_session_date = last_session_date;
		this.cust_id = cust_id;
		this.price_list_id = price_list_id;
		this.org_id = org_id;
		this.language = language;
		this.brands = brands;
	}


	  public String getLast_name() {
		  return last_name;
	  }


	  public void setLast_name(String last_name) {
		  this.last_name = last_name;
	  }


	  public String getUser_id() {
		  return user_id;
	  }


	  public void setUser_id(String user_id) {
		  this.user_id = user_id;
	  }


	  public List<String> getRoles() {
		  return roles;
	  }


	  public void setRoles(List<String> roles) {
		  this.roles = roles;
	  }


	  public String getSession_id() {
		  return session_id;
	  }


	  public void setSession_id(String session_id) {
		  this.session_id = session_id;
	  }


	  public String getLast_session_date() {
		  return last_session_date;
	  }


	  public void setLast_session_date(String last_session_date) {
		  this.last_session_date = last_session_date;
	  }


	  public String getCust_id() {
		  return cust_id;
	  }


	  public void setCust_id(String cust_id) {
		  this.cust_id = cust_id;
	  }


	  public String getPrice_list_id() {
		  return price_list_id;
	  }


	  public void setPrice_list_id(String price_list_id) {
		  this.price_list_id = price_list_id;
	  }


	  public String getOrg_id() {
		  return org_id;
	  }


	  public void setOrg_id(String org_id) {
		  this.org_id = org_id;
	  }


	  public String getLanguage() {
		  return language;
	  }


	  public void setLanguage(String language) {
		  this.language = language;
	  }


	  public List<String> getBrands() {
		  return brands;
	  }


	  public void setBrands(List<String> brands) {
		  this.brands = brands;
	  }
	  

	  
	 


}
