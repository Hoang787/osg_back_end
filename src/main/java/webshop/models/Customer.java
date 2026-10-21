package webshop.models;

public class Customer {
	
	private String cust_id;
    private String name;
    private String email;
    private String phone;
    private String fax;
    private Address address;
	
    
    public Customer() {
		
	}


	public Customer(String cust_id, String name, String email, String phone, String fax, Address address) {
		
		this.cust_id = cust_id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.fax = fax;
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


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getFax() {
		return fax;
	}


	public void setFax(String fax) {
		this.fax = fax;
	}


	public Address getAddress() {
		return address;
	}


	public void setAddress(Address address) {
		this.address = address;
	}
    
    

}
