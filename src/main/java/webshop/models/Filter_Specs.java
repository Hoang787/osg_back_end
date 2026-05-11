package webshop.models;

import java.util.ArrayList;

public class Filter_Specs {
	  
	   
	  private int id;

	  private String name;

	  ArrayList<String> filter_options;
	  
	  

	  public Filter_Specs() {
	
	  }

	  
	  public Filter_Specs(int id, String name, ArrayList<String> filter_options) {
		
		this.id = id;
		this.name = name;
		this.filter_options = filter_options;
	  }



	  public int getId() {
		  return id;
	  }



	  public void setId(int id) {
		  this.id = id;
	  }



	  public String getName() {
		  return name;
	  }



	  public void setName(String name) {
		  this.name = name;
	  }



	  public ArrayList<String> getOptions() {
		  return filter_options;
	  }



	  public void setOptions(ArrayList<String> filter_options) {
		  this.filter_options = filter_options;
	  }

	 
	 
}
