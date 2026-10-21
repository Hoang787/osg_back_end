package webshop.models;

public class DownloadInfo {
	
	private String sessionId;
	
	private String orderId;
	
	private String shipmentId;
	
	private String invoiceId;
	
    private String offerId;	

    
    
    public DownloadInfo() {
	
	}


	public DownloadInfo(String sessionId, String orderId, String shipmentId, String invoiceId, String offerId) {
	
		this.sessionId = sessionId;
		this.orderId = orderId;
		this.shipmentId = shipmentId;
		this.invoiceId = invoiceId;
		this.offerId = offerId;
	}




	public String getSessionId() {
		return sessionId;
	}


	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}


	public String getOrderId() {
		return orderId;
	}


	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}


	public String getShipmentId() {
		return shipmentId;
	}


	public void setShipmentId(String shipmentId) {
		this.shipmentId = shipmentId;
	}


	public String getInvoiceId() {
		return invoiceId;
	}


	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}


	public String getOfferId() {
		return offerId;
	}


	public void setOfferId(String offerId) {
		this.offerId = offerId;
	}
	
	
	
}
