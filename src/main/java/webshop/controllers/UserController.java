


package webshop.controllers;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.maxmind.geoip2.model.CityResponse;
import com.maxmind.geoip2.model.CountryResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.websocket.server.PathParam;
import webshop.models.AccountInfo;
import webshop.models.PartnerAddress;
import webshop.models.BackOrder;
import webshop.models.Coordinate;
import webshop.models.Credential;
import webshop.models.Customer;
import webshop.models.Discount;
import webshop.models.DownloadInfo;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Invoice;
import webshop.models.LoginToken;
import webshop.models.OfferCustomer;
import webshop.models.Order;
import webshop.models.Shipment;
import webshop.models.User;
import webshop.models.UserAddress;
import webshop.models.UserData;
import webshop.services.GeoIpService;
import webshop.services.GeoLocationService;
import webshop.services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

 
    @Autowired
    private GeoLocationService geoLocationService;
    
    
    @Autowired
    private GeoIpService geoIpService;
    
   
    public UserController() {
       
	}


	@PostMapping("/login")
    public User loginToGetToken(@RequestBody Credential userInfo) throws BadCredentialsException {
        
    	HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
         
        User user = new User();
        
        user = this.userService.getToken(userInfo);
        
        if (user != null && user.getSession_id() != null) {
            return user;
        } else {
            throw new BadCredentialsException("Invalid username or password");
        }
    }

    
    @PostMapping("/profile")
    public Customer getCustomerInfo(@RequestBody User user) throws JsonMappingException, JsonProcessingException, JSONException {
        
	
       return this.userService.getProfile(user);   		
    }
    
    
    @PostMapping("/orders")
    public UserData<Order> getOrdersByUser(@RequestBody AccountInfo user) throws JsonMappingException, JsonProcessingException {
    	
    	System.out.println(user);
    	
    	return this.userService.getOrders(user);       
    }
    
    
    
    @PostMapping("/invoices")
    public UserData<Invoice> getInvoicesByUsers(@RequestBody AccountInfo accountInfo) throws JsonMappingException, JsonProcessingException {
        
    	System.out.println(accountInfo);
    	
    	return this.userService.getInvoices(accountInfo);
    }
    
    
    
    @PostMapping("/discounts")
    public UserData<Discount> getDiscountByUser(@RequestBody AccountInfo userInfo) throws JsonMappingException, JsonProcessingException {
    	
    	System.out.println(userInfo.getSession_id());
    	
    	return this.userService.getDiscount(userInfo);	
    }
    
    
    @PostMapping("/delivery")
    public UserData<Shipment> getDeliveryByUser(@RequestBody AccountInfo accountInfo) throws JsonMappingException, JsonProcessingException {
    	
    	
    	return this.userService.getDelivery(accountInfo);
       
    }
    
    
    @PostMapping("/backorders")
    public UserData<BackOrder> getBackOrders(@RequestBody AccountInfo accountInfo) throws JsonMappingException, JsonProcessingException {
    	
      
        return this.userService.getBackOrders(accountInfo);
    }
    
    
    @PostMapping("/offers")
    public UserData<OfferCustomer> getOffers(@RequestBody AccountInfo accountInfo) throws JsonMappingException, JsonProcessingException {
    	
      
        return this.userService.getOffers(accountInfo);
    }
    
    
    @PostMapping("/customer")
    public Object getCustomerInfo(@RequestBody AccountInfo accountInfo) throws JsonMappingException, JsonProcessingException {
    	
    	return this.userService.getCustomerAddress(accountInfo);
    }
    
    @PostMapping("/createModifyAddress")
    public Object createModifyAddress(@RequestBody UserAddress addressInfo) throws JsonMappingException, JsonProcessingException {
    	
        System.out.println(addressInfo.getSessionId());
        
        return this.userService.addModifyAddress(addressInfo);
    }
    
    
    
    @PostMapping("/deleteAddress")
    public Object deleteAddress(@RequestBody UserAddress addressInfo) throws JsonMappingException, JsonProcessingException {
    	
    	System.out.println(addressInfo.getPartnerAddress().getRef());
    	
    	return this.userService.deleteAddress(addressInfo);
    }
    
    
    
    @PostMapping("/consignment")
    public Object getConsignment(@RequestBody Credential credential) throws Exception {
    	
    	
    	System.out.println(credential.getLogin());
    	return this.userService.getConsignmentStockByUser(credential);
    }
    
    
    
    @PostMapping("/orderPdf")
    public ResponseEntity<byte[]> getOrderPdf(@RequestBody DownloadInfo accountInfo) throws JsonMappingException, JsonProcessingException {
    	
    	 System.out.println(accountInfo.getSessionId());
         System.out.println(accountInfo.getOrderId()); 	 
    	 System.out.println(accountInfo.getInvoiceId());
    	 System.out.println(accountInfo.getShipmentId());
    	 
         byte[] pdf = this.userService.getOrderPdf(accountInfo);
               
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=invoice.pdf")
                .body(pdf);
    }
    
    
    @GetMapping("/orderInfo")
    public Object getOrderInfo(@PathParam("sessionId") String sessionId, @PathParam("orderId") String orderId) throws Exception {
    	
    	
    	System.out.println(sessionId);
    	System.out.println(orderId);
    	return this.userService.getOrderById(sessionId, orderId);
    }
    
    
    @GetMapping("/shipmentInfo")
    public Object getShipmentInfo(@PathParam("sessionId") String sessionId, @PathParam("shipmentId") String shipmentId) throws Exception {
    	
    	
    	System.out.println(sessionId);
    	System.out.println(shipmentId);
    	return this.userService.getShipmentById(sessionId, shipmentId);
    }
    
    
    @GetMapping("/invoiceInfo")
    public Object getInvoiceInfo(@PathParam("sessionId") String sessionId, @PathParam("invoiceId") String invoiceId) throws Exception {
    	
    	
    	System.out.println(invoiceId);
    	System.out.println(sessionId);
    	return this.userService.getInvoiceById(sessionId, invoiceId);
    }
    
    
    @PostMapping("/location")
    public Optional<String> getUserLocation(@RequestBody Coordinate coordinates, HttpServletRequest request) {
    	
    	System.out.println(coordinates.getLat());
    	System.out.println(coordinates.getLng());
    	String userLocation = null;
    	
    	if(coordinates.getLat() != null && coordinates.getLng() != null) {
    		
    		userLocation = this.geoLocationService.findCountry(Double.parseDouble(coordinates.getLat()), Double.parseDouble(coordinates.getLng())).get();
    	}
    	else {
    	
    		 try {
			     this.geoIpService.initializeReader();
		     } catch (IOException e) {
			     e.printStackTrace();
		     }
    	
    
    	String ip = null;
        String xff = request.getHeader("X-Forwarded-For");
           
          if (xff != null && !xff.isBlank()) {
            
        	  ip = xff.split(",")[0].trim();
          }
          else {
              ip = request.getRemoteAddr();   
          }

    	  System.out.println(ip);
    	  
    	  if (ip.equals("0:0:0:0:0:0:0:1") || ip.equals("127.0.0.1")) {
    		    ip = "8.8.8.8";  
    	  }
    	  
          Optional<CountryResponse> result = this.geoIpService.lookup(ip);
                         
          if (result.isPresent()) {
        	    CountryResponse r = result.get();

        	    userLocation = r.getCountry().getName();                        	   
          }     	
    	}
    	
    	 System.out.println(userLocation);
    	
    	return null;
    	
    }
    
    
    @GetMapping("/country")
    public Object getCountry() {
    	
    	return this.userService.getCountryFromUser();
    }
    
    
}
