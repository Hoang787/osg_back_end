package webshop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import webshop.models.Brands;
import webshop.models.Products;
import webshop.models.VideoYoutube;
import webshop.models.Youtube;
import webshop.services.ProductsService;
import webshop.services.VideoService;



@RestController
@RequestMapping("/videos")
public class VideosController {

	@Autowired
	private VideoService videoService;

	@GetMapping()
	public List<VideoYoutube> getVideosYoutube() throws JsonMappingException, JsonProcessingException {
				
		 System.out.println("Get Videos Youtube");
	     return this.videoService.getLatestVideos();
	}
	
	
	@GetMapping("/brands") 
	public List<Brands> getListBrands() {
		
		return this.videoService.getBrands();
	}
}
