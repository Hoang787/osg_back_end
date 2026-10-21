package webshop.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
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
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.StockData;
import webshop.models.Taps;
import webshop.repositories.DrillsRepository;
import webshop.repositories.DrillsSpecifications;
import webshop.repositories.TapsSpecifications;



@Service
public class DrillsService {

	    private final String url = "http://api.osgeurope.com:5100/get_stockonly";
		
	    private DrillsRepository drillsRepository;
				
		private EntityManager entityManager;
		
		private RestTemplate restTemplate;
		
	    private HttpHeaders httpHeaders;
	    
	    private List<String> compiereProdId;
	    
		
		
		public DrillsService(DrillsRepository drillsRepository, EntityManager entityManager) {
			this.entityManager = entityManager;
			this.drillsRepository = drillsRepository;		
			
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
			 
		    String hql = "SELECT p.sku, p.name, p.features, p.compiere_product_id, p.stock, p.prod_images, p.prod_materials FROM Drills p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc";
			TypedQuery<ProductDTO> query = sessionQuery.createQuery(hql, ProductDTO.class);
			query.setFirstResult(0);
			query.setMaxResults(100);
			products = query.getResultList();  
			
			this.compiereProdId.clear();
			products.forEach(prod -> this.compiereProdId.add(prod.getCompiere_product_id()));
			
			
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
				 
				
		    productsByCategory.setCountByCategory(drillsRepository.getCountProductByCateg());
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
		public List<Filter_Specs> getFiltersByCriterias(Filter_Selected_Categ listFiltersSelected) {
			 
			 Session session = this.entityManager.unwrap(Session.class);
			 SessionFactory sessionFactory = session.getSessionFactory(); 
			 StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
			 
			 List<String> listFiltersOptions = new ArrayList<>();
		     List<Filter_Specs> listFilters = new ArrayList<>();
		     List<Filter_Selected> listSelected = listFiltersSelected.getFilters_Selected();
		     int id = 0;
		     String paramQuery;
			
			List<String> drillsFilters = new ArrayList<>(Arrays.asList( "prod_materials", "internal_coolant_ic", "tool_material" , "cutting_diameter",  
		              "shank_diameter", "geometry", "point_angle", "hole_depth"));
			
			
			String hql = "Select Distinct ";	
			String conditions = " Where ";
			
			 
			listSelected = listSelected.stream().filter(filt -> filt.getFilterSelected().size() != 0).collect(Collectors.toList());
			
			if(listSelected.size() > 0) {
			
			 for(int i = 0; i < listSelected.size(); i++) {
				 
			    if(drillsFilters.indexOf(listSelected.get(i).getName()) != -1 && listSelected.get(i).getFilterSelected().size() > 0) {
			    			    
			    	int index = drillsFilters.indexOf(listSelected.get(i).getName());
			    	
			    
			    	  drillsFilters.remove(index);
			    	
			    
			    	if(listSelected.get(i).getName().equalsIgnoreCase("prod_materials")) {
			    		
		    		    conditions += "material_name";
					    conditions += " Like ";
					    
					    conditions += "'%" + listSelected.get(i).getFilterSelected().get(0) + "%'";
					   	    			
		    		} 
                    else if (listSelected.get(i).getName().equalsIgnoreCase("hole_depth")) {
		    			
		    			conditions += "cast(usable_length as BigDecimal) >= ";
					    
					    
					    String holeDepthFromFilter = listSelected.get(i).getFilterSelected().get(0);
					    BigDecimal holeDepth = new BigDecimal(holeDepthFromFilter.trim().replace(",", "."))
					            .setScale(2, RoundingMode.DOWN);
					    
					    conditions += holeDepth.toPlainString();
		    		}
			    	else {
			    	
			    	    conditions += listSelected.get(i).getName();
					    conditions += " = ";
					    
					    conditions += "'" + listSelected.get(i).getFilterSelected().get(0) + "'";					   
		    		}
			    	
			    	 index = i;
					 index++;
					    
					 conditions += " and ";	
				  }
				} 
			}
					
				 conditions += "webshop_show_stores = 'All'";
			 
			 
			 for(String filter : drillsFilters) { 
				 
				 listFiltersOptions.clear();
				 
				 hql = "Select Distinct ";
				 
				 Filter_Specs filterSpec = new Filter_Specs();
				 id++;
				 			 
			
				 if((conditions.contains("=") || conditions.contains(">")) && !conditions.contains("Like") && !filter.equalsIgnoreCase("prod_materials")) {
						
				     hql += filter + " From Drills p" + conditions;
				 }
				     
				 else if((conditions.contains("=") || conditions.contains(">")) && filter.equalsIgnoreCase("prod_materials")) {
							
					 hql += "m.material_name" + " From Drills p Inner Join p.prod_materials m" + conditions;
				 } 
				 
				 else if(conditions.contains("Like") && !filter.equalsIgnoreCase("prod_materials")) {
					 
					 hql += filter + " From Drills p Inner Join p.prod_materials m" + conditions;
				 }
				
				 else {
					 hql += filter + " From Drills";
				 }
		 		  
				 
				try { 	
										 
				  TypedQuery<String> query = sessionQuery.createQuery(hql, String.class );
					
				   listFiltersOptions = query.getResultList();	
				   
				   listFiltersOptions.removeAll(Arrays.asList("", null));
				   
				   ArrayList<String> newOptions = new ArrayList<>();
				   
				   if (filter.equalsIgnoreCase("prod_materials")) {
					   				   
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
				   
				   if (filter.equalsIgnoreCase("prod_materials")) {
					   
					   filterSpec.setOptions(newOptions);				   
				   } else {			   
				       filterSpec.setOptions(new ArrayList<>(listFiltersOptions));			   
				   }
				   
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
			
			case "prod_materials":	
				name = "Material";
				break;
			
			case "internal_coolant_ic":	
				name = "Internal Coolant Supply";
				break;

			case "tool_material":
				name = "Tool Material";
				break; 

			case "cutting_diameter":	
				name = "Cutting Diameter (DC)";
				break;

			case "shank_diameter":
				name = "Shank Diameter (DCON)";
				break; 
				
			case "geometry":	
				name = "Specification";
				break;

			case "point_angle":
				name = "Point Angle (SIG)";
				break; 
				
			default: 
				name = null;
			}	
				
			return name;
		}
		
		
		
		@Transactional
		public List<ProductDTO> getProductsByPage(int page, int size) {
			
			 String sortDirection = "asc";
			 String sortBy = "rankingByEdp";
	            
			 Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
		     Pageable pageable = PageRequest.of(page, size, sort);
		         
		        
		     
		     return this.drillsRepository.getProductByCategorie(pageable).collect(Collectors.toList());		
			   
		} 
		
		
		@Transactional
		public Drills getProductDetailsBySku(String sku) throws JsonProcessingException, JSONException {
			
			    RestTemplate restTemplate = new RestTemplate();
			    HttpHeaders httpHeaders = new HttpHeaders();
			    
				 Drills drillsDetails = new Drills();
			     drillsDetails = this.drillsRepository.getProductBySku(sku);	
			  
			     
			     httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
				    httpHeaders.set("webshop-origin", "STD");
				    httpHeaders.set("organization-id", "1000001");
				    httpHeaders.set("product-ids", "[" + drillsDetails.getCompiere_product_id() + "]" );
				    
				    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

		            ResponseEntity<String> response = restTemplate.exchange(
		                url, HttpMethod.GET, entity, String.class);
				   
		            JSONObject jsonObject  = new JSONObject(response.getBody());
		            
		            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
		            
		            ObjectMapper objectMapper = new ObjectMapper();

		         						
		            StockData stockData = objectMapper.readValue(jsonArray.get(0).toString(), StockData.class);
					System.out.println(stockData);
					
					drillsDetails.setStock(stockData.getStock().get(0).getStock_qty());
		                      
		                      
			     return drillsDetails;
					   
		} 
		
		
		
		@Transactional
		public ProductByCategory getProductsByFilters(Filter_Selected_Categ listFiltersSelected) throws JsonMappingException, JsonProcessingException {
			
		   	
			List<Drills> products = new ArrayList<>();
		    List<ProductDTO> productsDTO = new ArrayList<>();
		    ProductByCategory productsByCategory = new ProductByCategory();
		  		
			 Specification<Drills> specifications = DrillsSpecifications.getSpecification(listFiltersSelected);
			
			 Sort sort = Sort.by("rankingByEdp").ascending();
			 
	         Filter_Selected filtersMaterial = new Filter_Selected();
			 filtersMaterial = listFiltersSelected.getFilters_Selected().stream().filter(fi -> fi.getName().equalsIgnoreCase("prod_materials")).findFirst().orElse(null);
			 
	         
	         if(filtersMaterial != null) {
	        	 
	        	 if(filtersMaterial.getFilterSelected().size() > 0) {
	        	         	  
	        	 for(String opt : filtersMaterial.getFilterSelected()) {
	        		  
	        		  
	        		  if(opt.equalsIgnoreCase("material_1")) {       			  
	        			 sort = Sort.by("rankingByp").ascending();
	        		  }
	        		  if(opt.equalsIgnoreCase("material_2")) {       			  
	         			 sort = Sort.by("rankingBym").ascending();
	         		  }
	        		  if(opt.equalsIgnoreCase("material_3")) {       			  
	         			 sort = Sort.by("rankingByk").ascending();
	         		  }
	        		  if(opt.equalsIgnoreCase("material_4")) {       			  
	         			 sort = Sort.by("rankingByn").ascending();
	         		  }
	        		  if(opt.equalsIgnoreCase("material_5")) {       			  
	         			 sort = Sort.by("rankingBys").ascending();
	         		  }
	        		  if(opt.equalsIgnoreCase("material_6")) {       			  
	         			 sort = Sort.by("rankingByh").ascending();
	         		  }
	        		  
	        		}
	        		  	        	  
	            }          
	         }   
	           
	         System.out.println(sort);
	            
			 
			 Pageable pageable = PageRequest.of(listFiltersSelected.getCurrentPage(), listFiltersSelected.getSize(), sort);
			
			   products = drillsRepository.findAll(specifications, pageable).getContent();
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
			 Root<Drills> drillsRoot = criteriaQuery.from(Drills.class);
			 
		    
			    List<Predicate> predicates = new ArrayList<>();
			    
			    
			    	if (listFiltersSelected.getCategory() != null) {
		                predicates.add(builder.equal(builder.lower(drillsRoot.get("family")), listFiltersSelected.getCategory().toLowerCase()));	
		                predicates.add(builder.equal(builder.lower(drillsRoot.get("webshop_show_stores")), "All".toLowerCase()));
		            }
		            
		               for(Filter_Selected fi : listFiltersSelected.getFilters_Selected()) {
		            	
		            	   System.out.println(fi.getName());
		            	   
		            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
		            		   
		            		   for(String opt : fi.getFilterSelected()) {	 
			            		  		            		 		   	            		  
			            		  predicates.add(builder.like(drillsRoot.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
			            	  }		
		            	   } 
		            	   
		                   if(!fi.getName().equalsIgnoreCase("prod_materials") && !fi.getName().equalsIgnoreCase("hole_depth")  &&  fi.getFilterSelected().size() > 0) {
		            	   
		            	     for(String opt : fi.getFilterSelected()) {	 
		            		   	            		  
		            		      predicates.add(builder.equal(builder.lower(drillsRoot.get(fi.getName())), opt.toLowerCase()));	 
		            		  
		            	      }	            
		                    }   
		                   
		                   if(fi.getName().equalsIgnoreCase("hole_depth") &&  fi.getFilterSelected().size() > 0) {
			            	   
				            	for(String opt : fi.getFilterSelected()) {	 
				            		
				            		 BigDecimal value = new BigDecimal(opt.trim().replace(",", "."))
				            		            .setScale(2, RoundingMode.DOWN);
				            		   			            		  		            		   	            		  
				            	   predicates.add(builder.greaterThanOrEqualTo(drillsRoot.get("usable_length").as(BigDecimal.class), value));	            		            		
				               }	            
				            } 		            	   
		            } 
		              
		               criteriaQuery.select(builder.count(drillsRoot)).where(builder.and(predicates.toArray(new Predicate[0])));
		               productsByCategory.setCountByCategory(Long.valueOf(entityManager.createQuery(criteriaQuery).getSingleResult()).intValue()); 
		               
		               System.out.println(productsByCategory.getCountByCategory());
		              
			 productsByCategory.setList_products(productsDTO);
			 		
			 return productsByCategory;
		}
		
		
		@Transactional
		public List<Drills> getProductsCompare(List<String> listSku) {
						 		 
			 List<Drills> listProducts = this.drillsRepository.findAllById(listSku);
			 			 		 
			 return listProducts;
		}
		

}
