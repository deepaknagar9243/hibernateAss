package com.infobeans.EployeeandParkingSpot;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity

public class Employee {
	@Id
	private	int id2;
		private String name;
		private String department;
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "parking_Id")
		private Parking_spot parking_spot;
		public int getId2() {
			return id2;
		}
		public void setId2(int id2) {
			this.id2 = id2;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public Parking_spot getParking_spot() {
			return parking_spot;
		}
		public void setParking_spot(Parking_spot parking_spot) {
			this.parking_spot = parking_spot;
		}
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Employee(int id2, String name, String department, Parking_spot parking_spot) {
			super();
			this.id2 = id2;
			this.name = name;
			this.department = department;
			this.parking_spot = parking_spot;
		}
		@Override
		public String toString() {
			return "Employee [id2=" + id2 + ", name=" + name + ", department=" + department + ", parking_spot="
					+ parking_spot + "]";
		}
		
		
}
