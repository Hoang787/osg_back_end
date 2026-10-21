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
import webshop.models.Indexables;
import webshop.models.ProductByCategory;
import webshop.models.ProductDTO;
import webshop.models.Reamers;
import webshop.models.StockData;
import webshop.models.Suggestions;
import webshop.models.Taps;
import webshop.repositories.IndexablesRepository;
import webshop.repositories.IndexablesSpecifications;
import webshop.repositories.TapsRepository;
import webshop.repositories.TapsSpecifications;


@Service
public class IndexablesService {
	
	    private final String url = "http://api.osgeurope.com:5100/get_stockonly";
	
	    private IndexablesRepository indexablesRepository;
		
		private EntityManager entityManager;
		
		private RestTemplate restTemplate;
			
		private HttpHeaders httpHeaders;
		    
		private List<String> compiereProdId;
		
		
        @Autowired
		public IndexablesService(IndexablesRepository indexablesRepository, EntityManager entityManager) {
			this.entityManager = entityManager;
			this.indexablesRepository = indexablesRepository;
			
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
			 
		    String hql = "SELECT p.sku, p.name, p.features, p.compiere_product_id, p.stock, p.prod_images, p.prod_materials FROM Indexables p where p.webshop_show_stores = 'All' order by p.rankingByEdp asc";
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
				 
			
		    productsByCategory.setCountByCategory(indexablesRepository.getCountProductByCateg());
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
		public List<ProductDTO> getSuggestionsByProduct(Suggestions suggestions) {
			
			List<Indexables> listSuggestions = new ArrayList<>();
			 
	
		    listSuggestions = this.indexablesRepository.findAllById(suggestions.getSuggestions());
		     
		   
		  return listSuggestions.stream().map(prod -> new ProductDTO(prod.getSku(), prod.getName(), prod.getCompiere_product_id(), prod.getProd_images())).collect(Collectors.toList());	
			   
		     
		} 
		
		
		
		
		@Transactional
		public Indexables getProductDetailsBySku(String sku) throws JsonMappingException, JsonProcessingException, JSONException {
			
			 RestTemplate restTemplate = new RestTemplate();
			 HttpHeaders httpHeaders = new HttpHeaders();
			    
				 Indexables indexablesDetails = new Indexables();
			     indexablesDetails = this.indexablesRepository.getProductBySku(sku);	
			  
			     
			     httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
				    httpHeaders.set("webshop-origin", "STD");
				    httpHeaders.set("organization-id", "1000001");
				    httpHeaders.set("product-ids", "[" + indexablesDetails.getCompiere_product_id() + "]" );
				    
				    HttpEntity<String> entity = new HttpEntity<>(httpHeaders);

		            ResponseEntity<String> response = restTemplate.exchange(
		                url, HttpMethod.GET, entity, String.class);
				   
		            JSONObject jsonObject  = new JSONObject(response.getBody());
		            
		            JSONArray jsonArray = new JSONArray(jsonObject.get("data").toString());
		            
		            ObjectMapper objectMapper = new ObjectMapper();

		         						
		            StockData stockData = objectMapper.readValue(jsonArray.get(0).toString(), StockData.class);
					System.out.println(stockData);
					
					indexablesDetails.setStock(stockData.getStock().get(0).getStock_qty());
					  	     
					  	     
		     return indexablesDetails;			   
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
			
		     ArrayList<String> indexablesFilters = new ArrayList<>(Arrays.asList( "prod_materials", "functional_length",  "internal_coolant_ic", "cutting_diameter",  "number_cutting_edge", "depth_cut_maximum", "shank_diameter" ));
					
			String hql = "Select Distinct ";	
			String conditions = " Where ";
			
			 
			listSelected = listSelected.stream().filter(filt -> filt.getFilterSelected().size() != 0).collect(Collectors.toList());
			
			if(listSelected.size() > 0) {
			
			 for(int i = 0; i < listSelected.size(); i++) {
				 
			    if(indexablesFilters.indexOf(listSelected.get(i).getName()) != -1 && listSelected.get(i).getFilterSelected().size() > 0) {
			    			    
			    	int index = indexablesFilters.indexOf(listSelected.get(i).getName());
			    	
			    	indexablesFilters.remove(index);
			    	
			    		if(listSelected.get(i).getName().equalsIgnoreCase("prod_materials")) {
			    		
			    		    conditions += "m.material_name";
						    conditions += " Like ";
						    
						    conditions += "'%" + listSelected.get(i).getFilterSelected().get(0) + "%'";
						
			    			
			    		} else {
			    	       conditions += "p." + listSelected.get(i).getName();
					       conditions += " = ";
					    
					       conditions += "'" + listSelected.get(i).getFilterSelected().get(0) + "'";
					    
			    		}
			    		
			    	    index = i;
					    index++;
					    
					    conditions += " and ";	
			    } 		 			  
			  } 
			}
				
			 conditions += "p.webshop_show_stores = 'All'";
			 
			 for(String filter : indexablesFilters) { 
				 
				 listFiltersOptions.clear();
				 
				 hql = "Select Distinct ";
				 
				 Filter_Specs filterSpec = new Filter_Specs();
				 id++;
				 			 
				
 

				 if((conditions.contains("=") || conditions.contains(">")) && !conditions.contains("Like") && !filter.equalsIgnoreCase("prod_materials")) {
						
				     hql += filter + " From Indexables p" + conditions;
				 }
				     
				 else if((conditions.contains("=") || conditions.contains(">")) && filter.equalsIgnoreCase("prod_materials")) {
							
					 hql += "m.material_name" + " From Indexables p Inner Join p.prod_materials m" + conditions;
				 } 
				 
				 else if(conditions.contains("Like") && !filter.equalsIgnoreCase("prod_materials")) {
					 
					 hql += filter + " From Indexables p Inner Join p.prod_materials m" + conditions;
				 }
				
				 else {
					 hql += filter + " From Indexables";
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
				
				case "functional_length":	
					name = "Functional Length (LF)";
					break;

				case "internal_coolant_ic":
					name = "Internal Coolant Supply";
					break; 

				case "cutting_diameter":	
					name = "Cutting Diameter (DC)";
					break;

				case "number_cutting_edge":
					name = "Number Of Cutting Edge (ZEFP)";
					break; 
					
				case  "depth_cut_maximum":	
					name = "Depth Of Cut Maximum (APMX)";
					break;
					
				case  "shank_diameter":	
					name = "Shank Diameter (DCON)";
					break;

				default: 
					name = null;
				}	
					
				return name;
			}
		
		
		
		@Transactional
		public ProductByCategory getProductsByFilters(Filter_Selected_Categ listFiltersSelected) throws JsonMappingException, JsonProcessingException {
			
					
		    List<Indexables> products = new ArrayList<>();
		    List<ProductDTO> productsDTO = new ArrayList<>();
		    ProductByCategory productsByCategory = new ProductByCategory();
		  		
			 Specification<Indexables> specifications = IndexablesSpecifications.getSpecification(listFiltersSelected);
						 
	         Sort sort = Sort.by("rankingByEdp").ascending();	
	         
	         Filter_Selected filtersMaterial = new Filter_Selected();
			 filtersMaterial = listFiltersSelected.getFilters_Selected().stream().filter(fi -> fi.getName().equalsIgnoreCase("prod_materials")).findFirst().orElse(null);

			 
			 
	         if(filtersMaterial != null) {
	        	        	          	  
	        	 if(filtersMaterial.getFilterSelected().size() > 0) {
	        	         	  
	        	 for(String opt : filtersMaterial.getFilterSelected()) {
	        		  
	        		  
	        		  if(opt.equalsIgnoreCase("material_1")) {       			  
	        			 sort = sort.and(Sort.by("rankingByp"));
	        		  }
	        		  if(opt.equalsIgnoreCase("material_2")) {       			  
	         			 sort = sort.and(Sort.by("rankingBym"));
	         		  }
	        		  if(opt.equalsIgnoreCase("material_3")) {       			  
	         			 sort = sort.and(Sort.by("rankingByk"));
	         		  }
	        		  if(opt.equalsIgnoreCase("material_4")) {       			  
	         			 sort = sort.and(Sort.by("rankingByn"));
	         		  }
	        		  if(opt.equalsIgnoreCase("material_5")) {       			  
	         			 sort = sort.and(Sort.by("rankingBys"));
	         		  }
	        		  if(opt.equalsIgnoreCase("material_6")) {       			  
	         			 sort = sort.and(Sort.by("rankingByh"));
	         		  }
	        		  
	        		}
	        		  	        	  
	            } 
	          }
	          
	        	 			 
			 Pageable pageable = PageRequest.of(listFiltersSelected.getCurrentPage(), listFiltersSelected.getSize(), sort);
			
			 products = indexablesRepository.findAll(specifications, pageable).getContent();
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
			 Root<Indexables> indexablesRoot = criteriaQuery.from(Indexables.class);
			 
		    
			    List<Predicate> predicates = new ArrayList<>();
			    
			    
			    	if (listFiltersSelected.getCategory() != null) {
		                predicates.add(builder.equal(builder.lower(indexablesRoot.get("family")), listFiltersSelected.getCategory().toLowerCase()));
		                predicates.add(builder.equal(builder.lower(indexablesRoot.get("webshop_show_stores")), "All".toLowerCase()));
		            }
		            
		               for(Filter_Selected fi : listFiltersSelected.getFilters_Selected()) {
		            	
		            	   System.out.println(fi.getName());
		            	   
		            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
		            		   
		            		   for(String opt : fi.getFilterSelected()) {	 
			            		   
			            		   System.out.println(opt);
			            		 		   	            		  
			            		  predicates.add(builder.like(indexablesRoot.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
			            	  }		
		            	   } 
		            	   
		                   if(fi.getName() != "prod_materials"  &&  fi.getFilterSelected().size() > 0) {
		            	   
		            	     for(String opt : fi.getFilterSelected()) {	 
		            		   
		            		   System.out.println(opt);
		            		   System.out.println(builder.lower(indexablesRoot.get(fi.getName())));
		            		   	            		  
		            		  predicates.add(builder.equal(builder.lower(indexablesRoot.get(fi.getName())), opt.toLowerCase()));	 
		            		  
		            	      }	            
		                    }   
		            	   
		            } 
		              
		               criteriaQuery.select(builder.count(indexablesRoot)).where(builder.and(predicates.toArray(new Predicate[0])));
		               productsByCategory.setCountByCategory(Long.valueOf(entityManager.createQuery(criteriaQuery).getSingleResult()).intValue());
			    
		  
			 productsByCategory.setList_products(productsDTO);
			 		 
						 		
			 return productsByCategory;
		}
		
		
		@Transactional
		public List<Indexables> getProductsCompare(List<String> listSku) {
					 		 
			 List<Indexables> listProducts = this.indexablesRepository.findAllById(listSku);
			 			 		 
			 return listProducts;
		}
		

}
