package com.infobeans.One_to_Many;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Book {
	@Id
	private int bookId;
	private String tilte;
	private String author;
	private double price;
	@ManyToOne(cascade = CascadeType.ALL)
	private Library library;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTilte() {
		return tilte;
	}

	public void setTilte(String tilte) {
		this.tilte = tilte;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Library getLibrary() {
		return library;
	}

	public void setLibrary(Library library) {
		this.library = library;
	}

	public Book(int bookId, String tilte, String author, double price, Library library) {
		super();
		this.bookId = bookId;
		this.tilte = tilte;
		this.author = author;
		this.price = price;
		this.library = library;
	}

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", tilte=" + tilte + ", author=" + author + ", price=" + price + ", library="
				+ library + "]";
	}

}
