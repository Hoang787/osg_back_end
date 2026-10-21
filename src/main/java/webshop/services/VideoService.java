package webshop.services;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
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
import webshop.models.Video;
import webshop.models.Youtube;
import webshop.models.YoutubeSubi;
import webshop.repositories.BrandsRepository;
import webshop.repositories.CategoryRepository;
import webshop.repositories.VideoRepository;

@Service
public class VideoService {

	@Autowired
	private BrandsRepository brandsRepository;
	
	@Autowired
	private VideoRepository videoRepository;
	
	private RestTemplate restTemplate;
	
	private ArrayList<Video> listVideos = new ArrayList<>();
	
	private final String urlJapan = "https://www.googleapis.com/youtube/v3/playlistItems?part=snippet&playlistId=";
	private final String urlSubi = "https://www.googleapis.com/youtube/v3/playlistItems?part=snippet&playlistId="; 
	private final String urlTitan = "https://www.googleapis.com/youtube/v3/search?part=snippet&key=";
	
	private String playlistIdJapan = "UUYc6C0e3m4eeb_SO4duTzsg";
	private String playlistIdSubi = "PLpsve3ikTSabxNtjpSSYGKekLWXFIFGkE";
	private String channelsIdTitan = "UCc2lUKVOTXKlQR7Fm7h1JfQ";
	private String apikey = "AIzaSyAX4Qkipb_3TE0lPG80NFrFeNZhppgkdbA";
	
		
	@Autowired
	public VideoService() {
		
		this.restTemplate = new RestTemplate();
	}


	public List<Video> getLatestVideos() throws JsonMappingException, JsonProcessingException {
	
		
		 List<Video> listVideosYoutube = new ArrayList<>();
		 listVideosYoutube = this.videoRepository.findAll();
		 
			 
		 if(listVideosYoutube.size() == 0)   {
			 			 	        	    
	       return  this.getvideosFromChannels();
			 			       
		 } 
		 
		 else if (listVideosYoutube.size() != 0 && listVideosYoutube.get(0).getCreated_day().getMonthValue() == LocalDate.now().getMonthValue()
				 && listVideosYoutube.get(0).getCreated_day().getDayOfMonth() == LocalDate.now().getDayOfMonth() - 1)   {
			 		
			 System.out.println("Get videos");
	
		   return this.getvideosFromChannels();						
		 } 
		 
		 else if (listVideosYoutube.size() != 0 && listVideosYoutube.get(0).getCreated_day().getMonthValue() != LocalDate.now().getMonthValue()) {
			 
			 System.out.println("Not same month");
			 
		   return this.getvideosFromChannels();	
		 }
		 
		 else  {
			 
			 System.out.println("Not 1 day");
			 
		   return listVideosYoutube;
		 }	 		 
	}
		 
	
	
	
	@Transactional 
	public  List<Video>  getvideosFromChannels() throws JsonMappingException, JsonProcessingException {
		
		 this.listVideos.clear();
			
		 String urlYoutubeJapan = this.urlJapan + this.playlistIdJapan + "&key=" + this.apikey;
		 
		 String urlYoutubeTitan = this.urlTitan + this.apikey +  "&channelId=" + this.channelsIdTitan + "&q=OSG" + "&type=video";
		 
		 String urlYoutubeSubi = this.urlSubi + this.playlistIdSubi + "&key=" + this.apikey;
		 
	 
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
	     
	         	 
	    	 Video video = new Video();
	    	
	    	 video.setTitle(listVideoYoutubeJapan.get(0).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeJapan.get(0).getSnippet().getDescription().substring(0, listVideoYoutubeJapan.get(0).getSnippet().getDescription().length()-1));
	    	 video.setVideoId(listVideoYoutubeJapan.get(0).getSnippet().getResourceId().getVideoId());
	    	 video.setCreated_day(LocalDate.now());
	    	 
	    	 this.listVideos.add(video);
	     
	     		 
	   
		 ResponseEntity<String> videosTitan = restTemplate.exchange(
	                urlYoutubeTitan, HttpMethod.GET, entity , String.class); 
			   
	     JSONObject jsonObjectTitan  = new JSONObject(videosTitan.getBody()); 
	     
	     JSONArray jsonArrayTitan = new JSONArray(jsonObjectTitan.get("items").toString());
	     
	     objectMapper = new ObjectMapper();
	     
	     List<YoutubeSubi> listVideoYoutubeTitan = Arrays.asList(objectMapper.readValue(jsonArrayTitan.toString(), YoutubeSubi[].class));
	     	   
	    	 
	    	 video = new Video();
	    	
	    	 video.setTitle(listVideoYoutubeTitan.get(0).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeTitan.get(0).getSnippet().getDescription().substring(0, listVideoYoutubeTitan.get(0).getSnippet().getDescription().length()-1));
	    	 video.setVideoId(listVideoYoutubeTitan.get(0).getId().getVideoId());
	    	 video.setCreated_day(LocalDate.now());
	    	 
	    	 this.listVideos.add(video);
	    	   
	     	     
	     ResponseEntity<String> videosSubi = restTemplate.exchange(
	    		 urlYoutubeSubi, HttpMethod.GET, entity , String.class); 
			   
	     JSONObject jsonObjectSubi  = new JSONObject(videosSubi.getBody()); 
	     
	     JSONArray jsonArraySubi = new JSONArray(jsonObjectSubi.get("items").toString());
	     
	     objectMapper = new ObjectMapper();
						
 	    List<Youtube> listVideoYoutubeSubi = Arrays.asList(objectMapper.readValue(jsonArraySubi.toString(), Youtube[].class));
	     	         	    	 
	    	 video = new Video();
	    		    	 
	    	 video.setTitle(listVideoYoutubeSubi.get(0).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeSubi.get(0).getSnippet().getDescription().substring(0, listVideoYoutubeJapan.get(0).getSnippet().getDescription().length()-1));
	    	 video.setVideoId(listVideoYoutubeSubi.get(0).getSnippet().getResourceId().getVideoId());
	    	 video.setCreated_day(LocalDate.now());
	    	 
	    	 this.listVideos.add(video);
	    	 
	    	       
	           System.out.println(this.listVideos);
	           
	           
	           this.videoRepository.deleteAll();
	    
	           this.videoRepository.saveAll(this.listVideos); 
	           
	           return this.listVideos;
					
	    }
	
	
	
	@Transactional
	public List<Brands> getBrands() {
		
		return this.brandsRepository.findAll();
	}
 	
	
	
}
