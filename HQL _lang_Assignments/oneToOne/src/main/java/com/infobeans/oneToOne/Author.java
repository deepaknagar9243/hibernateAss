package com.infobeans.oneToOne;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
@Entity
public class Author {
@Id
	private int id2;
	private String name;

	private String email;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "Biography_di")
	private Biography biography;
	public int getId() {
		return id2;
	}
	public void setId(int id2) {
		this.id2 = id2;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Biography getBiography() {
		return biography;
	}
	public void setBiography(Biography biography) {
		this.biography = biography;
	}
	public Author() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Author(int id2, String name, String email, Biography biography) {
		super();
		this.id2 = id2;
		this.name = name;
		this.email = email;
		this.biography = biography;
	}
	@Override
	public String toString() {
		return "Author [id2=" + id2 + ", name=" + name + ", email=" + email + ", biography=" + biography + "]";
	}

}
