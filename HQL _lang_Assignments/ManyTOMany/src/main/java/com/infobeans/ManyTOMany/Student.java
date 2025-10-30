package com.infobeans.ManyTOMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Student {
    @Id
    private Integer studentId;
    private String name;
    private String course;
    private Double gpa;

    @ManyToOne(cascade = jakarta.persistence.CascadeType.ALL)
   
    private University university;

	public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public Double getGpa() {
		return gpa;
	}

	public void setGpa(Double gpa) {
		this.gpa = gpa;
	}

	public University getUniversity() {
		return university;
	}

	public void setUniversity(University university) {
		this.university = university;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(Integer studentId, String name, String course, Double gpa, University university) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.course = course;
		this.gpa = gpa;
		this.university = university;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", course=" + course + ", gpa=" + gpa
				+ ", university=" + university + "]";
	}

}
