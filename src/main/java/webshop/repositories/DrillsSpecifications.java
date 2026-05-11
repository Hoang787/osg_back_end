package webshop.repositories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import webshop.models.Drills;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Images;
import webshop.models.Taps;

public class DrillsSpecifications {
	
 public static Specification<Drills> getSpecification(Filter_Selected_Categ filterDto) {
	   
		 
		 
		 return (root, query, criteriaBuilder) -> {

	            List<Predicate> predicates = new ArrayList<>();
	            

	            if (!filterDto.getCategory().equalsIgnoreCase("Product")) {
	            	
	              /*  predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get("family")), filterDto.getCategory().toLowerCase())); */
	                
	                Join<Images, Drills> drillsJoinImages = root.join("prod_images", JoinType.INNER);
	                
	                predicates.add(criteriaBuilder.isNotNull(drillsJoinImages.get("productDrill")));
	              
	                for(Filter_Selected fi : filterDto.getFilters_Selected()) {
		            	
		            	   System.out.println(fi.getName());
		            	   
	                    if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
		            		   
		            		   for(String opt : fi.getFilterSelected()) {	 
			            		   
			            		   System.out.println(opt);
			            		 		   	            		  
			            		  predicates.add(criteriaBuilder.like(root.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
			            	  }		
		            	} 
		            	   
		                if(fi.getName() != "prod_materials" && fi.getName() != "hole_depth" && fi.getFilterSelected().size() > 0) {
		            	   
		            	   for(String opt : fi.getFilterSelected()) {	 
		            		   
		            		   System.out.println(opt);
		            		   System.out.println(criteriaBuilder.lower(root.get(fi.getName())));
		            		   	            		  
		            		  predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get(fi.getName())), opt.toLowerCase()));	            		            		
		            	  }	            
		                }   
		                
		                
		                if(fi.getName().equalsIgnoreCase("hole_depth") &&  fi.getFilterSelected().size() > 0) {
		                	
		                	System.out.println(fi.getFilterSelected().size());
			            	   
			            	for(String opt : fi.getFilterSelected()) {	 
			            		   
			            		   System.out.println(opt);
			            		   System.out.println(criteriaBuilder.lower(root.get("usable_length")));
			            		   
			            		  		            		   	            		  
			                  predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("usable_length").as(Double.class), Double.parseDouble(opt)));	            		            		
			               }	            
			            } 
		            } 
	            }
	            
	            
	            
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
