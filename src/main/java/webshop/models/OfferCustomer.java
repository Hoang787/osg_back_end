package webshop.models;

import java.util.List;

public class OfferCustomer {
	
	
	private String order_id;
	
    private String order_number;
    
    private String customer_ref;
    
    private String cust_id;
    
    private String status;
    
    private String date;
    
    private String comments;
    
    private String hvat_amount;
    
    private String vat_amount;
    
    private String total_amount;
    
    private String currency;
    
    private List<Shipment> shipments;
    
    private List<Invoice> invoices;

	
    
    public OfferCustomer() {
		
	}



	public OfferCustomer(String order_id, String order_number, String customer_ref, String cust_id, String status,
			String date, String comments, String hvat_amount, String vat_amount, String total_amount, String currency,
			List<Shipment> shipments, List<Invoice> invoices) {
		
		this.order_id = order_id;
		this.order_number = order_number;
		this.customer_ref = customer_ref;
		this.cust_id = cust_id;
		this.status = status;
		this.date = date;
		this.comments = comments;
		this.hvat_amount = hvat_amount;
		this.vat_amount = vat_amount;
		this.total_amount = total_amount;
		this.currency = currency;
		this.shipments = shipments;
		this.invoices = invoices;
	}




	public String getOrder_id() {
		return order_id;
	}





	public void setOrder_id(String order_id) {
		this.order_id = order_id;
	}





	public String getOrder_number() {
		return order_number;
	}





	public void setOrder_number(String order_number) {
		this.order_number = order_number;
	}





	public String getCustomer_ref() {
		return customer_ref;
	}





	public void setCustomer_ref(String customer_ref) {
		this.customer_ref = customer_ref;
	}





	public String getCust_id() {
		return cust_id;
	}





	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}





	public String getStatus() {
		return status;
	}





	public void setStatus(String status) {
		this.status = status;
	}





	public String getDate() {
		return date;
	}





	public void setDate(String date) {
		this.date = date;
	}





	public String getHvat_amount() {
		return hvat_amount;
	}





	public void setHvat_amount(String hvat_amount) {
		this.hvat_amount = hvat_amount;
	}





	public String getVat_amount() {
		return vat_amount;
	}





	public void setVat_amount(String vat_amount) {
		this.vat_amount = vat_amount;
	}





	public String getTotal_amount() {
		return total_amount;
	}





	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}





	public String getCurrency() {
		return currency;
	}





	public void setCurrency(String currency) {
		this.currency = currency;
	}





	public List<Shipment> getShipments() {
		return shipments;
	}





	public void setShipments(List<Shipment> shipments) {
		this.shipments = shipments;
	}





	public List<Invoice> getInvoices() {
		return invoices;
	}





	public void setInvoices(List<Invoice> invoices) {
		this.invoices = invoices;
	}



	public String getComments() {
		return comments;
	}



	public void setComments(String comments) {
		this.comments = comments;
	}

	
	

	
}
