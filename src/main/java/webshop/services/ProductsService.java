package webshop.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import webshop.models.Drills;
import webshop.models.Filter_Selected;
import webshop.models.Filter_Selected_Categ;
import webshop.models.Gauges;
import webshop.models.Indexables;
import webshop.models.Mills;
import webshop.models.ProductDTO;
import webshop.models.Products;
import webshop.models.Reamers;
import webshop.models.Taps;
import webshop.repositories.DrillsRepository;
import webshop.repositories.DrillsSpecifications;
import webshop.repositories.EndMillsRepository;
import webshop.repositories.EndMillsSpecifications;
import webshop.repositories.GaugesRepository;
import webshop.repositories.GaugesSpecifications;
import webshop.repositories.IndexablesRepository;
import webshop.repositories.IndexablesSpecifications;
import webshop.repositories.ReamersRepository;
import webshop.repositories.ReamersSpecifications;
import webshop.repositories.TapsRepository;
import webshop.repositories.TapsSpecifications;


@Service
public class ProductsService {

	private TapsRepository tapsRepository;
	private DrillsRepository drillsRepository;
	private EndMillsRepository endMillsRepository;
	private ReamersRepository reamersRepository;
	private IndexablesRepository indexablesRepository;
	private GaugesRepository gaugesRepository;
	
	private EntityManager entityManager;

		
	public ProductsService() {
		
	}


	@Autowired
	public ProductsService(TapsRepository tapsRepository, DrillsRepository drillsRepository,
			EndMillsRepository endMillsRepository, ReamersRepository reamersRepository,
			IndexablesRepository indexablesRepository, GaugesRepository gaugesRepository, EntityManager entityManager) {
		
		this.tapsRepository = tapsRepository;
		this.drillsRepository = drillsRepository;
		this.endMillsRepository = endMillsRepository;
		this.reamersRepository = reamersRepository;
		this.indexablesRepository = indexablesRepository;
		this.gaugesRepository = gaugesRepository;
		this.entityManager = entityManager;
	}



	@Transactional
	public List<ProductDTO> getProductsBySearch(Filter_Selected_Categ filtersCateg) {
		
		
		List<ProductDTO> listProducts = new ArrayList<>();
		Filter_Selected filterSelected = new Filter_Selected();
		
		/* filterSelected.setName("w_store");
		filterSelected.setFilterSelected(new ArrayList<String>(Arrays.asList("1")));
	    filtersCateg.getFilters_Selected().add(filterSelected); */
		
		 Specification<Taps> specificationsTaps = TapsSpecifications.getSpecification(filtersCateg);
		
         Specification<Drills> specificationsDrills = DrillsSpecifications.getSpecification(filtersCateg);
		 Specification<Mills> specificationsMills = EndMillsSpecifications.getSpecification(filtersCateg);
		 Specification<Reamers> specificationsReamers = ReamersSpecifications.getSpecification(filtersCateg);
		 Specification<Indexables> specificationsIndex = IndexablesSpecifications.getSpecification(filtersCateg);
		 Specification<Gauges> specificationsGauges = GaugesSpecifications.getSpecification(filtersCateg);
	
		 
		 System.out.println(specificationsTaps);
		 
		 Sort sort = Sort.by("brand").ascending().and(Sort.by("rankingByEdp").ascending());
				
		listProducts = this.tapsRepository.findAll(specificationsTaps, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList());
		
		listProducts.addAll(this.drillsRepository.findAll(specificationsDrills, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList()));
		
		listProducts.addAll(this.endMillsRepository.findAll(specificationsMills, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList()));
		
		listProducts.addAll(this.reamersRepository.findAll(specificationsReamers, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList()));
		
		listProducts.addAll(this.indexablesRepository.findAll(specificationsIndex, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList()));
		
		listProducts.addAll(this.gaugesRepository.findAll(specificationsGauges, sort).stream().map(pr -> new ProductDTO(pr.getSku(), pr.getName(), pr.getCompiere_product_id(), pr.getProd_images())).collect(Collectors.toList()));
		
		
		
		
		return listProducts;
	};
	
	
	public Products getProductDetailsBySku(String sku) {
		
		Products productToSearch = null;
		
		if(this.tapsRepository.findById(sku).isPresent()) {
			
			productToSearch = this.tapsRepository.findById(sku).orElse(null);
		};
		
	    if(this.drillsRepository.findById(sku).isPresent()) {
			
			productToSearch = this.drillsRepository.findById(sku).orElse(null);
		}
	
	    if(this.endMillsRepository.findById(sku).isPresent()) {
		
		    productToSearch = this.endMillsRepository.findById(sku).orElse(null);
	    }
	
	    if(this.reamersRepository.findById(sku).isPresent()) {
		
		    productToSearch = this.reamersRepository.findById(sku).orElse(null);
	    }
	
	    if(this.indexablesRepository.findById(sku).isPresent()) {
		
		    productToSearch = this.indexablesRepository.findById(sku).orElse(null);
	    }
	
	    if(this.gaugesRepository.findById(sku).isPresent()) {
		
		    productToSearch = this.gaugesRepository.findById(sku).orElse(null);
	    }
		
		
		System.out.println(productToSearch.getName());
		
		
		return productToSearch;
	
	}
	
	
	
	
	
	
}
