package webshop.models;

import java.util.List;

public class Line {

	private String order_line_id;
	
	private String order_id;
	
	private String line;
	
	private String item_id;
	
	private Object item_full;
	
	private String qty_ordered;
	
	private String qty_delivered;
	
	private String qty_reserved;
	
	private String date_promised;
	
	private String price_net;
     
	private List<Shipment> shipments;
      
	private List<Invoice> invoices;
	
	private String date_promised_web;
       
	private boolean calloff;

	
	
	public Line() {
		
	}



	public Line(String order_line_id, String order_id, String line, String item_id, Object item_full,
			String qty_ordered, String qty_delivered, String qty_reserved, String date_promised, String price_net,
			List<Shipment> shipments, List<Invoice> invoices, String date_promised_web, boolean calloff) {
		
		this.order_line_id = order_line_id;
		this.order_id = order_id;
		this.line = line;
		this.item_id = item_id;
		this.item_full = item_full;
		this.qty_ordered = qty_ordered;
		this.qty_delivered = qty_delivered;
		this.qty_reserved = qty_reserved;
		this.date_promised = date_promised;
		this.price_net = price_net;
		this.shipments = shipments;
		this.invoices = invoices;
		this.date_promised_web = date_promised_web;
		this.calloff = calloff;
	}



	public String getOrder_line_id() {
		return order_line_id;
	}



	public void setOrder_line_id(String order_line_id) {
		this.order_line_id = order_line_id;
	}



	public String getOrder_id() {
		return order_id;
	}



	public void setOrder_id(String order_id) {
		this.order_id = order_id;
	}



	public String getLine() {
		return line;
	}



	public void setLine(String line) {
		this.line = line;
	}



	public String getItem_id() {
		return item_id;
	}



	public void setItem_id(String item_id) {
		this.item_id = item_id;
	}



	public Object getItem_full() {
		return item_full;
	}



	public void setItem_full(Object item_full) {
		this.item_full = item_full;
	}



	public String getQty_ordered() {
		return qty_ordered;
	}



	public void setQty_ordered(String qty_ordered) {
		this.qty_ordered = qty_ordered;
	}



	public String getQty_delivered() {
		return qty_delivered;
	}



	public void setQty_delivered(String qty_delivered) {
		this.qty_delivered = qty_delivered;
	}



	public String getQty_reserved() {
		return qty_reserved;
	}



	public void setQty_reserved(String qty_reserved) {
		this.qty_reserved = qty_reserved;
	}



	public String getDate_promised() {
		return date_promised;
	}



	public void setDate_promised(String date_promised) {
		this.date_promised = date_promised;
	}



	public String getPrice_net() {
		return price_net;
	}



	public void setPrice_net(String price_net) {
		this.price_net = price_net;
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



	public String getDate_promised_web() {
		return date_promised_web;
	}



	public void setDate_promised_web(String date_promised_web) {
		this.date_promised_web = date_promised_web;
	}



	public boolean isCalloff() {
		return calloff;
	}



	public void setCalloff(boolean calloff) {
		this.calloff = calloff;
	}
	
	
	
}
