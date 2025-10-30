package com.infobeans.Bidirectional;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Address {
	@Id
	
	private int id;
	private String eaddress;
	@OneToOne(mappedBy = "address", cascade = CascadeType.ALL)
	private Employee employee;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String geteaddress() {
		return eaddress;
	}
	public void seteaddress(String eaddress) {
		this.eaddress = eaddress;
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Address(int id, String eaddress, Employee employee) {
		super();
		this.id = id;
		this.eaddress = eaddress;
		this.employee = employee;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", eaddress=" + eaddress + ", employee=" + employee + "]";
	}
	
	
}
