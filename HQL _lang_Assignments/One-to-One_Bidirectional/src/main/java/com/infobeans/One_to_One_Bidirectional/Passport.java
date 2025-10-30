package com.infobeans.One_to_One_Bidirectional;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Passport {

    @Id
    private String passportNumber;

    private LocalDate issueDate;

    @OneToOne(mappedBy = "passport", cascade = CascadeType.ALL)
   
    private Citizen citizen;

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public Citizen getCitizen() {
		return citizen;
	}

	public void setCitizen(Citizen citizen) {
		this.citizen = citizen;
	}

	public Passport() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Passport(String passportNumber, LocalDate issueDate, Citizen citizen) {
		super();
		this.passportNumber = passportNumber;
		this.issueDate = issueDate;
		this.citizen = citizen;
	}

	@Override
	public String toString() {
		return "Passport [passportNumber=" + passportNumber + ", issueDate=" + issueDate + ", citizen=" + citizen + "]";
	}
    
}