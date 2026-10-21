package webshop.models;

import java.util.ArrayList;


public class Filter_Selected_Categ {
	
    private String category;
	
	private ArrayList<Filter_Selected> filters_Selected;
	
	
	private int currentPage;
	
	
	private int size;
	
	
	public Filter_Selected_Categ() {
		
	}


	public Filter_Selected_Categ(String category, ArrayList<Filter_Selected> filters_Selected, int currentPage, int size) {
		
		this.category = category;
		this.filters_Selected = filters_Selected;
		this.currentPage = currentPage;
		this.size = size;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public ArrayList<Filter_Selected> getFilters_Selected() {
		return filters_Selected;
	}


	public void setFilters_Selected(ArrayList<Filter_Selected> filters_Selected) {
		this.filters_Selected = filters_Selected;
	}


	public int getCurrentPage() {
		return currentPage;
	}


	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}


	public int getSize() {
		return size;
	}


	public void setSize(int size) {
		this.size = size;
	}

	
	
	


}
