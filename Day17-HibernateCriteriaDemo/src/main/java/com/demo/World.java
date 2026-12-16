package com.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="world")
public class World {
	
	@Id
	@Column(name="city")
	String city;
	
	@Column(name="pincode")
	int pincode;
	
	@Column(name="country_code")
	String country_code;
	
	public World() {
		// TODO Auto-generated constructor stub
	}

	public World(String city, int pincode, String country_code) {
		super();
		this.city = city;
		this.pincode = pincode;
		this.country_code = country_code;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getCountry_code() {
		return country_code;
	}

	public void setCountry_code(String country_code) {
		this.country_code = country_code;
	}

	@Override
	public String toString() {
		return "World [city=" + city + ", pincode=" + pincode + ", country_code=" + country_code + "]";
	}
	
	

}
