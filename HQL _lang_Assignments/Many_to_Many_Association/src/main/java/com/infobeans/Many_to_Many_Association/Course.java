package com.infobeans.Many_to_Many_Association;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Course {
@Id
private int cid;
private String cname;
@ManyToMany(mappedBy = "courses", cascade = CascadeType.ALL)

private Set <Student> students ;

public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}
public String getCname() {
	return cname;
}
public void setCname(String cname) {
	this.cname = cname;
}
public Set<Student> getStudents() {
	return students;
}
public void setStudents(Set<Student> students) {
	this.students = students;
}
public Course(int cid, String cname, Set<Student> students) {
	super();
	this.cid = cid;
	this.cname = cname;
	this.students = students;
}
public Course() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Course [cid=" + cid + ", cname=" + cname + ", students=" + students + "]";
}

}
