package webshop.services;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;
import webshop.models.Brands;
import webshop.models.StockData;
import webshop.models.VideoYoutube;
import webshop.models.Youtube;
import webshop.models.YoutubeSubi;
import webshop.repositories.BrandsRepository;
import webshop.repositories.CategoryRepository;

@Service
public class VideoService {

	@Autowired
	private BrandsRepository brandsRepository;
	
	private RestTemplate restTemplate;
	
	private ArrayList<VideoYoutube> listVideos = new ArrayList<>();
	
	private final String urlJapan = "https://www.googleapis.com/youtube/v3/playlistItems?part=snippet&playlistId=";
	private final String urlSubi = "https://www.googleapis.com/youtube/v3/search?part=snippet&key="; 
	private final String urlTitan = "https://www.googleapis.com/youtube/v3/search?part=snippet&key=";
	
	private String playlistIdJapan = "UUYc6C0e3m4eeb_SO4duTzsg";
	private String channelsIdSumi = "UCji2dDlApBZQUolXSSKczjA";
	private String channelsIdTitan = "UCc2lUKVOTXKlQR7Fm7h1JfQ";
	private String apikey = "AIzaSyAX4Qkipb_3TE0lPG80NFrFeNZhppgkdbA";
	
		
	@Autowired
	public VideoService() {
		
		this.restTemplate = new RestTemplate();
	}


	public List<VideoYoutube> getLatestVideos() throws JsonMappingException, JsonProcessingException {
	
		
		 String urlYoutubeJapan = this.urlJapan + this.playlistIdJapan + "&key=" + this.apikey;
		 
		 String urlYoutubeTitan = this.urlTitan + this.apikey +  "&channelId=" + this.channelsIdTitan + "&q=OSG" + "&type=video" + "&maxResults=5";
		 
	 
		 HttpHeaders httpHeaders = new HttpHeaders();
		 httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		 		 
		 HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
       
		 ResponseEntity<String> videosJapan = restTemplate.exchange(
	                urlYoutubeJapan, HttpMethod.GET, entity , String.class); 
			   
	     JSONObject jsonObject  = new JSONObject(videosJapan.getBody()); 
	     
	     JSONArray jsonArray = new JSONArray(jsonObject.get("items").toString());
	     
	     ObjectMapper objectMapper = new ObjectMapper();
						
    	 List<Youtube> listVideoYoutubeJapan = Arrays.asList(objectMapper.readValue(jsonArray.toString(), Youtube[].class));
	     
	     System.out.println(listVideoYoutubeJapan);
	     this.listVideos.clear();
	     
	         	 
	    	 VideoYoutube video = new VideoYoutube();
	    	
	    	 video.setId(listVideoYoutubeJapan.get(0).getId());
	    	 video.setTitle(listVideoYoutubeJapan.get(0).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeJapan.get(0).getSnippet().getDescription());
	    	 video.setVideoId(listVideoYoutubeJapan.get(0).getSnippet().getResourceId().getVideoId());
	    	 
	    	 
	    	 this.listVideos.add(video);
	     
	     		 
		 entity = new HttpEntity<>(httpHeaders);
       
		 ResponseEntity<String> videosTitan = restTemplate.exchange(
	                urlYoutubeTitan, HttpMethod.GET, entity , String.class); 
			   
	     JSONObject jsonObjectTitan  = new JSONObject(videosTitan.getBody()); 
	     
	     JSONArray jsonArrayTitan = new JSONArray(jsonObjectTitan.get("items").toString());
	     
	     objectMapper = new ObjectMapper();
	     
	     List<YoutubeSubi> listVideoYoutubeTitan = Arrays.asList(objectMapper.readValue(jsonArrayTitan.toString(), YoutubeSubi[].class));
	     
	     for(int i = 0; i < 2; i++) {
	    	 
	    	 video = new VideoYoutube();
	    	
	    	 video.setId(listVideoYoutubeTitan.get(i).getIndex());
	    	 video.setTitle(listVideoYoutubeTitan.get(i).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeTitan.get(i).getSnippet().getDescription());
	    	 video.setVideoId(listVideoYoutubeTitan.get(i).getId().getVideoId());
	    	 
	    	 
	    	 this.listVideos.add(video);
	     }
	       
	    System.out.println(this.listVideos);
					
        return this.listVideos;		
	}
	
	
	@Transactional
	public List<Brands> getBrands() {
		
		return this.brandsRepository.findAll();
	}
 	
	
	
}
