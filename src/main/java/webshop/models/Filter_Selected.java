package webshop.models;

import java.util.ArrayList;

public class Filter_Selected {
	
	
	private String name;
	
	private ArrayList<String> filterSelected;
	
	
	public Filter_Selected() {
		
	}


	public Filter_Selected(String name, ArrayList<String> filterSelected) {
		
		this.name = name;
		this.filterSelected = filterSelected;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public ArrayList<String> getFilterSelected() {
		return filterSelected;
	}


	public void setFilterSelected(ArrayList<String> filterSelected) {
		this.filterSelected = filterSelected;
	}



}
