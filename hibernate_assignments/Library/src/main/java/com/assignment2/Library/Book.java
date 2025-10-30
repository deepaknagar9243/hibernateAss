package com.assignment2.Library;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Book {
	@Id
int id;
String title;
String author;
String genre;
double price;
int publishedYear;
int quantity;

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getAuthor() {
	return author;
}
public void setAuthor(String author) {
	this.author = author;
}
public String getGenre() {
	return genre;
}
public void setGenre(String genre) {
	this.genre = genre;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public int getPublishedYear() {
	return publishedYear;
}
public void setPublishedYear(int publishedYear) {
	this.publishedYear = publishedYear;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public Book(int id, String title, String author, String genre, double price, int publishedYear, int quantity) {
	super();
	this.id = id;
	this.title = title;
	this.author = author;
	this.genre = genre;
	this.price = price;
	this.publishedYear = publishedYear;
	this.quantity = quantity;
}
public Book() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Book [id=" + id + ", title=" + title + ", author=" + author + ", genre=" + genre + ", price=" + price
			+ ", publishedYear=" + publishedYear + ", quantity=" + quantity + "]";
}

}
