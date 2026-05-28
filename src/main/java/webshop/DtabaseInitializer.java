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
    private TapsRepository tapsRepository;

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
	
	

	List<Taps> listTaps = new ArrayList<>();
	
	

	String[] HEADERS = {"sku", "categories", "enabled", "family", "a_brand", "Brand",  "compiere_product_id", "country", "created",   "description", "name", "shipment", "updated", "w_store", "webshop_show_stores", "ranking_by_edp", "ranking_h",
            "ranking_k", "ranking_m", "ranking_n", "ranking_o", "ranking_p", "ranking_s",
            "type", "Tool_type-en_GB", "thread_type", "TP", "TD", "Cutting_Direction", "DCON",
            "DIN", "DRVS", "Hole_type_application", "LF", "LU", "NOF", "PHD", "THCHL", "THCHT",
            "thread_tolerance","PHD", "PHD_MAX", "PHD_MIN", "TD_Inch", "TD_mm", "coating",
            "tool_material", "Internal_coolant_IC", 
           };


  /*
   try {

    FileReader is = new FileReader("C:\\Users\\cao\\OSG_Webshop\\TapsNew\\Taps.csv");

    DecimalFormat df = new DecimalFormat();
	      DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance();
	      decimalFormatSymbols.setDecimalSeparator('.');
	      
	      df.setDecimalFormatSymbols(decimalFormatSymbols);
	      df.setMinimumFractionDigits(2);


    CSVFormat.DEFAULT.builder()
     .setAllowMissingColumnNames(true).setHeader(HEADERS)
     .setSkipHeaderRecord(true).setDelimiter(";").setIgnoreEmptyLines(true).setTrim(true).build().parse(is).forEach(record -> {

	 Taps newTap = new Taps();
	 Images image = new Images();
	 Materials material = new Materials();
	 Documents document = new Documents();
	 Cutting_Speeds cuttingSpeeds = new Cutting_Speeds();
	
	 ArrayList<String> features = new ArrayList<>();
	 
	 if(record.get(65).length() > 0) {
	   features.add(record.get(65));
	 }
	 
	 if(record.get(66).length() > 0) {
  	   features.add(record.get(66));
  	 }
	 
	 if(record.get(67).length() > 0) {
  	   features.add(record.get(67));
  	 }
	 
	 if(record.get(68).length() > 0) {
  	   features.add(record.get(68));
  	 }
	 
	 if(record.get(69).length() > 0) {
  	   features.add(record.get(69));
  	 }
	 

	 
    	newTap.setSku(record.get(0));
    	newTap.setCategories(record.get(1));
    	newTap.setEnabled(record.get(2));
    	newTap.setFamily(record.get(3));
    	newTap.setA_brand(record.get(23));
    	newTap.setBrand(record.get(25));
    	newTap.setCoating(record.get(29));
    	newTap.setFeatures(features);
    	newTap.setCompiere_product_id(record.get(31));
    	newTap.setCountry(record.get(32));
    	newTap.setCutting_direction(record.get(36));
    	newTap.setShank_diameter(record.get(38));
    	newTap.setDin(record.get(53));
    	newTap.setHole_type_application(record.get(62));
    	newTap.setInternal_coolant_ic(record.get(63));
    	newTap.setFunctional_length(record.get(71));
    	newTap.setUsable_length(record.get(74));
    	newTap.setName(record.get(82));
    	newTap.setNumber_of_flutes(record.get(84));
    	newTap.setPhd(record.get(93));
    	newTap.setPhd_max(record.get(94));
    	newTap.setPhd_min(record.get(95));
    	newTap.setRankingByEdp(record.get(100));
    	newTap.setRankingByh(record.get(101));
    	newTap.setRankingByk(record.get(102));
    	newTap.setRankingBym(record.get(103));
    	newTap.setRankingByn(record.get(104));
    	newTap.setRankingByo(record.get(105));
    	newTap.setRankingByp(record.get(106));
    	newTap.setRankingBys(record.get(107));
    	newTap.setTd(record.get(115));
    	newTap.setTd_inches(record.get(116));
    	newTap.setTd_diameter(record.get(117));
    	newTap.setThread_chamfer_length(record.get(119));
    	newTap.setThread_chamfer_type(record.get(120));
    	newTap.setThread_tolerance(record.get(123));
    	newTap.setThread_type(record.get(124));
    	newTap.setTool_material(record.get(125));
    	newTap.setTool_type(record.get(126));
    	newTap.setThread_pitch(record.get(127));
    	newTap.setType(record.get(130));

        if(record.get(183).isEmpty() && record.get(186).equals("1")) {
          newTap.setWebshop_show_stores("All");
        } else {
    	  newTap.setWebshop_show_stores(record.get(183));
        }

    	newTap.setW_store(record.get(186));
    	newTap.setCreated(record.get(187));
    	newTap.setUpdated(record.get(188));
    	
    	
    	
    	material.setMaterial_name(record.get(75));
    	    	
    	ArrayList<String> material_pathsProv = new ArrayList<String>(Arrays.asList(record.get(75).split(",")));
    	ArrayList<String> material_pathsDef = new ArrayList<>();
    	
    	for(String materialPath : material_pathsProv) {
    	   
    		materialPath = materialPath + ".jpg";
    		material_pathsDef.add(materialPath);
    	}
    	
    	material.setMaterial_path(material_pathsDef);
    	
    	
    	
    	
    	material.setApplication_material_name(new ArrayList<String>(Arrays.asList(record.get(21).split(","))));
    	
    	ArrayList<String> application_material_pathsProv = new ArrayList<String>(Arrays.asList(record.get(21).split(",")));
    	ArrayList<String> application_material_pathsDef = new ArrayList<>();
    	
    	for(String applmaterialPath : application_material_pathsProv) {
    	   
    		applmaterialPath = applmaterialPath + ".jpg";
    		application_material_pathsDef.add(applmaterialPath);
    	}
    	
    	material.setApplication_material_path(application_material_pathsDef);
    	
        material.setProductTap(newTap);
    			    	
        
        
    	image.setDrawings(record.get(56));
    	
    	ArrayList<String> drawing_pathsProv = new ArrayList<String>(Arrays.asList(record.get(56).split(",")));
    	ArrayList<String> drawing_pathsDef = new ArrayList<>();
    	
    	for(String drawingPath : drawing_pathsProv) {
    	   
    		drawingPath = drawingPath + ".png";
    		drawing_pathsDef.add(drawingPath);
    	}
    	
    	image.setDrawings_file_path(drawing_pathsDef);
    	
    	
    	image.setProduct_icons(new ArrayList<String>(Arrays.asList(record.get(98).split(","))));
    	
    	ArrayList<String> icon_pathsProv = new ArrayList<String>(Arrays.asList(record.get(98).split(",")));
    	ArrayList<String> icon_pathsDef = new ArrayList<>();
    	
    	for(String iconPath : icon_pathsProv) {
    	   
    		iconPath = iconPath + ".png";
    		icon_pathsDef.add(iconPath);
    	}
    	
    	image.setProduct_icons_file_path(icon_pathsDef);
    	
    	
    	
    	image.setProduct_images(record.get(99));
    	   	
    	ArrayList<String> image_pathsProv = new ArrayList<String>(Arrays.asList(record.get(99).split(",")));
    	ArrayList<String> image_pathsDef = new ArrayList<>();
    	
    	for(String imagePath : image_pathsProv) {
    	   
    		imagePath = imagePath + ".png";
    		image_pathsDef.add(imagePath);
    	}
    	
    	image.setProduct_images_file_path(image_pathsDef);
    	
        image.setProductTap(newTap);
    	
    			    	
    	document.setDxf_file(record.get(58));
    	
    	if(!record.get(58).isEmpty()) {
    	document.setDxf_path(record.get(58) + ".dxf");
    	}
    	
    	document.setStp_file(record.get(113)); 
    	
    	if(!record.get(113).isEmpty()) {
    	document.setStp_path(record.get(113) + ".stp");
    	}
    
    	document.setDate_creation(record.get(187));
    	document.setDate_update(record.get(188));
    	document.setCutting_conditions(record.get(92));
    	
    	if(!record.get(92).isEmpty()) {
    	document.setCutting_conditions_path(record.get(92) + ".pdf");
    	}
    	
    	document.setProductTap(newTap);
    	
    	cuttingSpeeds.setVC_H_Full_25_35_(record.get(133));
    	cuttingSpeeds.setVC_H_Full_25_35_HRC(record.get(134));
    	cuttingSpeeds.setVC_H_Full_25_45_(record.get(135));
    	cuttingSpeeds.setVC_H_Full_35_45_(record.get(136));
    	cuttingSpeeds.setVC_H_Full_40_HRC_(record.get(137));
    	cuttingSpeeds.setVC_H_Full_44_65_(record.get(138));
    	cuttingSpeeds.setVC_H_Full_45_52_(record.get(139));
    	cuttingSpeeds.setVC_H_Full_45_55_(record.get(140));
    	cuttingSpeeds.setVC_H_Full_52_62_(record.get(141));
    	cuttingSpeeds.setVC_H_Full_60_HRC_(record.get(142));
    	cuttingSpeeds.setVC_H_Full_65_HRC_(record.get(143));
    	cuttingSpeeds.setVC_H_Full_70_HRC_(record.get(144));
    	
    	cuttingSpeeds.setVC_H_Open_25_35_(record.get(145));    	
    	cuttingSpeeds.setVC_H_Open_25_45_(record.get(146));
    	cuttingSpeeds.setVC_H_Open_35_45_(record.get(147));
    	cuttingSpeeds.setVC_H_Open_44_65_(record.get(148));
    	cuttingSpeeds.setVC_H_Open_45_52_(record.get(149));
    	cuttingSpeeds.setVC_H_Open_45_55_(record.get(150));
    	cuttingSpeeds.setVC_H_Open_45_HRC_(record.get(151));
    	cuttingSpeeds.setVC_H_Open_52_62_(record.get(152));
    	cuttingSpeeds.setVC_H_Open_60_HRC_(record.get(153));
    	cuttingSpeeds.setVC_H_Open_65_HRC_(record.get(154));
    	cuttingSpeeds.setVC_K_Full_GG_(record.get(156));
    	cuttingSpeeds.setVC_K_Full_GGG_(record.get(155));
    	cuttingSpeeds.setVC_K_Open_GG_(record.get(158));
    	cuttingSpeeds.setVC_K_Open_GGG_(record.get(157));
    	
    	cuttingSpeeds.setVC_M_Full_INOX_(record.get(159));
    	cuttingSpeeds.setVC_M_Open_INOX_(record.get(160));
    	cuttingSpeeds.setVC_N_Full_AC_ADC_(record.get(161));
    	cuttingSpeeds.setVC_N_Full_AI_(record.get(162));
    	cuttingSpeeds.setVC_N_Full_CU(record.get(163));
    	cuttingSpeeds.setVC_N_Full_W_CU(record.get(164));
    	cuttingSpeeds.setVC_N_Open_AC_ADC_(record.get(165));
    	cuttingSpeeds.setVC_N_Open_AI_(record.get(166));
    	
    	
        cuttingSpeeds.setVC_P_Full_025_C_04(record.get(167));
        cuttingSpeeds.setVC_P_Full_C_02_(record.get(168));
        cuttingSpeeds.setVC_P_Full_C_045_(record.get(169));
        cuttingSpeeds.setVC_P_Full_SCM(record.get(170));
        cuttingSpeeds.setVC_P_Open_025_C_04(record.get(171));
        cuttingSpeeds.setVC_P_Open_C_02_(record.get(172));
        cuttingSpeeds.setVC_P_Open_C_045_(record.get(173));
        cuttingSpeeds.setVC_P_Open_SCM(record.get(174));
        
        cuttingSpeeds.setVC_S_Full_Inconel_(record.get(175));
        cuttingSpeeds.setVC_S_Full_Ni_(record.get(176));
        cuttingSpeeds.setVC_S_Full_TiGr2_(record.get(177));
        cuttingSpeeds.setVC_S_Full_Ti_(record.get(178));     
        cuttingSpeeds.setVC_S_Open_Inconel_(record.get(179));
        cuttingSpeeds.setVC_S_Open_Ni_(record.get(180));
        cuttingSpeeds.setVC_S_Open_TiGr2_(record.get(181));
        cuttingSpeeds.setVC_S_Open_Ti_(record.get(182));   
        cuttingSpeeds.setProductTap(newTap);
        
    		    		    	
    	newTap.setProd_materials(material);
    	newTap.setProd_images(image);
    	newTap.setProd_documents(document);
    	newTap.setCutting_speeds(cuttingSpeeds);
    	
    
    	listTaps.add(newTap);
    	
    	this.tapsRepository.save(newTap);
    			      
     });
 
      
       } catch (Exception exc) {
	        System.out.println(exc.getStackTrace());
       }
    */
     
  }
    
}


