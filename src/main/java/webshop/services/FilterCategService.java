package webshop.services;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.math.NumberUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import webshop.models.Filter_Specs;
import webshop.repositories.TapsRepository;


@Service
public class FilterCategService {

 
		
	 private EntityManager entityManager;
	 
	      
  	 @Autowired
	 public FilterCategService(EntityManager entityManager) {
		
		this.entityManager = entityManager;
	
	 }



     @Transactional
	 public List<Filter_Specs> getListFilterByCateg(String categ)  {
		
	  	 
		 Session session = this.entityManager.unwrap(Session.class);
		 SessionFactory sessionFactory = session.getSessionFactory(); 
		 StatelessSession sessionQuery = sessionFactory.openStatelessSession(); // New session per request
		 
		 
		System.out.println("Processing request");

        ArrayList<String> listFiltersCateg = this.getListFiltersCateg(categ);

        List<String> listFiltersOptions = new ArrayList<>();
        List<Filter_Specs> listFilters = new ArrayList<>();
        int id = 0;
        String paramQuery = null;
	
		for(String filter : listFiltersCateg) { 
		
		
		listFiltersOptions.clear();
		Filter_Specs filterSpec = new Filter_Specs();
		id++;
				
	    paramQuery = this.getParamName(categ, filter);
	    String hql = null;
	    
	     if (filter.equalsIgnoreCase("Material")) {
			  
			  hql = "Select Distinct m." + paramQuery +  " From " + categ + " t Inner Join t.prod_materials m";
		  } else {
		  
		      hql = "Select Distinct " + paramQuery + " From " + categ;				 
		  }
			    
		try {	
		  	 		  
		  TypedQuery<String> query = sessionQuery.createQuery(hql, String.class );
			
		   listFiltersOptions = query.getResultList();
		   
		   listFiltersOptions.removeAll(Arrays.asList("", null));
		   
		   ArrayList<String> newOptions = new ArrayList<>();
		   
		   if (filter.equalsIgnoreCase("Material")) {
			   				   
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
		   
		   if (filter.equalsIgnoreCase("geometry")) {
			   
			   ArrayList<String> updatedOptions = new ArrayList<>(listFiltersOptions);
			   
			   updatedOptions.forEach((opt) -> {
				   if(opt.equalsIgnoreCase("Ball nose") || opt.equalsIgnoreCase("Corner Radius") || opt.equalsIgnoreCase("Squea")) {
					  newOptions.add(opt);
				   }
			   });
			   
		   }  
		   
		   System.out.println(newOptions);
		   
	       filterSpec.setId(id);
		
		   filterSpec.setName(filter);
		   
		   
		   
		   if (filter.equalsIgnoreCase("material") || filter.equalsIgnoreCase("geometry")) {
			   
			   filterSpec.setOptions(newOptions);				   
		   } else {			   
		       filterSpec.setOptions(new ArrayList<>(listFiltersOptions));			   
		   }		   
		   
		   listFilters.add(filterSpec);
		   	   
		}  catch (Exception exc) {
					
		    throw exc;			
		}  finally {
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

	 
	 
	 private ArrayList<String> getListFiltersCateg(String category) {
		 
		 ArrayList<String> listFilters;
		 
		 if(category.equalsIgnoreCase("Taps")) {
		 
		      listFilters = new ArrayList<>(Arrays.asList( "Material", "Type Tap", "Hole Type Application", "Thread Type", "Internal Coolant Supply", "Thread Diameter (TD)", 
		    		  "Thread Pitch (TP)", "Thread Tolerance", "Thread Chamfer Length (THCHL)", "Cutting Direction", "DIN", "Tool Material", "Shank Diameter (DCON)" ));
		 		 
		 
		 } else if (category.equalsIgnoreCase("Drills")) {
		 
		      listFilters = new ArrayList<>(Arrays.asList( "Material", "Internal Coolant Supply", "Tool Material" , "Cutting Diameter (DC)",  
		              "Shank Diameter (DCON)", "Specification", "Point Angle (SIG)", "Hole Depth" ));
		 
		   
		 } else if (category.equalsIgnoreCase("Mills")) {
			 
		      listFilters = new ArrayList<>(Arrays.asList( "Material", "Internal Coolant Supply",  "Tool Material", "Geometry", "Cutting Diameter (DC)",  
		    		  "Corner Radius (RE)", "Usable Length (LU)", "Shank Diameter (DCON)", "Shank Type",  
		              "Depth Of Cut Maximum (APMX)", "Number Of Cutting Edge (ZEFP)"));
		 		   
		 } 
		 
		 else if(category.equalsIgnoreCase("Reamers") ) {
			 
			 listFilters = new ArrayList<>(Arrays.asList( "Material", "Tool Material", "Cutting Diameter (DC)", "Thread Chamfer Length (THCHL)", "Number Of Cutting Edge (ZEFP)", "Shank Diameter (DCON)"));
		 } 
		 
		 else if(category.equalsIgnoreCase("Indexables") ) {
			 
			 listFilters = new ArrayList<>(Arrays.asList( "Material", "Functional Length (LF)", "Internal Coolant Supply", "Cutting Diameter (DC)", "Number Of Cutting Edge (ZEFP)", "Depth Of Cut Maximum (APMX)", "Shank Diameter (DCON)"));
		 }
		 
         else if(category.equalsIgnoreCase("Gauges") ) {
			 
			 listFilters = new ArrayList<>(Arrays.asList( "Specification", "Gauge Thread Size", "Gauge Pitch", "Thread Length (THLGTH)"));
		 }
		 
		 else {
			 
			 listFilters = null;
		 }
		 
		 return listFilters;
	 }
	 
	 
	 private String getParamName(String category, String filter) {
		 
		 String paramQuery;
		 
		 if (category.equalsIgnoreCase("Taps")) {
		 
		 switch(filter)  {
		 
		    case "Material":
		        paramQuery = "material_name";
		        break;
			
			case "Type Tap":	
				paramQuery = "tool_type";
				break;

			case "Hole Type Application":
				paramQuery = "hole_type_application";
				break; 

			case "Thread Type":	
				paramQuery = "thread_type";
				break;

			case "Thread Pitch (TP)":
				paramQuery = "thread_pitch";
				break; 
				
			case "DIN":	
				paramQuery = "din";
				break;

			case "Internal Coolant Supply":
				paramQuery = "internal_coolant_ic";
				break; 
				
			case "Thread Tolerance":	
				paramQuery = "thread_tolerance";
				break;

			case "Thread Diameter (TD)":
				paramQuery = "td";
				break; 
				
			case "Tool Material":
				paramQuery = "tool_material";
				break; 

			case "Shank Diameter (DCON)":	
				paramQuery = "shank_diameter";
				break;

			case "Functional Length (LF)":
				paramQuery = "functional_length";
				break; 
				

			case "Thread Chamfer Length (THCHL)":
				paramQuery = "thread_chamfer_length";
				break; 
				
			case "Cutting Direction":	
				paramQuery = "cutting_direction";
				break;

				
			default: 
				paramQuery = null;
			}	
		 
		 } else if (category.equalsIgnoreCase("Drills")) {
			 
			 switch(filter)  {
			 
			    case "Material":
			        paramQuery = "material_name";
			        break;
				
				case "Internal Coolant Supply":	
					paramQuery = "internal_coolant_ic";
					break;

				case "Total Length (OAL)":
					paramQuery = "total_length ";
					break; 

				case "Cutting Diameter (DC)":	
					paramQuery = "cutting_diameter";
					break;

				case "Groove Length (LCF)":
					paramQuery = "groove_length";
					break; 
					
				case "Tool Material":	
					paramQuery = "tool_material";
					break;

				case "Shank Diameter (DCON)":
					paramQuery = "shank_diameter";
					break; 
					
				case "Usable Length (LU)":	
					paramQuery = "usable_length";
					break;  

				case "Specification":	
					paramQuery = "geometry";
					break;

				case "Point Angle (SIG)":
					paramQuery = "point_angle";
					break; 
					
				case "Tolerance Cutting Diameter (TCDC)":	
					paramQuery = "tolerance_cutting_diameter";
					break;

				case "Shank Type":
					paramQuery = "shank_type";
					break; 

					
				default: 
					paramQuery = null;
				}	
									
			  }
                else if (category.equalsIgnoreCase("Mills")) {
			 
			     switch(filter)  {
			     
			     case "Material":
				        paramQuery = "material_name";
				        break;
				
			     case "Internal Coolant Supply":	
			    	 paramQuery = "internal_coolant_ic";
					 break;
					 
				 case "Total Length (OAL)":
					 paramQuery = "total_length";
					 break; 

				 case "Cutting Diameter (DC)":	
					 paramQuery = "cutting_diameter";
					 break;

				 case "Corner Radius (RE)":
					 paramQuery = "corner_radius";
					 break; 
						
				 case "Tool Material":	
					 paramQuery = "tool_material";
					 break;

				 case "Shank Diameter (DCON)":
					 paramQuery = "shank_diameter";
					 break; 
						
				 case "Usable Length (LU)":	
					 paramQuery = "usable_length";
					 break;

				 case "Depth Of Cut Maximum (APMX)":
					 paramQuery = "depth_cut_maximum";
					 break;  

				 case "Number Of Cutting Edge (ZEFP)":	
					 paramQuery = "peripheral_cutting_edge";
					 break;

				 case "Functional Length (LF)":
					 paramQuery = "functional_length";
					 break; 
						
				 case "Usable Length Diameter Rate (ULDR)":	
					 paramQuery = "usable_length_diameter_rate";
					 break;

				 case "Shank Type":
					 paramQuery = "shank_type";
					 break; 
						
				 case "Geometry":	
					paramQuery = "geometry";
					break;

						
				 default: 
					paramQuery = null;
			     }
               } 
		         else if (category.equalsIgnoreCase("Reamers")) {
		  			 
					     switch(filter)  {
					     
					     case "Material":
						        paramQuery = "material_name";
						        break;
						
					     case "Tool Material":	
					    	 paramQuery = "tool_material";
							 break;
							 
						 case "Cutting Diameter (DC)":
							 paramQuery = "cutting_diameter";
							 break; 

						 case "Thread Chamfer Length (THCHL)":	
							 paramQuery = "thread_chamfer_length";
							 break;

						 case "Number Of Cutting Edge (ZEFP)":
							 paramQuery = "peripheral_cutting_edge";
							 break; 
								

						 case "Shank Diameter (DCON)":
							 paramQuery = "shank_diameter";
							 break; 
																
					 default: 
					  paramQuery = null;
				  }
									
			}
		         else if (category.equalsIgnoreCase("Indexables")) {
					 
		        	  		        	 
				     switch(filter)  {
				     
				     case "Material":
					        paramQuery = "material_name";
					        break;
				     
				     case "Functional Length (LF)":
						 paramQuery = "functional_length";
						 break;
					
				     case "Internal Coolant Supply":	
				    	 paramQuery = "internal_coolant_ic";
						 break;
						 
					 
					 case "Cutting Diameter (DC)":	
						 paramQuery = "cutting_diameter";
						 break;

							
					 case "Depth Of Cut Maximum (APMX)":
						 paramQuery = "depth_cut_maximum";
						 break;  

					 case "Number Of Cutting Edge (ZEFP)":	
						 paramQuery = "peripheral_cutting_edge";
						 break;
						 
					 case "Shank Diameter (DCON)":
						 paramQuery = "shank_diameter";
						 break;

							
					 default: 
						paramQuery = null;
				     }
	             } 
		 
		         else if (category.equalsIgnoreCase("Gauges")) {
					 
  		        	 
				     switch(filter)  {
				     
				     case "Specification":
						 paramQuery = "geometry";
						 break;
					
				     case "Gauge Thread Size":	
				    	 paramQuery = "gauge_size";
						 break;
						 
					 
					 case "Gauge Pitch":	
						 paramQuery = "gauge_pitch";
						 break;

							
					 case "Thread Length (THLGTH)":
						 paramQuery = "thread_length";
						 break;  

							
					 default: 
						paramQuery = null;
				     }
	             } 
	      
		 else {
			 
			paramQuery = null;
		 }
		 
		 return paramQuery;
		 
	 }



	 private Object NaN() {
		// TODO Auto-generated method stub
		return null;
	 }
	 
}
