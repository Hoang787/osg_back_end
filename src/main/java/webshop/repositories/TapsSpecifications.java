package webshop.repositories;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.hibernate.query.Order;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Materials;
import webshop.models.Products;
import webshop.models.Taps;
import webshop.services.ConvertStringToNumber;

public class TapsSpecifications {
	
	 public static Specification<Taps> getSpecification(Filter_Selected_Categ filterDto) {
	   
		 
		 
		 return (root, query, criteriaBuilder) -> {

	            List<Predicate> predicates = new ArrayList<>();
	            

	            if (!filterDto.getCategory().equalsIgnoreCase("Product")) {
	            	
	                predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get("family")), filterDto.getCategory().toLowerCase()));
	            	               
	                	
	                   for(Filter_Selected fi : filterDto.getFilters_Selected()) {
		            	
		            	   System.out.println(fi.getName());
		            	   
		            	   if(fi.getName().equalsIgnoreCase("prod_materials") &&  fi.getFilterSelected().size() > 0) {
		            		   
		            		   for(String opt : fi.getFilterSelected()) {	 
			            		   
			            		   System.out.println(opt);
			            		 		   	            		  
			            		  predicates.add(criteriaBuilder.like(root.get(fi.getName()).get("material_name"), "%" + opt + "%"));	            		            		
			            	  }		
		            	   } 
		            	   
		                   if(fi.getName() != "prod_materials"  &&  fi.getFilterSelected().size() > 0) {
		            	   
		            	     for(String opt : fi.getFilterSelected()) {	 
		            		   
		            		   System.out.println(opt);
		            		   System.out.println(criteriaBuilder.lower(root.get(fi.getName())));
		            		   	            		  
		            		  predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get(fi.getName())), opt.toLowerCase()));	            		            		
		            	     }	            
		                   }   
		                   		            	   
		              } 
	                   
	                   predicates.add(criteriaBuilder.equal(root.get("w_store"), "1"));
	                /*   predicates.add(criteriaBuilder.equal(root.get("webshop_show_stores"), "1")); */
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
