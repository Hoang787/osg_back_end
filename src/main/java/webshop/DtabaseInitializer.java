package webshop;

import java.io.FileReader;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import webshop.models.Categories;
import webshop.models.Countries;
import webshop.models.Cutting_Speeds;
import webshop.models.Documents;
import webshop.models.Drills;
import webshop.models.Factories;
import webshop.models.Filter_Specs;
import webshop.models.Gauges;
import webshop.models.Images;
import webshop.models.Indexables;
import webshop.models.Materials;
import webshop.models.Mills;
import webshop.models.Reamers;
import webshop.models.Specifications;
import webshop.models.Taps;
import webshop.repositories.CategoryRepository;
import webshop.repositories.CountriesRepository;
import webshop.repositories.DrillsRepository;
import webshop.repositories.EndMillsRepository;
import webshop.repositories.FactoriesRepository;
import webshop.repositories.FilterCategRepository;
import webshop.repositories.GaugesRepository;
import webshop.repositories.IndexablesRepository;
import webshop.repositories.ReamersRepository;
import webshop.repositories.SpecificationsRepository;
import webshop.repositories.TapsRepository;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

@Component
public class DtabaseInitializer implements ApplicationRunner  {

	

    @Autowired
    private GaugesRepository gaugesRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
	
	ArrayList<String> TapsFilters = new ArrayList<>(Arrays.asList("Material", "Type Tap", "Hole Type Application", "Thread Type", "Thread Pitch", "DIN", "Internal Coolant Supply","Thread Tolerance", 
			              "Thread Diameter (TD)", "Tool Material", "Connection Diameter (DCON)", "Functional Length (LF)", "Coating", "Thread Chamfer Length (THCHL)", "Cutting Direction", "A-Brand"));

    ArrayList<String> DrillsFilters = new ArrayList<>(Arrays.asList("Material", "Internal Coolant Supply", "Total Length (OAL)", "Cutting Diameter (DC)", "Groove Length (LCF)", "Tool Material", 
    		              "Connection Diameter (DCON)", "Usable Length (LU)", "Coating", "Geometry", "Point angle (SIG)", "Tolerance Cutting Diameter (TCDC)", "Shank Type", "Hole Depth", "A-Brand"));

	ArrayList<String> EndMillsFilters = new ArrayList<>(Arrays.asList("Material", "Internal Coolant Supply", "Cutting Diameter (DC)", "Tool Material", "Connection Diameter (DCON)", "Usable Length (LU)", 
			              "Corner Radius (RE)", "Depth Of Cut Maximum (APMX)", "Peripheral Cutting Edge (ZEFP)", "Functional Length (LF)", "Usable Length Diameter Rate (ULDR)", "Shank Type", "Geometry", "A-Brand"));
	
	
	
	List<Filter_Specs> filters = new ArrayList<>();
	Filter_Specs filterSpec = new Filter_Specs();
	
	ObjectMapper mapper = new ObjectMapper();
	
	
	
	List<Gauges> listGauges = new ArrayList<>();
	
	
	
	String[] HEADERS = {"sku", "categories", "enabled", "family", "a_brand", "Brand",  "compiere_product_id", "country", "created", "description",
            "name", "features", "shipment", "updated", "w_store", "webshop_show_stores", "ranking_by_edp", "ranking_h",
            "ranking_k", "ranking_m", "ranking_n", "ranking_o", "ranking_p", "ranking_s",
            "gauge_thread_size", "gauge_pitch", "gauge_sleeve", "gauge_measurable_depth", "OAL", "DCON",  "applicable_body_DC", "Spec-en_GB",
            "THLGTH"
           };
	
	/*	
	try {
	
	FileReader is = new FileReader("C:\\Users\\cao\\OSG_Webshop\\Gauges\\gauges.csv");
	
     CSVFormat.DEFAULT.builder()
     .setAllowMissingColumnNames(true).setHeader(HEADERS)
     .setSkipHeaderRecord(true).setDelimiter(";").setIgnoreEmptyLines(true).setTrim(true).build().parse(is).forEach(record -> {
	
    	 Gauges newTap = new Gauges();
    	 Images image = new Images();
    	 Materials material = new Materials();
    	 Documents document = new Documents();
    	 ArrayList<String> features = new ArrayList<>();
    	
    	 
    	 	 
    	 if(record.get(42).length() > 0) {
    	   features.add(record.get(39));
    	 }
    	 
    	 if(record.get(58).length() > 0) {
      	   features.add(record.get(40));
      	 }
    	 
    	 if(record.get(74).length() > 0) {
      	   features.add(record.get(74));
      	 }
    	 
    	 if(record.get(90).length() > 0) {
      	   features.add(record.get(90));
      	 }
    	 
    	 if(record.get(106).length() > 0) {
      	   features.add(record.get(106));
      	 }        	 
    	 
    	 
    	
 
	    	newTap.setSku(record.get(0));
	    	newTap.setCategories(record.get(1));
	    	newTap.setEnabled(record.get(2));
	    	newTap.setFamily(record.get(3));
	    	newTap.setName(record.get(122));
	    	newTap.setA_brand(record.get(19));
	    	newTap.setBrand(record.get(20));
	    	newTap.setFeatures(features);
	    	newTap.setCompiere_product_id(record.get(25));	    	
	    	newTap.setCountry(record.get(26));			    		    	
	    	newTap.setWebshop_show_stores(record.get(192));
	    	newTap.setW_store(record.get(195));
	    	newTap.setCreated(record.get(196));
	    	newTap.setUpdated(record.get(197));	 
	    	
	    	
	    	newTap.setGauge_size(record.get(38));			    	
	    	newTap.setGauge_pitch(record.get(36));
	    	newTap.setGauge_sleeve(record.get(37));
	    	newTap.setGauge_measurable_depth(record.get(35));	    	
	    	newTap.setTotal_length(record.get(125));	    	
	    	newTap.setShank_diameter(record.get(27));	 	 	    		    	
	    	newTap.setApplicable_body(record.get(17));			    	
            newTap.setGeometry(record.get(156));		    	
	    	newTap.setThread_length(record.get(172));
	    
	                  		 		     		   	    	
	        material.setProductGauge(newTap);
	    			    	
	
	image.setProduct_icons(new ArrayList<String>(Arrays.asList(record.get(132).split(","))));	
	ArrayList<String> listProductIcons = new ArrayList<String>(Arrays.asList(record.get(133).split(",")));
	ArrayList<String> listProductIconsNew = new ArrayList<>();
	for(String opt : listProductIcons) {
	    ArrayList<String> optSplit = new ArrayList<String>(Arrays.asList(opt.split("/")));
	    listProductIconsNew.add(optSplit.get(optSplit.size()-1));
	}	    	
	image.setProduct_icons_file_path(listProductIconsNew);
	
	image.setProduct_images(record.get(134));
	ArrayList<String> listProductImages = new ArrayList<String>(Arrays.asList(record.get(135).split(",")));
	ArrayList<String> listProductImagesNew = new ArrayList<>();
	for(String opt : listProductImages) {
	    ArrayList<String> optSplit = new ArrayList<String>(Arrays.asList(opt.split("/")));
	    listProductImagesNew.add(optSplit.get(optSplit.size()-1));
	}
	image.setProduct_images_file_path(listProductImagesNew);
    image.setProductGauge(newTap);

	    		    	
	    	document.setDxf_path(record.get(31));
	    	document.setStp_path(record.get(65));
	    	document.setDate_creation(record.get(196));
	    	document.setDate_update(record.get(197));		    
	    	document.setProductGauge(newTap);
	    	
	    	
	    	newTap.setProd_materials(material);
	    	newTap.setProd_images(image);
	    	newTap.setProd_documents(document);
	    	
	    
	    	listGauges.add(newTap);
	    	
	    			      
	  });
           
       this.gaugesRepository.saveAll(listGauges);
   
	} catch (Exception exc) {
		System.out.println(exc.getMessage());
	}
  */
  }
}    
