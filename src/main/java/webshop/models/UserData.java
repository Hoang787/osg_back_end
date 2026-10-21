package webshop.models;

import java.util.ArrayList;
import java.util.List;

public class UserData<T extends Object> {
	
	private int totalRecords;
	
	private List<T> listData;
	
	

	public UserData() {
		
	}


	public UserData(int totalRecords, List<T> listData) {
		
		this.totalRecords = totalRecords;
		this.listData = listData;
	}


	public int getTotalRecords() {
		return totalRecords;
	}


	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}


	public List<T> getListData() {
		return listData;
	}


	public void setListData(List<T> discounts) {
		this.listData = discounts;
	}
	
		

}
