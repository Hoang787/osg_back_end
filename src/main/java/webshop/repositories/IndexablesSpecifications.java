package webshop.repositories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Indexables;
import webshop.models.Reamers;

public class IndexablesSpecifications {
	
	public static Specification<Indexables> getSpecification(Filter_Selected_Categ filterDto) {
		   
	 	 
		 return (root, query, criteriaBuilder) -> {

	            List<Predicate> predicates = new ArrayList<>();
	            

	            if (!filterDto.getCategory().equalsIgnoreCase("Product")) {
	            	
	            	predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get("webshop_show_stores")), "All".toLowerCase()));
	            
	                for(Filter_Selected fi : filterDto.getFilters_Selected()) {
		            	
		            	   
		            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
		            		   
		            		   for(String opt : fi.getFilterSelected()) {	 
			            		 		   	            		  
			            		  predicates.add(criteriaBuilder.like(root.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
			            	  }		
		            	   } 
		            	   
		                   if(fi.getName() != "prod_materials"  &&  fi.getFilterSelected().size() > 0) {
		            	   
		            	     for(String opt : fi.getFilterSelected()) {	 
		            		   	            		  
		            		  predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get(fi.getName())), opt.toLowerCase()));	            		            		
		            	  }	            
		                }   
		            	   
		            }
	            };
	            
	            if (filterDto.getCategory().equalsIgnoreCase("Product")) {
	            	
	            	
		              for(Filter_Selected fi : filterDto.getFilters_Selected()) {
		            	  
		            	  for(String opt : fi.getFilterSelected()) {	  
		            		  
		                	   predicates.add(criteriaBuilder.like(root.get("sku"), opt + "%"));	       
			                   predicates.add(criteriaBuilder.like(root.get("name"), opt + "%"));
			            	  
			            	  }
			              }
		          	  		            	
				        }
			               
			               
			            if(!filterDto.getCategory().equalsIgnoreCase("Product")) {
			               
			              return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
			              
			            } else {
			            	
			              return criteriaBuilder.or(predicates.toArray(new Predicate[0]));
			            }

	        };
	    }


}
