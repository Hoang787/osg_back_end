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
    private CountriesRepository countryRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
    	
	   /*
       Countries country = new Countries();
       country.setCountry("Czech Republic");

       
       Factories factory = new Factories();
 
      
       factory.setName("OSG Europe Logistics SA (Slovakia Branch)");
       factory.setAddress("Račianska 22/A, 83102 Bratislava, Slovakia");
       factory.setEmail("sales-osgsvk@osgeurope.com");
       factory.setTelephone("(421)2-4329-1295");
       factory.setFax(null);
              
       
      
       /*
       Factories factory1 = new Factories();
       
       factory1.setName("Contour Fine Tooling B.V.");
       factory1.setAddress("De Vest 1C, 5555 XL, Valkenswaard, The Netherlands");
       factory1.setEmail("info@contour-diamonds.com");
       factory1.setTelephone("(31)40-2082363");
       factory1.setFax(null);
       
       
       /*
       Factories factory2 = new Factories();

       factory2.setName("BASS GmbH");
       factory2.setAddress("Bass-Strasse 1, 97996 Niederstetten, Germany");
       factory2.setEmail("info@bass-tools.com");
       factory2.setTelephone("(49)7932-892-0");
       factory2.setFax("(49)7932-892-88");
       
       
       Factories factory3 = new Factories();

       factory3.setName("OSG EX-CELL-O GmbH");
       factory3.setAddress("Karl-Ehmann-Strasse 25, 73037 Göppingen, Germany");
       factory3.setEmail("null");
       factory3.setTelephone("(49)7161-15840-0");
       factory3.setFax("(49)7161-15840-10");
       */
       
       /*
       factory.setCountry(country);
       
       
       factory1.setCountry(country);
       
       
       factory2.setCountry(country);
       
       
       factory3.setCountry(country);
       
       */
       
       /*
       country.getFactories().add(factory);
       
       
       
       country.getFactories().add(factory1);
       
       
       country.getFactories().add(factory2);
       
       
       country.getFactories().add(factory3);
       
           
       try {

        
        this.countryRepository.save(country);    
 


       } catch (Exception exc) {
	        System.out.println(exc.getMessage());
       }
       
       */

  }	
    
}
