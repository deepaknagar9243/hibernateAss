package com.infobeans.JPA_19;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	private int id;
	private String name;

	private String email;
	private String course;
	private double marks;
	private LocalDate enrollmentYear;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	public LocalDate getEnrollmentYear() {
		return enrollmentYear;
	}
	public void setEnrollmentYear(LocalDate enrollmentYear) {
		this.enrollmentYear = enrollmentYear;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id, String name, String email, String course, double marks, LocalDate enrollmentYear) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
		this.marks = marks;
		this.enrollmentYear = enrollmentYear;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", marks=" + marks
				+ ", enrollmentYear=" + enrollmentYear + "]";
	}

}
