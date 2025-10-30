package com.infobeans.oneToOne;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Biography {
@Id
	private int id;

	private String bioText;
	private String awards;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBioText() {
		return bioText;
	}
	public void setBioText(String bioText) {
		this.bioText = bioText;
	}
	public String getAwards() {
		return awards;
	}
	public void setAwards(String awards) {
		this.awards = awards;
	}
	public Biography() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Biography(int id, String bioText, String awards) {
		super();
		this.id = id;
		this.bioText = bioText;
		this.awards = awards;
	}
	@Override
	public String toString() {
		return "Biography [id=" + id + ", bioText=" + bioText + ", awards=" + awards + "]";
	}

	
}
