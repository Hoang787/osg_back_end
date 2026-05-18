package webshop.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.hibernate.Transaction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import webshop.controllers.AuthController;
import webshop.controllers.SanitizeFilters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.boot.json.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Filter_Specs;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.Products;
import webshop.models.StockData;
import webshop.models.Taps;
import webshop.repositories.TapsSpecifications;
import webshop.repositories.TapsRepository;
import jakarta.persistence.criteria.Predicate;

@Service
public class TapsService  {

    private final AuthController authController;

	private final String url = "http://api.osgeurope.com:5100/get_stockonly";
	
    private TapsRepository tapsRepository;
	
	private EntityManager entityManager;
	
	private RestTemplate restTemplate;
	
	private HttpHeaders httpHeaders;
	
	private WebClient client;
	
	private List<String> compiereProdId;
	
	@Autowired
	private SanitizeFilters sanitizefilters;
	
	
    @Autowired
	public TapsService(TapsRepository tapsRepository, EntityManager entityManager, AuthController authController) {
		this.entityManager = entityManager;
		this.tapsRepository = tapsRepository;
		
		this.restTemplate = new RestTemplate();
	    this.httpHeaders = new HttpHeaders();
	    this.compiereProdId = new ArrayList<>();
	    this.authController = authController;
	    this.client = WebClient.create();
	}



	@Transactional
	public ProductByCategory getProductsByCategory() throws Exception  {
		
			
		Session session = this.entityManager.unwrap(Session.class);
		SessionFactory sessionFactory = session.getSessionFactory(); 
		StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
	
		ProductByCategory productsByCategory = new ProductByCategory();
		List<ProductDTO> products = new ArrayList<>();
		
	 try { 
		 
	    String hql = "SELECT p.sku, p.name, p.features, p.compiere_product_id, p.stock, p.prod_images, p.prod_materials FROM Taps p where p.w_store = '1' order by p.brand, p.rankingByEdp asc";
		TypedQuery<ProductDTO> query = sessionQuery.createQuery(hql, ProductDTO.class);
		query.setFirstResult(0);
		query.setMaxResults(100);
		products = query.getResultList();  
		
	 	
		this.compiereProdId.clear();
		products.forEach(prod -> compiereProdId.add(prod.getCompiere_product_id()));
		
			
		 httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		    httpHeaders.set("webshop-origin", "STD");
		    httpHeaders.set("organization-id", "1000001");
		    httpHeaders.set("product-ids",  compiereProdId.toString());


		    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

		   
            ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, String.class); 
		   
            JSONObject jsonObject  = new JSONObject(response.getBody()); 
            
            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
            
            ObjectMapper objectMapper = new ObjectMapper();

        		
            List<StockData> stockData = Arrays.asList(objectMapper.readValue(jsonArray.toString(), StockData[].class));
			System.out.println(stockData);  
			
			for(ProductDTO prod : products) {
			   for(StockData stock : stockData) {
				   if (prod.getCompiere_product_id().equals(stock.getProduct_id())) {
					   prod.setStock(stock.getStock().get(0).getStock_qty());
				   }
			   }
			}
			  
		
			/*
		     this.client = WebClient.builder()
		    		 .clientConnector(new ReactorClientHttpConnector(
	                            HttpClient.create().followRedirect(true)
	                    ))
		    		 .build();
		 
			 Mono<String> stockProducts = this.client.get()
		    	      .uri(this.url)
		    	         .header("Content-Type", "application/json")
		    	         .headers(httpHeaders -> {
		                     httpHeaders.add("webshop-origin", "STD");
		                     httpHeaders.add("organization-id", "1000001");
		                     httpHeaders.add("product-ids",  compiereProdId.toString());
		                 })
		    	      .retrieve()
		    	      .bodyToMono(String.class)
		    	      .block();
		    	     

		    	    
		    	    System.out.println("I found that " + stockProducts.toString());  */
		    	    
		 
	    productsByCategory.setCountByCategory(tapsRepository.getCountProductByCateg());
	    productsByCategory.setList_products(products);
		
			       
	    
	 } catch(Exception exc) {
		 
		 throw exc;
		 
	 } finally {
			if(session != null) {
			   sessionQuery.close();
			}
	  }
	
	 
	 return productsByCategory;
		
	}
	
	

	@Transactional
	public Taps getProductDetailsBySku(String sku) throws JsonProcessingException, JSONException {
				  	     
	    
		 Taps tapsDetails = new Taps();
	     tapsDetails = this.tapsRepository.getProductBySku(sku);	
	  
	     
	     httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		    httpHeaders.set("webshop-origin", "STD");
		    httpHeaders.set("organization-id", "1000001");
		    httpHeaders.set("product-ids", "[" + tapsDetails.getCompiere_product_id() + "]" );
		    
		    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

            ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, String.class);
		   
            JSONObject jsonObject  = new JSONObject(response.getBody());
            
            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
            
            ObjectMapper objectMapper = new ObjectMapper();
				
            StockData stockData = objectMapper.readValue(jsonArray.get(0).toString(), StockData.class);
			System.out.println(stockData);
			
			tapsDetails.setStock(stockData.getStock().get(0).getStock_qty());
                      
                      
	     return tapsDetails;
	} 
	
	
	
	@Transactional
	public ProductByCategory getProductsByFilters(Filter_Selected_Categ listFiltersSelected) throws JsonMappingException, JsonProcessingException {
		
				
	    List<Taps> products = new ArrayList<>();
	    List<ProductDTO> productsDTO = new ArrayList<>();
	    ProductByCategory productsByCategory = new ProductByCategory();
	  		
		 Specification<Taps> specifications = TapsSpecifications.getSpecification(listFiltersSelected);
	  /* Sort sort = null; */
		 Sort sort = Sort.by("brand").ascending();
		
		 Filter_Selected filtersMaterial = new Filter_Selected();
		 filtersMaterial = listFiltersSelected.getFilters_Selected().stream().filter(fi -> fi.getName().equalsIgnoreCase("prod_materials")).findFirst().orElse(null);

		 
		 
         if(filtersMaterial != null) {
        	 
        	 if(filtersMaterial.getFilterSelected().size() > 0) {
        	         	  
        	 for(String opt : filtersMaterial.getFilterSelected()) {
        		  
        		  
        		  if(opt.equalsIgnoreCase("material_1")) {       			  
        			 sort = Sort.by("rankingByp").ascending().and(Sort.by("rankingByEdp").ascending());
        		  }
        		  if(opt.equalsIgnoreCase("material_2")) {       			  
         			 sort = Sort.by("rankingBym").ascending().and(Sort.by("rankingByEdp").ascending());
         		  }
        		  if(opt.equalsIgnoreCase("material_3")) {       			  
         			 sort = Sort.by("rankingByk").ascending().and(Sort.by("rankingByEdp").ascending());
         		  }
        		  if(opt.equalsIgnoreCase("material_4")) {       			  
         			 sort = Sort.by("rankingByn").ascending().and(Sort.by("rankingByEdp").ascending());
         		  }
        		  if(opt.equalsIgnoreCase("material_5")) {       			  
         			 sort = Sort.by("rankingBys").ascending().and(Sort.by("rankingByEdp").ascending());
         		  }
        		  if(opt.equalsIgnoreCase("material_6")) {       			  
         			 sort = Sort.by("rankingByh").ascending().and(Sort.by("rankingByEdp").ascending());
         		  }
        		  
        		}
        		  	        	  
            }          
         } else {
         	sort = sort.and(Sort.by("rankingByEdp").ascending());   
         }        
           
         System.out.println(sort);
		 
        		 
		 Pageable pageable = PageRequest.of(listFiltersSelected.getCurrentPage(), listFiltersSelected.getSize(), sort);
		
		 products = tapsRepository.findAll(specifications, pageable).getContent();
		 
		 productsDTO = products.stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getFeatures(),  pr.getCompiere_product_id(), null,  pr.getProd_images(), pr.getProd_materials())).collect(Collectors.toList());
		 
		 this.compiereProdId.clear();
		 
		 for(ProductDTO prod : productsDTO) {
			 
		   if(prod.getCompiere_product_id() != null) {
			   this.compiereProdId.add(prod.getCompiere_product_id());
		   }
		 }
		 
			
			if(compiereProdId.size() > 0) {
				
			
			 httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
			    httpHeaders.set("webshop-origin", "STD");
			    httpHeaders.set("organization-id", "1000001");
			    httpHeaders.set("product-ids",  compiereProdId.toString() );

			    
			    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

			   
	            ResponseEntity<String> response = restTemplate.exchange(
	                this.url, HttpMethod.GET, entity, String.class); 
			   
	            JSONObject jsonObject  = new JSONObject(response.getBody()); 
	            
	            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
	            
	            ObjectMapper objectMapper = new ObjectMapper();

	        		
	            List<StockData> stockData = Arrays.asList(objectMapper.readValue(jsonArray.toString(), StockData[].class));
				System.out.println(stockData);  
				
				for(ProductDTO prod : productsDTO) {
				   for(StockData stock : stockData) {
					   if (prod.getCompiere_product_id().equals(stock.getProduct_id())) {
						   prod.setStock(stock.getStock().get(0).getStock_qty());
					   }
				   }
				}	
			}
		
			
		 
		 CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		 CriteriaQuery<Long> criteriaQuery = builder.createQuery(Long.class);
		 Root<Taps> tapsRoot = criteriaQuery.from(Taps.class);
		 
	    
		    List<Predicate> predicates = new ArrayList<>();
		    
		    
		    	if (listFiltersSelected.getCategory() != null) {
	                predicates.add(builder.equal(builder.lower(tapsRoot.get("family")), listFiltersSelected.getCategory().toLowerCase()));	            
	            }
	            
	               for(Filter_Selected fi : listFiltersSelected.getFilters_Selected()) {
	            	
	            	   
	            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
	            		   
	            		   for(String opt : fi.getFilterSelected()) {	 
		            		   
		            		 		   	            		  
		            		  predicates.add(builder.like(tapsRoot.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
		            	  }		
	            	   } 
	            	   
	                   if(fi.getName() != "prod_materials"  &&  fi.getFilterSelected().size() > 0) {
	            	   
	            	     for(String opt : fi.getFilterSelected()) {	 
	            		   
	            		   	            		  
	            		  predicates.add(builder.equal(builder.lower(tapsRoot.get(fi.getName())), opt.toLowerCase()));	 
	            		  
	            	      }	            
	                    }   
	            	   
	            } 
	              
	          try {
	               criteriaQuery.select(builder.count(tapsRoot)).where(builder.and(predicates.toArray(new Predicate[0])));
	               
	               productsByCategory.setCountByCategory(Long.valueOf(entityManager.createQuery(criteriaQuery).getSingleResult()).intValue());
		    	  
		           productsByCategory.setList_products(productsDTO); 
		           
		      } catch (Exception ex) {
		    	  
		      } finally {
		    	
		      }
	               
		 		
		 return productsByCategory;
	}
	
	
	
	@Transactional
	public List<Filter_Specs> getFiltersByCriterias(Filter_Selected_Categ listFiltersSelected) throws Exception {
		 
		 Session session = this.entityManager.unwrap(Session.class);
		 SessionFactory sessionFactory = session.getSessionFactory(); 
		 StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
		 
		 
		 List<String> listFiltersOptions = new ArrayList<>();
	     List<Filter_Specs> listFilters = new ArrayList<>();
	     List<Filter_Selected> listSelected = listFiltersSelected.getFilters_Selected();
	     int id = 0;
	     String paramQuery;
		
		List<String> tapsFilters = new ArrayList<>(Arrays.asList( "material", "type_tap", "hole_type_application", "thread_type", "internal_coolant_ic", "td", "thread_pitch", "thread_tolerance", "thread_chamfer_length", "cutting_direction", "din", 
                "tool_material", "shank_diameter"));
		
		
		
		String hql = "Select Distinct ";	
		String conditions = " Where ";
		
		 
		listSelected = listSelected.stream().filter(filt -> filt.getFilterSelected().size() != 0).collect(Collectors.toList());
			
		 for(int i = 0; i < listSelected.size(); i++) {
			 
		    if(tapsFilters.indexOf(listSelected.get(i).getName()) != -1 && listSelected.get(i).getFilterSelected().size() > 0) {
		    			    
		    	int index = tapsFilters.indexOf(listSelected.get(i).getName());
		    	
		    	tapsFilters.remove(index);
		    	
		    	    conditions += listSelected.get(i).getName();
				    conditions += " = ";
				    
				    conditions += "'" + listSelected.get(i).getFilterSelected().get(0) + "'";
				    index = i;
				    index++;
				    
				    if(index < listSelected.size()) {
				    	conditions += " and ";
				    }
		    } 
		    
		 
		 }
		 
		 
		 for(String filter : tapsFilters) { 
			 
			 listFiltersOptions.clear();
			 
			 hql = "Select Distinct ";
			 
			 Filter_Specs filterSpec = new Filter_Specs();
			 id++;
			 			 
			 if((conditions.contains("=") || conditions.contains(">")) && (!filter.equalsIgnoreCase("material"))) {
			
			     hql += filter + " From Taps" + conditions;
			 }   
			 
			 else if((conditions.contains("=") || conditions.contains(">")) && filter.equalsIgnoreCase("material") ) {
			    	
				
				 hql += "m.material_name " + "From Taps t Inner Join t.prod_materials m" + conditions;
			 
			 }
			 			 
			 else if((!conditions.contains("=") || !conditions.contains(">")) && filter.equalsIgnoreCase("material") ) {
			    	
				
				 hql += "m.material_name " + "From Taps t Inner Join t.prod_materials m";
			 
			 }
			 			 
			 else {
				 
				 hql += filter + " From Taps";
			 } 
	 		  
			 
			try { 					
				 
			  TypedQuery<String> query = sessionQuery.createQuery(hql, String.class );
				
			   listFiltersOptions = query.getResultList();
			   			   
			   listFiltersOptions.removeAll(Arrays.asList("", null));
			   
			   ArrayList<String> newOptions = new ArrayList<>();
			   
			   if (filter.equalsIgnoreCase("material")) {
				   				   
				   ArrayList<String> updatedOptions = new ArrayList<>(listFiltersOptions);
				   
				   updatedOptions.forEach((opt) -> {
					   
					   ArrayList<String> testOptions = new ArrayList<String>(Arrays.asList(opt.split(",")));
					   
					   testOptions.forEach(topt -> {
						   if(!newOptions.contains(topt)) {
							   newOptions.add(topt);
						   }
					   });
					   
				   });
			   } 
			   
			   System.out.println(newOptions);
			   
		       filterSpec.setId(id);
			
			   filterSpec.setName(this.getFilterName(filter));
			   
			   if (filter.equalsIgnoreCase("material")) {
				   
				   filterSpec.setOptions(newOptions);				   
			   } else {			   
			       filterSpec.setOptions(new ArrayList<>(listFiltersOptions));			   
			   }
			   
			   listFilters.add(filterSpec);
			   
			  				   
			} catch(Exception exc) {
				 
				throw exc;
				
			} finally {
				if(session != null) {
					session.close();					 
				}							
			}
							
		 }
		 
		
		if(session != null) {
			sessionQuery.close();					 
		}							
			
	
		 return listFilters;
		
	}
	
	
	public String getFilterName(String filterName) {
		
		String name;
		
		switch(filterName)  {
		
		case "material":	
			name = "Material";
			break;
		
		case "type_tap":	
			name = "Type Tap";
			break;

		case "hole_type_application":
			name = "Hole Type Application";
			break; 

		case "thread_type":	
			name = "Thread Type";
			break;

		case "thread_pitch":
			name = "Thread Pitch (TP)";
			break; 
			
		case "din":	
			name = "DIN";
			break;

		case "internal_coolant_ic":
			name = "Internal Coolant Supply";
			break; 
			
		case "thread_tolerance":	
			name = "Thread Tolerance";
			break;

		case "td":
			name = "Thread Diameter (TD)";
			break; 
			
		case "tool_material":
			name = "Tool Material";
			break; 

		case "shank_diameter":	
			name = "Shank Diameter (DCON)";
			break;


		case "thread_chamfer_length":
			name = "Thread Chamfer Length (THCHL)";
			break; 
			
		case "cutting_direction":	
			name = "Cutting Direction";
			break;
			
		default: 
			name = null;
		}	
			
		return name;
	}
	
	
	@Transactional
	public List<Taps> getProductsCompare(List<String> listSku) {
			 		 
		 List<Taps> listProducts = this.tapsRepository.findAllById(listSku);
		 		 		 
		 return listProducts;
	}
	
}
