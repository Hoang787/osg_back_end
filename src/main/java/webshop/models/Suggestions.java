package webshop.models;

import java.util.ArrayList;

public class Suggestions {

	
	private String category;
		
	private ArrayList<String> suggestions;

	
	
	public Suggestions() {
		
	}


	public Suggestions(String category, ArrayList<String> suggestions) {
		
		this.category = category;
		this.suggestions = suggestions;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public ArrayList<String> getSuggestions() {
		return suggestions;
	}


	public void setSuggestions(ArrayList<String> suggestions) {
		this.suggestions = suggestions;
	}
	
	
	
}
