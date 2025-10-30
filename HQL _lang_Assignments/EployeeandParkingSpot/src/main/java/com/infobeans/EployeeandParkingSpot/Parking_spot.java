package com.infobeans.EployeeandParkingSpot;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Parking_spot {
	@Id
private	int id;
	private int spotNumber;
	private String location;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getSpotNumber() {
		return spotNumber;
	}
	public void setSpotNumber(int spotNumber) {
		this.spotNumber = spotNumber;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Parking_spot() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Parking_spot(int id, int spotNumber, String location) {
		super();
		this.id = id;
		this.spotNumber = spotNumber;
		this.location = location;
	}
	@Override
	public String toString() {
		return "Parking_spot [id=" + id + ", spotNumber=" + spotNumber + ", location=" + location + "]";
	}
	
}
