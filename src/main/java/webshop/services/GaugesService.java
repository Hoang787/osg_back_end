package webshop.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.hibernate.Transaction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import webshop.models.Drills;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Filter_Specs;
import webshop.models.Gauges;
import webshop.models.Indexables;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.StockData;
import webshop.models.Taps;
import webshop.repositories.DrillsRepository;
import webshop.repositories.DrillsSpecifications;
import webshop.repositories.GaugesRepository;
import webshop.repositories.GaugesSpecifications;


@Service
public class GaugesService {
	
	       private final String url = "http://api.osgeurope.com:5100/get_stockonly";
	
	       private GaugesRepository gaugesRepository;
			
		   private EntityManager entityManager;
		   
		   private RestTemplate restTemplate;
			
		   private HttpHeaders httpHeaders;
		    
		   private List<String> compiereProdId;
			
			
			public GaugesService(GaugesRepository gaugesRepository, EntityManager entityManager) {
				this.entityManager = entityManager;
				this.gaugesRepository = gaugesRepository;		
				
				this.restTemplate = new RestTemplate();
			    this.httpHeaders = new HttpHeaders();
			    this.compiereProdId = new ArrayList<>();
			}


			
			@Transactional
			public ProductByCategory getProductsByCategory()  {
			
				
				Session session = this.entityManager.unwrap(Session.class);
				SessionFactory sessionFactory = session.getSessionFactory(); 
				StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
			
				ProductByCategory productsByCategory = new ProductByCategory();
				List<ProductDTO> products = new ArrayList<>();
				
			 try { 
				 
			    String hql = "SELECT p.sku, p.name, p.features, p.compiere_product_id, p.stock, p.prod_images, p.prod_materials FROM Gauges p order by p.rankingByEdp asc";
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
				    httpHeaders.set("product-ids",  compiereProdId.toString() );


				    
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
					 
							
			    productsByCategory.setCountByCategory(gaugesRepository.getCountProductByCateg());
			    productsByCategory.setList_products(products);
				
			    
			 } catch(Exception exc) {
				 
				 System.out.println(exc.getMessage());
				 
			 } finally {
					if(session != null) {
					   sessionQuery.close();
					}
			  }
			
			 
			 return productsByCategory;
				
			}
			
			
			
			
			
			@Transactional
			public Gauges getProductDetailsBySku(String sku) throws JsonMappingException, JsonProcessingException, JSONException {
				
				 RestTemplate restTemplate = new RestTemplate();
				 HttpHeaders httpHeaders = new HttpHeaders();
				    
					 Gauges gaugesDetails = new Gauges();
				     gaugesDetails = this.gaugesRepository.getProductBySku(sku);	
				  
				     
				     httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
					    httpHeaders.set("webshop-origin", "STD");
					    httpHeaders.set("organization-id", "1000001");
					    httpHeaders.set("product-ids", "[" + gaugesDetails.getCompiere_product_id() + "]" );
					    
					    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

			            ResponseEntity<String> response = restTemplate.exchange(
			                url, HttpMethod.GET, entity, String.class);
					   
			            JSONObject jsonObject  = new JSONObject(response.getBody());
			            
			            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
			            
			            ObjectMapper objectMapper = new ObjectMapper();

			         						
			            StockData stockData = objectMapper.readValue(jsonArray.get(0).toString(), StockData.class);
						System.out.println(stockData);
						
						gaugesDetails.setStock(stockData.getStock().get(0).getStock_qty());
						  	     
			     return this.gaugesRepository.getProductBySku(sku);			   
			} 
			
			
			
			@Transactional
			public List<Filter_Specs> getFiltersByCriterias(Filter_Selected_Categ listFiltersSelected) {
				 
				 Session session = this.entityManager.unwrap(Session.class);
				 SessionFactory sessionFactory = session.getSessionFactory(); 
				 StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
				 
				 List<String> listFiltersOptions = new ArrayList<>();
			     List<Filter_Specs> listFilters = new ArrayList<>();
			     List<Filter_Selected> listSelected = listFiltersSelected.getFilters_Selected();
			     int id = 0;
			     String paramQuery;
				
				List<String> gaugesFilters = new ArrayList<>(Arrays.asList( "geometry", "gauge_size", "gauge_pitch", "thread_length" ));
				
				
				
				String hql = "Select Distinct ";	
				String conditions = " Where ";
				
				 
				listSelected = listSelected.stream().filter(filt -> filt.getFilterSelected().size() != 0).collect(Collectors.toList());
					
				 for(int i = 0; i < listSelected.size(); i++) {
					 
				    if(gaugesFilters.indexOf(listSelected.get(i).getName()) != -1 && listSelected.get(i).getFilterSelected().size() > 0) {
				    			    
				    	int index = gaugesFilters.indexOf(listSelected.get(i).getName());
				    	
				    	gaugesFilters.remove(index);
				    	
				    		  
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
				 
				 
				 for(String filter : gaugesFilters) { 
					 
					 listFiltersOptions.clear();
					 
					 hql = "Select Distinct ";
					 
					 Filter_Specs filterSpec = new Filter_Specs();
					 id++;
					 			 
					 if(conditions.contains("=") || conditions.contains(">") ) {
					
					     hql += filter + " From Gauges" + conditions;			  
					 } else {
						 
						 hql += filter + " From Gauges";
					 }
			 		  
					 
					try { 	
						 
					  TypedQuery<String> query = sessionQuery.createQuery(hql, String.class );
						
					   listFiltersOptions = query.getResultList();
					   
					   listFiltersOptions.removeAll(Arrays.asList("", null));
					   
				       filterSpec.setId(id);
					
					   filterSpec.setName(this.getFilterName(filter));
					   
					   filterSpec.setOptions(new ArrayList<>(listFiltersOptions));
					   
					   listFilters.add(filterSpec);
					   
					  				   
					} catch(Exception exc) {
						 
						System.out.println(exc.getMessage());
						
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
				
				case "geometry":	
					name = "specification";
					break;

				case "gauge_size":
					name = "Gauge Thread Size";
					break; 

				case "gauge_pitch":	
					name = "Gauge Pitch";
					break;

				case "thread_length":
					name = "Thread Length (THLGTH)";
					break; 
					
					
				default: 
					name = null;
				}	
					
				return name;
			}
			
			
			
			
			
			@Transactional
			public ProductByCategory getProductsByFilters(Filter_Selected_Categ listFiltersSelected) throws JsonMappingException, JsonProcessingException {
				
				RestTemplate restTemplate = new RestTemplate();
			    HttpHeaders httpHeaders = new HttpHeaders();
			    List<String> compiereProdId = new ArrayList<>();
			    
				List<Gauges> products = new ArrayList<>();
			    List<ProductDTO> productsDTO = new ArrayList<>();
			    ProductByCategory productsByCategory = new ProductByCategory();
			  		
				 Specification<Gauges> specifications = GaugesSpecifications.getSpecification(listFiltersSelected);
				
				 Sort sort = null;
				 
				 List<Filter_Selected> filtersMaterial = new ArrayList<>();
				 filtersMaterial = listFiltersSelected.getFilters_Selected().stream().filter(fi -> fi.getName().equalsIgnoreCase("prod_materials")).map(fi -> new Filter_Selected(fi.getName(), fi.getFilterSelected())).collect(Collectors.toList());
				 
		         if(filtersMaterial.size() > 0) {
		        	 
		          for(Filter_Selected fi : filtersMaterial) {     
		        	          	  
		        	 if(fi.getFilterSelected().size() > 0) {
		        	         	  
		        	 for(String opt : fi.getFilterSelected()) {
		        		  
		        		  
		        		  if(opt.equalsIgnoreCase("material_1")) {       			  
		        			 sort = sort.and(Sort.by("rankingByp").ascending().and(Sort.by("rankingByEdp").ascending()));
		        		  }
		        		  if(opt.equalsIgnoreCase("material_2")) {       			  
		         			 sort = sort.and(Sort.by("rankingBym").ascending().and(Sort.by("rankingByEdp").ascending()));
		         		  }
		        		  if(opt.equalsIgnoreCase("material_3")) {       			  
		         			 sort = sort.and(Sort.by("rankingByk").ascending().and(Sort.by("rankingByEdp").ascending()));
		         		  }
		        		  if(opt.equalsIgnoreCase("material_4")) {       			  
		         			 sort = sort.and(Sort.by("rankingByn").ascending().and(Sort.by("rankingByEdp").ascending()));
		         		  }
		        		  if(opt.equalsIgnoreCase("material_5")) {       			  
		         			 sort = sort.and(Sort.by("rankingBys").ascending().and(Sort.by("rankingByEdp").ascending()));
		         		  }
		        		  if(opt.equalsIgnoreCase("material_6")) {       			  
		         			 sort = sort.and(Sort.by("rankingByh").ascending().and(Sort.by("rankingByEdp").ascending()));
		         		  }
		        		  
		        		}
		        		  	        	  
		            } 
		          }
		          
		         } else {
		        	 sort = Sort.by("rankingByEdp").ascending();    
		         }  
		            
				 
				 Pageable pageable = PageRequest.of(listFiltersSelected.getCurrentPage(), listFiltersSelected.getSize(), sort);
				
				 products = gaugesRepository.findAll(specifications, pageable).getContent();
				 productsDTO = products.stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getFeatures(),  pr.getCompiere_product_id(), pr.getStock(), pr.getProd_images(), pr.getProd_materials())).collect(Collectors.toList());
				 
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
		                url, HttpMethod.GET, entity, String.class); 
				   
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
				 Root<Gauges> gaugesRoot = criteriaQuery.from(Gauges.class);
				 
			    
				    List<Predicate> predicates = new ArrayList<>();
				    
				    
				    	if (listFiltersSelected.getCategory() != null) {
			                predicates.add(builder.equal(builder.lower(gaugesRoot.get("family")), listFiltersSelected.getCategory().toLowerCase()));	            
			            }
			            
			               for(Filter_Selected fi : listFiltersSelected.getFilters_Selected()) {
			            	
			            	   System.out.println(fi.getName());
			            	   
			            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
			            		   
			            		   for(String opt : fi.getFilterSelected()) {	 
				            		  		            		 		   	            		  
				            		  predicates.add(builder.like(gaugesRoot.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
				            	  }		
			            	   } 
			            	   
			                   if(fi.getName() != "prod_materials"  &&  fi.getFilterSelected().size() > 0) {
			            	   
			            	     for(String opt : fi.getFilterSelected()) {	 
			            		   	            		  
			            		      predicates.add(builder.equal(builder.lower(gaugesRoot.get(fi.getName())), opt.toLowerCase()));	 
			            		  
			            	      }	            
			                    }   
			            	   
			            } 
			              
			               criteriaQuery.select(builder.count(gaugesRoot)).where(builder.and(predicates.toArray(new Predicate[0])));
			               productsByCategory.setCountByCategory(Long.valueOf(entityManager.createQuery(criteriaQuery).getSingleResult()).intValue());
				    
			  
				 productsByCategory.setList_products(productsDTO);
				 		
				 return productsByCategory;
			}
			
			
			@Transactional
			public List<Gauges> getProductsCompare(List<String> listSku) {
					 		 
				 List<Gauges> listProducts = this.gaugesRepository.findAllById(listSku);
				 		 		 
				 return listProducts;
			}

}
