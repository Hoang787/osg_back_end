package webshop.models;

public class Coordinate {
	
	private String accuracy;
	
	private String lat;
	
	private String lng;

	
	
	public Coordinate() {
		
	}



	public Coordinate(String accuracy, String lat, String lng) {
		
		this.accuracy = accuracy;
		this.lat = lat;
		this.lng = lng;
	}



	public String getAccuracy() {
		return accuracy;
	}




	public void setAccuracy(String accuracy) {
		this.accuracy = accuracy;
	}




	public String getLat() {
		return lat;
	}




	public void setLat(String lat) {
		this.lat = lat;
	}




	public String getLng() {
		return lng;
	}




	public void setLng(String lng) {
		this.lng = lng;
	}


	
}
