package com.assignment1.Product;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity

public class Product1 {
	@Id
int id;
String name;
String category;
double price;
int quantity;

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
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public Product1(int id, String name, String category, double price, int quantity) {
	super();
	this.id = id;
	this.name = name;
	this.category = category;
	this.price = price;
	this.quantity = quantity;
}


public Product1() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Product1 [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price + ", quantity="
			+ quantity + "]";
}	
	
}
