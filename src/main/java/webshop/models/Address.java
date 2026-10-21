package webshop.models;

import java.util.ArrayList;

public class Address {

	 private String zipCode;
     private String city;
     private String country;
     private String country_id;
     private ArrayList<String> street;
	
     
     public Address() {
		
	 }


	 public Address(String zipCode, String city, String country, String country_id, ArrayList<String> street) {
		
		this.zipCode = zipCode;
		this.city = city;
		this.country = country;
		this.country_id = country_id;
		this.street = street;
	 }


	 public String getZipCode() {
		 return zipCode;
	 }


	 public void setZipCode(String zipCode) {
		 this.zipCode = zipCode;
	 }


	 public String getCity() {
		 return city;
	 }


	 public void setCity(String city) {
		 this.city = city;
	 }


	 public String getCountry() {
		 return country;
	 }


	 public void setCountry(String country) {
		 this.country = country;
	 }


	 public String getCountry_id() {
		 return country_id;
	 }


	 public void setCountry_id(String country_id) {
		 this.country_id = country_id;
	 }


	 public ArrayList<String> getStreet() {
		 return street;
	 }


	 public void setStreet(ArrayList<String> street) {
		 this.street = street;
	 }
     
     
       
}
