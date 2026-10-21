package webshop.models;

import java.util.List;

public class Shipment {
	
    private String shipment_id;
    private String shipment_number;
    private String cust_id;
    private String status;
    private String date;
    private String order_reference;
    private List<String> lines;
    private List<Package> packages;
    private List<Order> orders;
    private List<Invoice> invoices;
   
    
	public Shipment() {
		
	}




	public Shipment(String shipment_id, String shipment_number, String cust_id, String status, String date,
			String order_reference, List<String> lines, List<Package> packages, List<Order> orders,
			List<Invoice> invoices) {
		
		this.shipment_id = shipment_id;
		this.shipment_number = shipment_number;
		this.cust_id = cust_id;
		this.status = status;
		this.date = date;
		this.order_reference = order_reference;
		this.lines = lines;
		this.packages = packages;
		this.orders = orders;
		this.invoices = invoices;
	}




	public String getShipment_id() {
		return shipment_id;
	}




	public void setShipment_id(String shipment_id) {
		this.shipment_id = shipment_id;
	}




	public String getShipment_number() {
		return shipment_number;
	}




	public void setShipment_number(String shipment_number) {
		this.shipment_number = shipment_number;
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




	public String getOrder_reference() {
		return order_reference;
	}




	public void setOrder_reference(String order_reference) {
		this.order_reference = order_reference;
	}




	public List<String> getLines() {
		return lines;
	}




	public void setLines(List<String> lines) {
		this.lines = lines;
	}




	public List<Package> getPackages() {
		return packages;
	}




	public void setPackages(List<Package> packages) {
		this.packages = packages;
	}




	public List<Order> getOrders() {
		return orders;
	}




	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}




	public List<Invoice> getInvoices() {
		return invoices;
	}




	public void setInvoices(List<Invoice> invoices) {
		this.invoices = invoices;
	}



}
