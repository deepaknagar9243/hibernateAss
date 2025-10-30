package com.infobeans.One_to_Many;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");

		Scanner sc = new Scanner(System.in);

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println(" Library Management ............");
			System.out.println("1. Add Library with Books");
			System.out.println("2. Add Book to Library");
			System.out.println("3. View All Libraries with Books");
			System.out.println("4. Update Book Price");
			System.out.println("5. Update Library Name");
			System.out.println("6. Delete Book");
			System.out.println("7. Delete Library");
			System.out.println("8. Find Books by Library (HQL)");
			System.out.println("9. Find Library by Book Title (HQL)");
			System.out.println("10. List Books with Price > X (HQL)");
			System.out.println("11. List Libraries with more than N books (HQL)");
			System.out.println("12. Exit");
			System.out.print("Enter your choice: ");
			int ch = Integer.parseInt(sc.nextLine());

			switch (ch) {
			case 1: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Add Library Details.. ");
				System.out.println("Enter Library Id ");
				int libraryId = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Library Name ");
				String libraryName = sc.nextLine();

				System.out.println("Enter Library Location");
				String libraryLocation = sc.nextLine();

				Library l = new Library();
				l.setLibraryID(libraryId);
				l.setLibraryName(libraryName);
				l.setLibraryLocation(libraryLocation);

				List<Book> list = new ArrayList<Book>();

				System.out.print("Enter number of Books: ");
				int n = Integer.parseInt(sc.nextLine());

				for (int i = 1; i <= n; i++) {
					System.out.print("Enter Book id: ");
					int bookId = Integer.parseInt(sc.nextLine());
					System.out.println("Enter Book tilte");
					String tilte = sc.nextLine();

					System.out.println("Enter Book Authore ");
					String author = sc.nextLine();

					System.out.println("Enter Book Price ");
					double price = Double.parseDouble(sc.nextLine());

					Book book = new Book();
					book.setBookId(bookId);
					book.setTilte(tilte);
					book.setAuthor(author);
					book.setPrice(price);
					book.setLibrary(l);
					list.add(book);
				}

				l.setBooks(list);

				System.out.println("Added....");
				session.persist(l);
				tx.commit();
				session.close();
				break;
			}
			case 2: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.println("Enter Library Id");
				int libraryId = Integer.parseInt(sc.nextLine());

				Library library = session.get(Library.class, libraryId);

				// Add book
				List<Book> list = new ArrayList<Book>();

				System.out.print("Enter Book id: ");

				int bookId = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Book tilte");
				String tilte = sc.nextLine();

				System.out.println("Enter Book Authore ");
				String author = sc.nextLine();

				System.out.println("Enter Book Price ");
				double price = Double.parseDouble(sc.nextLine());

				Book book = new Book();

				book.setBookId(bookId);
				book.setTilte(tilte);
				book.setAuthor(author);
				book.setPrice(price);
				book.setLibrary(library);
				list.add(book);
				library.setBooks(list);

				session.persist(library);
				System.out.println("New Added in  +libraryId ");
				tx.commit();
				session.close();
				break;
			}

			case 3: {
				Session session = sessionFactory.openSession();
				System.out.println(" View All Libraries with Books");

				String q = "From Library";

				Query<Library> query = session.createQuery(q, Library.class);

				List<Library> l = query.getResultList();

				for (Library lib : l) {

					System.out
							.println("Library Name :" + lib.getLibraryName() + "|Library :" + lib.getLibraryLocation());

					List<Book> list2 = lib.getBooks();

					for (Book bk : list2) {
						System.out.println("Book Title :" + bk.getTilte() + "|Book Author :" + bk.getAuthor());
					}
				}

				session.close();
				break;
			}

			case 4: {

				System.out.println(" Update Book Price");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.print("Enter Book i:d to update Price ");
				int bookId = Integer.parseInt(sc.nextLine());
				System.out.println("Enter New Price ");
				double price = Double.parseDouble(sc.nextLine());

				Book bk = session.get(Book.class, bookId);

				if (bk != null) {
					bk.setPrice(price);
					session.merge(bk);
					System.out.println("Book Price Updated");
				} else {
					System.out.println("Not Found");
				}
				tx.commit();
				session.close();
				break;
			}

			case 5: {

				System.out.println("5. Update Library Name");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.print("Enter Library id to update Library Name ");
				int libraryId = Integer.parseInt(sc.nextLine());

				System.out.println("Enter new Library Name");
				String libraryName = sc.nextLine();

				Library lib = session.get(Library.class, libraryId);

				if (lib != null) {
					lib.setLibraryName(libraryName);
					session.merge(lib);
					System.out.println("Library Name Updated");
				} else {
					System.out.println("Not Found");
				}

				tx.commit();
				session.close();
				break;
			}

			case 6: {
				System.out.println("Delete Book");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.print("Enter Book id: ");
				int bookId = Integer.parseInt(sc.nextLine());

				Book obj = session.get(Book.class, bookId);
				if (obj != null) {
					session.remove(obj);
					System.out.println("This Book is Deleted Successfully ...");
				}
				tx.commit();
				session.close();
				break;
			}

			case 7: {

				System.out.println("7. Delete Library");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.print("Enter Book id: ");
				int libraryId = Integer.parseInt(sc.nextLine());

				Library obj = session.get(Library.class, libraryId);
				if (obj != null) {
					session.remove(obj);
					System.out.println("This Library is Deleted Successfully ...");
				}

				tx.commit();
				session.close();
				break;
			}

			case 8: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("8. Find Books by Library (HQL)");

				System.out.print("Enter Library id: ");
				int libraryID = Integer.parseInt(sc.nextLine());

				String q = "From Library where libraryID =: libraryID";
				Query<Library> query = session.createQuery(q, Library.class);
				query.setParameter("libraryID", libraryID);
				List<Library> list = query.getResultList();

				for (Library x : list) {

					List<Book> list2 = x.getBooks();
					for (Book b : list2) {
						System.out.println("Title : " + b.getTilte());
						System.out.println("Author: " + b.getAuthor());
					}

				}
				tx.commit();
				session.close();
				break;
			}

			case 9: {
				System.out.println("9. Find Library by Book Title (HQL)");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter Book tilte");
				String tilte = sc.nextLine();

				String q = "select l From  Book b JOIN b.library l where b.tilte =: tilte";
				
				Query<Library> query = session.createQuery(q, Library.class);
				query.setParameter("tilte", tilte);
				List<Library> list = query.getResultList();

				for (Library x : list)
				{
					System.out.println("libraryLocation: " + x.getLibraryLocation());
					System.out.println("libraryName: " + x.getLibraryName());

				}
				tx.commit();
				session.close();
				break;
			}

			case 10: {
				System.out.println("10. List Books with Price > X (HQL)");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter Book Price ");
				double price = Double.parseDouble(sc.nextLine());

				String q = "From Book where price >: price";
				Query<Book> query = session.createQuery(q, Book.class);
				query.setParameter("price", price);
				List<Book> list = query.getResultList();

				for (Book x : list) {
					System.out.println("Book Name: " + x.getTilte());

					System.out.println("Book Author: " + x.getAuthor());

					System.out.println("Book Price: " + x.getPrice());

				}
				tx.commit();
				session.close();
				break;

			}

			case 11: {
			
				System.out.println("List Libraries with more than N books (HQL) ");
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter number of books.. ");
				int n = Integer.parseInt(sc.nextLine());
				
				String q = "select l from Library l JOIN l.books b  GROUP BY l having count(b) >: n ";
				Query<Library> query = session.createQuery(q, Library.class);
				query.setParameter("n", n);
				List<Library> list = query.getResultList();

				for (Library x : list) {
					System.out.println("Library Name: " + x.getLibraryName());

					System.out.println("Library Location: " + x.getLibraryLocation());

				}
				tx.commit();
				session.close();
				break;

			}

			case 12: {

				System.exit(0);
				System.out.println("Exiting...");
			}

			default:

				System.out.println("Invalid Entry.....");
			}
		}
	}
}
