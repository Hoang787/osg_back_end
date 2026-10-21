package webshop.models;

public class UserAddress {
	
	private String sessionId;
	
	private PartnerAddress partnerAddress;
	
		

	public UserAddress() {
		
	}



	public UserAddress(String sessionId, PartnerAddress partnerAddress) {
		
		this.sessionId = sessionId;
		this.partnerAddress = partnerAddress;
	}



	public String getSessionId() {
		return sessionId;
	}



	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}



	public PartnerAddress getPartnerAddress() {
		return partnerAddress;
	}



	public void setPartnerAddress(PartnerAddress partnerAddress) {
		this.partnerAddress = partnerAddress;
	}
	
	
	

}
