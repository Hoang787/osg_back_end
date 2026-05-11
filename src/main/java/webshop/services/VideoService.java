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

import webshop.models.StockData;
import webshop.models.VideoYoutube;
import webshop.models.Youtube;
import webshop.models.YoutubeSubi;

@Service
public class VideoService {

	
	private RestTemplate restTemplate;
	
	private ArrayList<VideoYoutube> listVideos = new ArrayList<>();
	
	private final String urlJapan = "https://www.googleapis.com/youtube/v3/playlistItems?part=snippet&playlistId=";
	private final String urlSubi = "https://www.googleapis.com/youtube/v3/search?part=snippet&key="; 
	
	private String playlistIdJapan = "UUYc6C0e3m4eeb_SO4duTzsg";
	private String channelsIdSumi = "UCji2dDlApBZQUolXSSKczjA";
	private String apikey = "AIzaSyAX4Qkipb_3TE0lPG80NFrFeNZhppgkdbA";
	
		
	@Autowired
	public VideoService() {
		
		this.restTemplate = new RestTemplate();
	}


	public List<VideoYoutube> getLatestVideos() throws JsonMappingException, JsonProcessingException {
	
		
		 String urlYoutubeJapan = this.urlJapan + this.playlistIdJapan + "&key=" + this.apikey;
		 
		 String urlYoutubeSubi = this.urlSubi + this.apikey +  "&channelId=" + this.channelsIdSumi + "&q=OSG" + "&type=video" + "&maxResults=5";
		 
		 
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
       
		 ResponseEntity<String> videosSubi = restTemplate.exchange(
	                urlYoutubeSubi, HttpMethod.GET, entity , String.class); 
			   
	     JSONObject jsonObjectSubi  = new JSONObject(videosSubi.getBody()); 
	     
	     JSONArray jsonArraySubi = new JSONArray(jsonObjectSubi.get("items").toString());
	     
	     objectMapper = new ObjectMapper();
	     
	     List<YoutubeSubi> listVideoYoutubeSubi = Arrays.asList(objectMapper.readValue(jsonArraySubi.toString(), YoutubeSubi[].class));
	     
	     for(int i = 0; i < 2; i++) {
	    	 
	    	 video = new VideoYoutube();
	    	
	    	 video.setId(listVideoYoutubeSubi.get(i).getIndex());
	    	 video.setTitle(listVideoYoutubeSubi.get(i).getSnippet().getTitle());
	    	 video.setDescription(listVideoYoutubeSubi.get(i).getSnippet().getDescription());
	    	 video.setVideoId(listVideoYoutubeSubi.get(i).getId().getVideoId());
	    	 
	    	 
	    	 this.listVideos.add(video);
	     }
	       
	    System.out.println(this.listVideos);
					
        return this.listVideos;		
	}
	
	
	
}
