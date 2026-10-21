package webshop.models;

public class Invoice {

	private String invoice_id;
	
    private String invoice_number;
    
    private String customer_order_number;
    
    private String cust_id;
    
    private String status;
    
    private String date;
    
    private String total_base_amount;
    
    private String total_tax_amount;
    
    private String total_amount;
    
    private String currency;
    
    
   
	public Invoice() {
		
	}


	


	public Invoice(String invoice_id, String invoice_number, String customer_order_number, String cust_id,
			String status, String date, String total_base_amount, String total_tax_amount, String total_amount,
			String currency) {
	
		this.invoice_id = invoice_id;
		this.invoice_number = invoice_number;
		this.customer_order_number = customer_order_number;
		this.cust_id = cust_id;
		this.status = status;
		this.date = date;
		this.total_base_amount = total_base_amount;
		this.total_tax_amount = total_tax_amount;
		this.total_amount = total_amount;
		this.currency = currency;
	}





	public String getInvoice_id() {
		return invoice_id;
	}


	public void setInvoice_id(String invoice_id) {
		this.invoice_id = invoice_id;
	}


	public String getInvoice_number() {
		return invoice_number;
	}


	public void setInvoice_number(String invoice_number) {
		this.invoice_number = invoice_number;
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


	public String getTotal_base_amount() {
		return total_base_amount;
	}


	public void setTotal_base_amount(String total_base_amount) {
		this.total_base_amount = total_base_amount;
	}


	public String getTotal_tax_amount() {
		return total_tax_amount;
	}


	public void setTotal_tax_amount(String total_tax_amount) {
		this.total_tax_amount = total_tax_amount;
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



	public String getCustomer_order_number() {
		return customer_order_number;
	}



	public void setCustomer_order_number(String customer_order_number) {
		this.customer_order_number = customer_order_number;
	}
	
	
 
}
