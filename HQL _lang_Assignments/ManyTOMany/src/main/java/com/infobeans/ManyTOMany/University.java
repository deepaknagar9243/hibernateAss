package com.infobeans.ManyTOMany;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity

public class University {
    @Id
    private int univId;

    private String univName;
    private String location;

@OneToMany(mappedBy = "university", cascade = jakarta.persistence.CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

public int getUnivId() {
	return univId;
}

public void setUnivId(int univId) {
	this.univId = univId;
}

public String getUnivName() {
	return univName;
}

public void setUnivName(String univName) {
	this.univName = univName;
}

public String getLocation() {
	return location;
}

public void setLocation(String location) {
	this.location = location;
}

public List<Student> getStudents() {
	return students;
}

public void setStudents(List<Student> students) {
	this.students = students;
}

public University(int univId, String univName, String location, List<Student> students) {
	super();
	this.univId = univId;
	this.univName = univName;
	this.location = location;
	this.students = students;
}

public University() {
	super();
	// TODO Auto-generated constructor stub
}

@Override
public String toString() {
	return "University [univId=" + univId + ", univName=" + univName + ", location=" + location + "]";
}


}