package com.infobeans.One_to_One_Bidirectional;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Citizen {

    @Id
private int cid;
    private String name;
    private int age;

    @OneToOne( cascade = CascadeType.ALL)
    private Passport passport;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Passport getPassport() {
		return passport;
	}

	public void setPassport(Passport passport) {
		this.passport = passport;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public Citizen() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Citizen(int cid, String name, int age, Passport passport) {
		super();
		this.cid = cid;
		this.name = name;
		this.age = age;
		this.passport = passport;
	}

	@Override
	public String toString() {
		return "Citizen [cid=" + cid + ", name=" + name + ", age=" + age + ", passport=" + passport + "]";
	}

	
    
}