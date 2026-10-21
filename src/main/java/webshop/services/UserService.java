package webshop.services;

import java.net.URI;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManager;
import webshop.models.AccountInfo;
import webshop.models.Address;
import webshop.models.BackOrder;
import webshop.models.Credential;
import webshop.models.Customer;
import webshop.models.Discount;
import webshop.models.DownloadInfo;
import webshop.models.Invoice;
import webshop.models.LoginToken;
import webshop.models.OfferCustomer;
import webshop.models.Order;
import webshop.models.PartnerAddress;
import webshop.models.Shipment;
import webshop.models.StockData;
import webshop.models.User;
import webshop.models.UserAddress;
import webshop.models.UserData;
import webshop.repositories.CountryLangRepository;

import javax.net.ssl.SSLContext;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.ssl.TrustStrategy;



@Service
public class UserService  {

  
    
    @Value("${urlCompiere}")
    private String urlCompiere;
    
       
    @Value("${urlLogin}")
    private String urlLogin;
    
    
    @Value("${urlToken}")
    private String urlToken;
    
    
    private EntityManager entityManager;
	
	private RestTemplate restTemplate;
	
    private HttpHeaders httpHeaders;
    
    @Autowired
    private CountryLangRepository countryLangRepository;
    
         
    public UserService(EntityManager entityManager) {
		
		this.restTemplate = new RestTemplate();
	    this.httpHeaders = new HttpHeaders();	
	    
	    httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
	    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
	}
    
    

    public User getToken(Credential user) {
        
    	    User userLogged = new User();
    	   
    	    
    	    System.out.println(this.urlLogin);
    		    

    	    URI urlTemplate = UriComponentsBuilder.fromHttpUrl(this.urlLogin)
    	            .queryParam("login", user.getLogin())
    	            .queryParam("passwd", user.getPassword())
    	            .build()
    	            .toUri();

		    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

		    try {
		    
		    	
		    ResponseEntity<String> response = restTemplate.exchange(
		        urlTemplate, HttpMethod.GET, entity, String.class);
		    
		    JSONObject jsonObject = new JSONObject(response.getBody());
		      
		    userLogged.setLast_name(jsonObject.getString("last_name"));
		    userLogged.setCust_id(jsonObject.getString("cust_id"));
		    userLogged.setOrg_id(jsonObject.getString("org_id"));
		    userLogged.setSession_id(jsonObject.getString("session_id"));
		    userLogged.setUser_id(jsonObject.getString("user_id"));
		    userLogged.setLanguage(jsonObject.getString("language"));
		    
		    JSONArray jsonArray = new JSONArray(jsonObject.get("brands").toString());
            
            ObjectMapper objectMapper = new ObjectMapper();

            List<String> brands = Arrays.asList(objectMapper.readValue(jsonArray.toString(), String[].class));
			System.out.println(brands); 
			
			userLogged.setBrands(brands);
		    
		    System.out.println(jsonObject.getString("cust_id"));
		    	    
		    } catch(Exception exc) {
		    	
		       System.out.println(exc);
		    }
    		
		    return userLogged;
    }

    
    public UserData<Order> getOrders(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
    	
    	 
    	UserData<Order> ordersUser = new UserData<Order>();
    	
    	
    	String urlOrders = this.urlCompiere + "/ws/getOrders";
    	
    	
    	URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlOrders)
 	            .queryParam("cust_id", userInfo.getCust_id())
 	            .queryParam("X-SessionId", userInfo.getSession_id())
 	            .queryParam("date_from", userInfo.getDate_from())
	            .queryParam("date_to", userInfo.getDate_to())
 	            .build()
 	            .toUri();
		  
		  System.out.println(urlOrders);
		  
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		  
		  
 		  ObjectMapper mapper = new ObjectMapper();
 			 
 		  List<Order> orders = Arrays.asList(mapper.readValue(response.getBody(), Order[].class));	
 		  
 		  ordersUser.setTotalRecords(orders.size());
 		  
 	    /*  int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
 	      
 	      orders = orders.stream().skip(skipRows).limit(userInfo.getRows()).toList(); */
 	      
 	      System.out.println(orders);
 	      
 	      ordersUser.setListData(orders);
 		  
 		  return ordersUser;
    }
    
    
    public Customer getProfile(User user) throws JsonMappingException, JsonProcessingException, JSONException {
    	
    	
    	Customer customer = new Customer();
    	
    	String urlCustomer = this.urlCompiere + "/ws/getCustomer";
    	
    	URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)
 	            .queryParam("cust_id", user.getCust_id())
 	            .queryParam("X-SessionId", user.getSession_id())
 	            .build()
 	            .toUri();
		  
		  System.out.println(urlCustomer);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		
			    
		  JSONObject jsonObject = new JSONObject(response.getBody());
		  
		  customer.setCust_id(jsonObject.getString("cust_id"));
		  customer.setName(jsonObject.getString("name"));
		  customer.setEmail(jsonObject.getString("email"));
		  
		  
		  if(jsonObject.has("phone")) {
		     customer.setPhone(jsonObject.getString("phone"));
		  } 
		  
		  if(jsonObject.has("fax"))  {
		     customer.setFax(jsonObject.getString("fax"));
		  }
 
		  ObjectMapper mapper = new ObjectMapper();
			 
		  Address address = mapper.readValue(jsonObject.getJSONObject("address").toString(), Address.class);
		  
		  customer.setAddress(address);
			    
		  System.out.println(customer);
		  
		  return customer;
    }
    
    
    
    
    public UserData<Invoice> getInvoices(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
    	
		  
    	 UserData<Invoice> invoiceUser = new UserData<Invoice>();
    	 
    	 String urlInvoices = this.urlCompiere + "/ws/getInvoices";
     	
     	 URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlInvoices)
     			.queryParam("cust_id", userInfo.getCust_id())
  	            .queryParam("X-SessionId", userInfo.getSession_id())
  	            .queryParam("date_from", userInfo.getDate_from())
	            .queryParam("date_to", userInfo.getDate_to())
  	            .build()
  	            .toUri();
 		  
 		  System.out.println(urlInvoices);
 		  
 		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
 		  
 		  ResponseEntity<String> response = restTemplate.exchange(
 			        urlTemplate, HttpMethod.GET, entity, String.class);
 		  
 		  
 		  ObjectMapper mapper = new ObjectMapper();
 			 
 		  List<Invoice> invoices = Arrays.asList(mapper.readValue(response.getBody(), Invoice[].class));	
 		  
 		  invoiceUser.setTotalRecords(invoices.size());
 		  
 	/*      int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
 	      
 	      invoices = invoices.stream().skip(skipRows).limit(userInfo.getRows()).toList(); */
 	      
 	      System.out.println(invoices);
 	      
 	      invoiceUser.setListData(invoices);
 		  
 		  return invoiceUser;
    	
    }
    
    
   public UserData<Discount> getDiscount(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
    	
		  
	    UserData<Discount> discountUser = new UserData<Discount>();
	    
	    String urlDiscount = this.urlCompiere + "/ws/getDiscounts";
    	
    	URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlDiscount)
 	            .queryParam("X-SessionId", userInfo.getSession_id())
 	            .build()
 	            .toUri();
		  
		  System.out.println(urlDiscount);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		  
		  
		  ObjectMapper mapper = new ObjectMapper();
			 
		  List<Discount> discounts = Arrays.asList(mapper.readValue(response.getBody(), Discount[].class));	
		  
		  discountUser.setTotalRecords(discounts.size());
		  
	      int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
	      
	      discounts = discounts.stream().skip(skipRows).limit(userInfo.getRows()).toList();
	      
	      System.out.println(discounts);
	      
	      discountUser.setListData(discounts);
		  
		  return discountUser;
		  
    }
   
   
   public UserData<Shipment> getDelivery(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
   	
	   
	   UserData<Shipment> shipmentUser  = new UserData<Shipment>();
	   
	   String urlShipment = this.urlCompiere + "/ws/getShipments";
	      
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlShipment)
			    
	            .queryParam("cust_id", userInfo.getCust_id())
	            .queryParam("X-SessionId", userInfo.getSession_id())
	            .queryParam("date_from", userInfo.getDate_from())
	            .queryParam("date_to", userInfo.getDate_to())
	            .build()
	            .toUri();
		  
		  System.out.println(urlShipment);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  List<Shipment> shipments = Arrays.asList(mapper.readValue(response.getBody(), Shipment[].class));
			    
		  
          shipmentUser.setTotalRecords(shipments.size());
		  
	   /*   int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
	      
	      shipments = shipments.stream().skip(skipRows).limit(userInfo.getRows()).toList();  */
	      
	      System.out.println(shipments);
	      
	      shipmentUser.setListData(shipments);
		  
		  return shipmentUser;
   }
   
   
   
   public UserData<BackOrder> getBackOrders(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
	   
	   UserData<BackOrder> backOrderUser  = new UserData<BackOrder>();
	   	   
	   String urlBackOrder = this.urlCompiere + "/ws/getBackOrders";
	      
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlBackOrder)		    
	            .queryParam("customer_id", userInfo.getCust_id())
	            .queryParam("X-SessionId", userInfo.getSession_id())
	            .queryParam("date_from", userInfo.getDate_from())
	            .queryParam("date_to", userInfo.getDate_to())
	            .build()
	            .toUri();
		  
		  System.out.println(urlBackOrder);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  List<BackOrder> backOrders = Arrays.asList(mapper.readValue(response.getBody(), BackOrder[].class));
			    
          backOrderUser.setTotalRecords(backOrders.size());
		  
	      int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
	      
	      backOrders = backOrders.stream().skip(skipRows).limit(userInfo.getRows()).toList();
	      
	      System.out.println();
	      
	      backOrderUser.setListData(backOrders);
		  
		  return backOrderUser;
   }
   
   
   
   public UserData<OfferCustomer> getOffers(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
	   
	   UserData<OfferCustomer> offerUser  = new UserData<OfferCustomer>();
	   
	   String urlOffer = this.urlCompiere + "/ws/getQuotations";
	      
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlOffer)		    
	            .queryParam("cust_id", userInfo.getCust_id())
	            .queryParam("X-SessionId", userInfo.getSession_id())
	            .queryParam("date_from", userInfo.getDate_from())
	            .queryParam("date_to", userInfo.getDate_to())
	            .build()
	            .toUri();
		  
		  System.out.println(urlOffer);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  List<OfferCustomer> offers = Arrays.asList(mapper.readValue(response.getBody(), OfferCustomer[].class));
			    
          offerUser.setTotalRecords(offers.size());
		  
	      int skipRows = userInfo.getCurrentPage() * userInfo.getRows();
	      
	      offers = offers.stream().skip(skipRows).limit(userInfo.getRows()).toList();
	      
	      System.out.println(offers);
	      
	      offerUser.setListData(offers);
		  
		  return offerUser;
   }
   
   
   
   public Object getCustomerAddress(AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
	   
	   
	   String urlCustomer = this.urlCompiere + "/ws/getCustomer";
	      
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)		    
	            .queryParam("cust_id", userInfo.getCust_id())
	            .queryParam("X-SessionId", userInfo.getSession_id())
	            .build()
	            .toUri();
		  
		  System.out.println(urlCustomer);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  Object customer = Arrays.asList(mapper.readValue(response.getBody(), Object.class));
	   
	     System.out.println(customer);
		  
	   return customer;
   }
   
   
   
   public Object addModifyAddress(UserAddress userAddress) {
	   
	   String urlCreateAddress = this.urlCompiere + "/ws/createModifyAddress";
	   
	   System.out.println(userAddress.getSessionId());
	   
	    
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCreateAddress)		 
			    .queryParam("X-SessionId", userAddress.getSessionId())
	            .build()
	            .toUri();
		  
		  System.out.println(urlCreateAddress);
		  
	      HttpHeaders headers = new HttpHeaders();
	        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        
	        
	      HttpEntity<PartnerAddress> entity = new HttpEntity<>(userAddress.getPartnerAddress(), headers);
	  
	    
		  ResponseEntity<Object> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.POST, entity, Object.class);  
	   
	   return null;
   }
   
   
  
   
   
   public Object deleteAddress(UserAddress userAddress) {
	   
	   
	   String urldeleteAddress = this.urlCompiere + "/ws/deleteAddress";
	      
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urldeleteAddress)		 
			    .queryParam("X-SessionId", userAddress.getSessionId())
			    .queryParam("ref", userAddress.getPartnerAddress().getRef())
	            .build()
	            .toUri();
		  
		  System.out.println(urldeleteAddress);
		  
	      HttpHeaders headers = new HttpHeaders();
	        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
	        headers.setContentType(MediaType.APPLICATION_JSON);
	  

	        HttpEntity<PartnerAddress> entity = new HttpEntity<>(headers);
	        
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
	   
	   return response.getBody(); 
   }
   
   
   
   public Object getConsignmentStockByUser(Credential credential) throws Exception {
	   
	   RestTemplate restTemplate = this.buildRestTemplateIgnoringExpiredCert();
	   ResponseEntity<String> consignmentStock = null;
	      
	   URI urlGetToken = UriComponentsBuilder.fromHttpUrl(this.urlToken)		 
	            .build()
	            .toUri();
	   
	 
	   
	   HttpHeaders headers = new HttpHeaders();
       headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
       headers.setContentType(MediaType.APPLICATION_JSON);
       headers.set("login", credential.getLogin());
       headers.set("passw", credential.getPassword());
 

       HttpEntity<String> entity = new HttpEntity<>(headers);
       
	   ResponseEntity<String> response = restTemplate.exchange(
		        urlGetToken, HttpMethod.GET, entity, String.class);
	   
	   ObjectMapper mapper = new ObjectMapper();
		 
	   Map<String, Object> root = mapper.readValue(response.getBody(), Map.class);
	   Map<String, Object> data = (Map<String, Object>) root.get("data");
	   String tokenValue = (String) data.get("token");

	   System.out.println(tokenValue);
	   
	   Object consignStock = null;
	 
	   if(tokenValue != null) {
		   
		   RestTemplate restTemp = this.buildRestTemplateIgnoringExpiredCert();
		   
		   URI urlConsignment = UriComponentsBuilder.fromHttpUrl("https://api.osgeurope.com:5443/magento_getconsignmentstockuk_by_cid/1008932")		 
		            .build()
		            .toUri();
		   
		   headers = new HttpHeaders();
		   headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
	       headers.setContentType(MediaType.APPLICATION_JSON);
	       headers.set("token", tokenValue);
	       
	       HttpEntity<String> entityConsignment = new HttpEntity<>(headers);
	       
	       consignmentStock = restTemp.exchange(
			        urlConsignment, HttpMethod.GET, entityConsignment, String.class);
	       
	       
	       System.out.println(consignmentStock);
	       
	       consignStock = mapper.readValue(consignmentStock.getBody(), Object.class);
	       
	   } 
	   
	   	   
	   return consignStock;
	   
   }
   
   
   
   public byte[] getOrderPdf(DownloadInfo downloadInfo) throws JsonMappingException, JsonProcessingException {
	   
	   System.out.println(downloadInfo.getOrderId());
	   
	   String urlCustomer = null;
	   URI urlTemplate = null;
 	      
	   if(downloadInfo.getOrderId() != null) {
	   
	     urlCustomer = this.urlCompiere + "/ws/getOrderPDF";
	     
	     urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)		    
		            .queryParam("order_id", downloadInfo.getOrderId())
		            .queryParam("X-SessionId", downloadInfo.getSessionId())
		            .build()
		            .toUri();
	     
	   } else if (downloadInfo.getShipmentId() != null) {
		 
		 urlCustomer = this.urlCompiere + "/ws/getShipmentPDF";
		 
		 urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)		    
		            .queryParam("shipment_id", downloadInfo.getShipmentId())
		            .queryParam("X-SessionId", downloadInfo.getSessionId())
		            .build()
		            .toUri();
		   
	   } else if (downloadInfo.getInvoiceId() != null) {
		   
		 urlCustomer = this.urlCompiere + "/ws/getInvoicePDF";
		 
		 urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)		    
		            .queryParam("invoice_id", downloadInfo.getInvoiceId())
		            .queryParam("X-SessionId", downloadInfo.getSessionId())
		            .build()
		            .toUri();
		   
	   } else {
		 
		 urlCustomer = this.urlCompiere + "/ws/getOrderPDF";  
		 
		 urlTemplate = UriComponentsBuilder.fromHttpUrl(urlCustomer)		    
		            .queryParam("order_id", downloadInfo.getOfferId())
		            .queryParam("X-SessionId", downloadInfo.getSessionId())
		            .build()
		            .toUri();
	   }
	      
	  
		  
		  System.out.println(urlCustomer);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
	   
		  	    
		  ObjectMapper mapper = new ObjectMapper();
			 
	      byte[] pdf = mapper.readValue(response.getBody(), byte[].class);
		   
	   return pdf; 
   }
   
   
   
   
   
   private RestTemplate buildRestTemplateIgnoringExpiredCert() throws Exception {
       
	   
	   TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;

	    SSLContext sslContext = org.apache.hc.core5.ssl.SSLContextBuilder.create()
	            .loadTrustMaterial(null, acceptingTrustStrategy)
	            .build();

	    SSLConnectionSocketFactory sslSocketFactory =
	            SSLConnectionSocketFactoryBuilder.create()
	                    .setSslContext(sslContext)
	                    .build();

	    PoolingHttpClientConnectionManager connectionManager =
	            PoolingHttpClientConnectionManagerBuilder.create()
	                    .setSSLSocketFactory(sslSocketFactory)
	                    .build();

	    CloseableHttpClient httpClient = HttpClients.custom()
	            .setConnectionManager(connectionManager)
	            .build();

	    HttpComponentsClientHttpRequestFactory requestFactory =
	            new HttpComponentsClientHttpRequestFactory();
	    requestFactory.setHttpClient(httpClient);

	    RestTemplate restTemplate = new RestTemplate(requestFactory);
	    return restTemplate;
   }
   
   
   
   public Object getOrderById(String sessionId, String orderId) throws JsonMappingException, JsonProcessingException {
	   
	   String urlOrderInfo = this.urlCompiere + "/ws/getOrderInfo";
	   
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlOrderInfo)		
			    .queryParam("X-SessionId", sessionId)
	            .queryParam("order_id", orderId)
	            .build()
	            .toUri();
		  
		  System.out.println(urlTemplate);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  Object order = mapper.readValue(response.getBody(), Object.class);
		  
		  return order;
			    	   
   }
   
   
   public Object getShipmentById(String sessionId, String shipmentId) throws JsonMappingException, JsonProcessingException {
	   
	   String urlShipmentInfo = this.urlCompiere + "/ws/getShipmentInfo";
	   
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlShipmentInfo)		
			   .queryParam("X-SessionId", sessionId)
	            .queryParam("shipment_id", shipmentId)
	            .build()
	            .toUri();
		  
		  System.out.println(urlTemplate);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  Object shipment = mapper.readValue(response.getBody(), Object.class);
		  
		  return shipment;
			    	   
   }
   
   
   public Object getInvoiceById(String sessionId, String invoiceId) throws JsonMappingException, JsonProcessingException {
	   
	   String urlInvoiceInfo = this.urlCompiere + "/ws/getInvoiceInfo";
	   
	   URI urlTemplate = UriComponentsBuilder.fromHttpUrl(urlInvoiceInfo)	
			   .queryParam("X-SessionId", sessionId)
	            .queryParam("invoice_id", invoiceId)
	            .build()
	            .toUri();
		  
		  System.out.println(urlTemplate);
		  
		  HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
		  
		  ResponseEntity<String> response = restTemplate.exchange(
			        urlTemplate, HttpMethod.GET, entity, String.class);
		 
			    
		  ObjectMapper mapper = new ObjectMapper();
		 
		  Object invoice = mapper.readValue(response.getBody(), Object.class);
		  
		  return invoice;
			    	   
   }
   
   
   
   public Object getCountryFromUser() {
	   
	   return this.countryLangRepository.findAll(Sort.by("countryName"));  
	   
   }

    
    
}
