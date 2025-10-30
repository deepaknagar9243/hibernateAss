package com.assignment5.Employee_Payroll;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
 private int id;
	@Column(unique = true)
 private int EmployeeCode;
	@Column(nullable = false)
 private String name;
	
	@Column(nullable = false)
 private String Department;
 private double salary;
 private String status;
 private LocalDate joiningDate;
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public int getEmployeeCode() {
	return EmployeeCode;
 }
 public void setEmployeeCode(int employeeCode) {
	EmployeeCode = employeeCode;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public String getDepartment() {
	return Department;
 }
 public void setDepartment(String department) {
	Department = department;
 }
 public double getSalary() {
	return salary;
 }
 public void setSalary(double salary) {
	this.salary = salary;
 }
 public String getStatus() {
	return status;
 }
 public void setStatus(String status) {
	this.status = status;
 }
 public LocalDate getJoiningDate() {
	return joiningDate;
 }
 public void setJoiningDate(LocalDate joiningDate) {
	this.joiningDate = joiningDate;
 }
 public Employee() {
	super();
	// TODO Auto-generated constructor stub
 }
 public Employee(int id, int employeeCode, String name, String department, double salary, String status,
		LocalDate joiningDate) {
	super();
	this.id = id;
	EmployeeCode = employeeCode;
	this.name = name;
	Department = department;
	this.salary = salary;
	this.status = status;
	this.joiningDate = joiningDate;
 }
 @Override
 public String toString() {
	return "Employee [id=" + id + ", EmployeeCode=" + EmployeeCode + ", name=" + name + ", Department=" + Department
			+ ", salary=" + salary + ", status=" + status + ", joiningDate=" + joiningDate + "]";
 }
 
 
 
}
