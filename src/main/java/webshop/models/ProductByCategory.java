package webshop.models;

import java.util.List;

public class ProductByCategory {
	
	private int countByCategory;
	
	private List<ProductDTO> list_products;
	
	
	public ProductByCategory() {
		
	}

	public ProductByCategory(int countByCategory, List<ProductDTO> list_products) {
		
		this.countByCategory = countByCategory;
		this.list_products = list_products;
	}

	public int getCountByCategory() {
		return countByCategory;
	}

	public void setCountByCategory(int countByCategory) {
		this.countByCategory = countByCategory;
	}

	public List<ProductDTO> getList_products() {
		return list_products;
	}

	public void setList_products(List<ProductDTO> list_products) {
		this.list_products = list_products;
	}
	
	

}
