package webshop.models;

public class PartnerAddress {
	
	private String cust_id;
	
	private String ref;
	
	private String name;
	
	private String name2;
	
	private Address address;
 

	public PartnerAddress() {
	
	}


	
	public PartnerAddress(String cust_id, String ref, String name, String name2, Address address) {
		
		this.cust_id = cust_id;
		this.ref = ref;
		this.name = name;
		this.name2 = name2;
		this.address = address;
	}



	public String getCust_id() {
		return cust_id;
	}


	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getName2() {
		return name2;
	}


	public void setName2(String name2) {
		this.name2 = name2;
	}


	public Address getAddress() {
		return address;
	}


	public void setAddress(Address address) {
		this.address = address;
	}





	public String getRef() {
		return ref;
	}





	public void setRef(String ref) {
		this.ref = ref;
	}
	
	
	
	
}
