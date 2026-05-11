package webshop.controllers;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.services.ConvertStringToNumber;
import java.text.DecimalFormat;

@Component
public class SanitizeFilters {
	
	
	
	
   public Filter_Selected_Categ sanitize(Filter_Selected_Categ filters) {
	   
	  
	   DecimalFormat df = new DecimalFormat();
	      DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance();
	      decimalFormatSymbols.setDecimalSeparator('.');
	      
	      df.setDecimalFormatSymbols(decimalFormatSymbols);
	      df.setMinimumFractionDigits(4);
	      
	      
		  
	     
	   
	  for(Filter_Selected filter : filters.getFilters_Selected()) {
		  
		  
		  
		     if(filter.getName().equalsIgnoreCase("Material")) {
	    	  
	    	     ArrayList<String> listOptions = new ArrayList<>();
	    	  
			     filter.setName("prod_materials");
			  
			  
			      for (String opt : filter.getFilterSelected()) {
			    	  
			    	  
			    	 if(opt.trim().equalsIgnoreCase("Carbon Steel")) {
			    		 opt = "material_1";
			    	 }
			   	  
			    	 if(opt.trim().equalsIgnoreCase("Stainless Steel")) {
			    		 opt = "material_2";
			    	 }
			   	  
			    	 if(opt.trim().equalsIgnoreCase("Cast Iron")) {
			    		 opt = "material_3";
			    	 }
			   	  
			    	 if(opt.trim().equalsIgnoreCase("Aluminium")) {
			    		 opt = "material_4";
			    	 }
			    	 
			   	  
			    	 if(opt.trim().equalsIgnoreCase("Titanium/Nickel Alloys")) {
			    		 opt = "material_5";
			    	 }
			    	 
			    	 if(opt.trim().equalsIgnoreCase("Hardened Steel")) {
			    		 opt = "material_6";
			    	 }
				  
			        listOptions.add(opt.trim());
			      }
			  
			     filter.setFilterSelected(listOptions);
	         };
		 
			  
		      if(filter.getName().equalsIgnoreCase("Type Tap")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("type_tap");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(opt.trim());
				  }
				  
				    filter.setFilterSelected(listOptions);
		      };
		   
		   
		   
		      if(filter.getName().equalsIgnoreCase("Hole Type Application")) {
				  filter.setName("hole_type_application");
				  
				  ArrayList<String> listOpt = new ArrayList<>();
						  
				  for (String opt: filter.getFilterSelected()) {
					  
				      
					  if(opt.trim().equalsIgnoreCase("Blind Hole")) {
						  opt = "Blind";
					  } else if (opt.trim().equalsIgnoreCase("Through And Blined Hole")) {
						  opt = "Both";
					  } else {
						  opt = "Through";
					  }	
					  
					  listOpt.add(opt);
				  }
				  
				  filter.setFilterSelected(listOpt);
				  
		     };
		     
		     
		   
			  if(filter.getName().equalsIgnoreCase("Thread Type")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				  
				  filter.setName("thread_type");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		      };
		     
		     
		     
		     		  
		      if(filter.getName().equalsIgnoreCase("Thread Pitch (TP)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("thread_pitch");
				  
                  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		      };
		   
		     
		     
			  if(filter.getName().equalsIgnoreCase("DIN")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				  
				  filter.setName("din");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
				  
		      };
		      
		      
			  
		      if(filter.getName().equalsIgnoreCase("Internal Coolant Supply")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("internal_coolant_ic");
				                   
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				     if (opt.equalsIgnoreCase("Yes")) {
				    	listOptions.add("1");
				     } else {
				    	 listOptions.add("0");
				     }
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   
		   
		   
			  if(filter.getName().equalsIgnoreCase("Thread Tolerance")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				 
				  filter.setName("thread_tolerance");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		   };
		   
		   
			  
		      if(filter.getName().equalsIgnoreCase("Thread Diameter (TD)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
				  
		    	  filter.setName("td");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		    };
		    
		    
		   
			  if(filter.getName().equalsIgnoreCase("Tool Material")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				 
				  filter.setName("tool_material");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		     };
			  
		    
		    
		      if(filter.getName().equalsIgnoreCase("Shank Diameter (DCON)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
				  
		    	  filter.setName("shank_diameter");
				  
				  if(!filters.getCategory().equalsIgnoreCase("Indexables")) {
				     
					   for (String opt : filter.getFilterSelected()) {
					  
				         listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				       }
				  
				       filter.setFilterSelected(listOptions);
				  }
				  else {
					  for (String opt : filter.getFilterSelected()) {
						  
					         listOptions.add(opt.trim());
					       }
					  
					  filter.setFilterSelected(listOptions);
				  }
				  
		     };
		     
		     
		     if(filter.getName().equalsIgnoreCase("Cutting Diameter (DC)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
				  
		    	  filter.setName("cutting_diameter");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
				  
		     };
		     
		     
		     if(filter.getName().equalsIgnoreCase("Usable Length (LU)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
				  
		    	  filter.setName("usable_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(opt.trim());
				  }
				  
				  filter.setFilterSelected(listOptions);
				  
		     };
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Tolerance Cutting Diameter (TCDC)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
				  
		    	  filter.setName("tolerance_cutting_diameter");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(opt.trim());
				  }
				  
				  filter.setFilterSelected(listOptions);
				  
		     };
		     
		     
	         if(filter.getName().equalsIgnoreCase("Shank Type")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				 
				  filter.setName("shank_type");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		      };
		      
		      
             if(filter.getName().equalsIgnoreCase("Geometry")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				 
				  filter.setName("geometry");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		      };
		   
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Coating")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				 
				  filter.setName("coating");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				      filter.setFilterSelected(listOptions);
		     };
			  
		     
		     
		   
			  if(filter.getName().equalsIgnoreCase("Functional Length (LF)")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				  
				  filter.setName("functional_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
					  listOptions.add(opt);
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     
			  if(filter.getName().equalsIgnoreCase("Corner Radius (RE)")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				  
				  filter.setName("corner_radius");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
					  listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
			  
		      if(filter.getName().equalsIgnoreCase("Thread Chamfer Length (THCHL)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("thread_chamfer_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Depth Of Cut Maximum (APMX)") && !filters.getCategory().equalsIgnoreCase("Indexables")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("depth_cut_maximum");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     if(filter.getName().equalsIgnoreCase("Depth Of Cut Maximum (APMX)") && filters.getCategory().equalsIgnoreCase("Indexables")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("depth_cut_maximum");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(opt.trim().toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		    
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Number Of Cutting Edge (ZEFP)") && !filters.getCategory().equalsIgnoreCase("Indexables")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("peripheral_cutting_edge");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     if(filter.getName().equalsIgnoreCase("Number Of Cutting Edge (ZEFP)") && filters.getCategory().equalsIgnoreCase("Indexables")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("peripheral_cutting_edge");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(opt.trim().toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Usable Length Diameter Rate (ULDR)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("usable_length_diameter_rate");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		    
		     
		     
		     if(filter.getName().equalsIgnoreCase("Head Length (LH)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("head_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     
		     
		     if(filter.getName().equalsIgnoreCase("Total Length (OAL)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("total_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		     
		     
		     if(filter.getName().equalsIgnoreCase("Point Angle (SIG)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("point_angle");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				    listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		     };
		    
		   
			  if(filter.getName().equalsIgnoreCase("Cutting Direction")) {
				  
				  ArrayList<String> listOptions = new ArrayList<>();
				  
				  filter.setName("cutting_direction");
				  
                 		
				  
				  filter.setFilterSelected(listOptions);
		     };
			
		   
		      if(filter.getName().equals("A-Brand")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
				  filter.setName("a_brand");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				     if (opt.equalsIgnoreCase("Yes")) {
				    	listOptions.add("1");
				     } else {
				    	 listOptions.add("0");
				     }
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   

		      if(filter.getName().equalsIgnoreCase("Specification")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
					 
				  filter.setName("geometry");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   
		    if(filter.getName().equalsIgnoreCase("Gauge Thread Size")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
					 
				  filter.setName("gauge_size");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(opt.trim());
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   
		    if(filter.getName().equalsIgnoreCase("Gauge Pitch")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
					 
				  filter.setName("gauge_pitch");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   
		    if(filter.getName().equalsIgnoreCase("Thread Length (THLGTH)")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
					 
				  filter.setName("thread_length");
				  
				  
				  for (String opt : filter.getFilterSelected()) {
					  
				      listOptions.add(df.format(Double.parseDouble(opt.trim())).toString());
				  }
				  
				  filter.setFilterSelected(listOptions);
		   };
		   
		   
		   if(filter.getName().equalsIgnoreCase("Hole Depth")) {
		    	  
		    	  ArrayList<String> listOptions = new ArrayList<>();
		    	  
		    	  DecimalFormat decimalFormat = new DecimalFormat();
		    	  DecimalFormatSymbols decimalSymbols = DecimalFormatSymbols.getInstance();
			      decimalSymbols.setDecimalSeparator('.');
			      
			      decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
			      decimalFormat.setMinimumFractionDigits(2);
		    	  
				  filter.setName("hole_depth");
				  
				  System.out.println(filter.getFilterSelected().size());
				  
				     if(filter.getFilterSelected().size() > 0 && !filter.getFilterSelected().get(0).isEmpty()) {
					  
					   for (String opt : filter.getFilterSelected()) {
						  
						  listOptions.add(decimalFormat.format(Double.parseDouble(opt.trim())).toString());
					   }
				     } else {
				    	  listOptions.add(String.valueOf(0)); 
				     }
				  
			      filter.setFilterSelected(listOptions);
		   };
		   
		   	      
		   
	  }
	  
	      
	   return filters;
   }

}
