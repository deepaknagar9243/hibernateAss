package com.infobeans.One_to_Many;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Library {

	@Id
	private int libraryID;
	private String libraryName;
	private String libraryLocation;
	
@OneToMany(mappedBy = "library", cascade = CascadeType.ALL )
	private List <Book> books ; 


public int getLibraryID() {
	return libraryID;
}
public void setLibraryID(int libraryID) {
	this.libraryID = libraryID;
}
public String getLibraryName() {
	return libraryName;
}
public void setLibraryName(String libraryName) {
	this.libraryName = libraryName;
}
public String getLibraryLocation() {
	return libraryLocation;
}
public void setLibraryLocation(String libraryLocation) {
	this.libraryLocation = libraryLocation;
}
public List<Book> getBooks() {
	return books;
}
public void setBooks(List<Book> books) {
	this.books = books;
}
public Library() {
	super();
	// TODO Auto-generated constructor stub
}
public Library(int libraryID, String libraryName, String libraryLocation, List<Book> books) {
	super();
	this.libraryID = libraryID;
	this.libraryName = libraryName;
	this.libraryLocation = libraryLocation;
	this.books = books;
}
@Override
public String toString() {
	return "Library [libraryID=" + libraryID + ", libraryName=" + libraryName + ", libraryLocation=" + libraryLocation
			+ ", books=" + books + "]";
}

}
