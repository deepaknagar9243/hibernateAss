
package com.infobeans.LibraryAppByOneToOne;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import jakarta.persistence.Query;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        while(true) {
        	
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

            switch(ch) {
                case 1: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Library ID: ");
                    int lid = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Library Name: ");
                    String lname = sc.nextLine();
                    System.out.print("Enter Location: ");
                    String loc = sc.nextLine();

                    Library lib = new Library(lid, lname, loc, new ArrayList<>());

                    System.out.print("How many books to add? ");
                    int n = Integer.parseInt(sc.nextLine());
                    for(int i=0; i<n; i++) {
                        System.out.print("Book ID: "); int bid = Integer.parseInt(sc.nextLine());
                        System.out.print("Title: "); String title = sc.nextLine();
                        System.out.print("Author: "); String author = sc.nextLine();
                        System.out.print("Price: "); double price = Double.parseDouble(sc.nextLine());
                        Book b = new Book(bid, title, author, price, lib);
                        lib.getBooks().add(b);
                    }

                    session.persist(lib); 
                    tx.commit();
                    session.close();
                    break;
                }

                case 2: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Library ID to add book: ");
                    int lid = Integer.parseInt(sc.nextLine());
                    Library lib = session.get(Library.class, lid);
                    if(lib != null) {
                        System.out.print("Book ID: "); int bid = Integer.parseInt(sc.nextLine());
                        System.out.print("Title: "); String title = sc.nextLine();
                        System.out.print("Author: "); String author = sc.nextLine();
                        System.out.print("Price: "); double price = Double.parseDouble(sc.nextLine());
                        Book b = new Book(bid, title, author, price, lib);
                        lib.getBooks().add(b);
                        session.merge(lib);
                        System.out.println("Book added.");
                    } else {
                        System.out.println("Library not found.");
                    }

                    tx.commit();
                    session.close();
                    break;
                }

                case 3: { 
                    Session session = sessionFactory.openSession();
                    String hql = "from Library";
                    Query q = session.createQuery(hql, Library.class);
                    List<Library> list = q.getResultList();
                    for(Library lib : list) {
                        System.out.println("Library: " + lib.getLibraryName() + " | Location: " + lib.getLocation());
                        List<Book> books = lib.getBooks();
                        if(books != null && !books.isEmpty()) {
                            for(Book b : books) {
                                System.out.println(" Book: " + b.getTitle() + " | Author: " + b.getAuthor() + " | Price: " + b.getPrice());
                            }
                        } else {
                            System.out.println("  No books");
                        }
                        
                    }
                    session.close();
                    break;
                }

                case 4: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Book ID to update price: ");
                    int bid = Integer.parseInt(sc.nextLine());
                    Book b = session.get(Book.class, bid);
                    if(b != null) {
                        System.out.println("Current Price: " + b.getPrice());
                        System.out.print("Enter new price: ");
                        b.setPrice(Double.parseDouble(sc.nextLine()));
                        session.update(b);
                        tx.commit();
                        System.out.println("Price updated.");
                    } else {
                        System.out.println("Book not found.");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 5: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Library ID to update: ");
                    int lid = Integer.parseInt(sc.nextLine());
                    Library lib = session.get(Library.class, lid);
                    if(lib != null) {
                        System.out.print("Enter new name: ");
                        lib.setLibraryName(sc.nextLine());
                        session.update(lib);
                        tx.commit();
                        System.out.println("Library updated.");
                    } else {
                        System.out.println("Library not found.");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 6: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Book ID to delete: ");
                    int bid = Integer.parseInt(sc.nextLine());
                    Book b = session.get(Book.class, bid);
                    if(b != null) {
                        Library lib = b.getLibrary();
                        if(lib != null) lib.getBooks().remove(b);
                        session.remove(b);
                        tx.commit();
                        System.out.println("Book deleted.");
                    } else {
                        System.out.println("Book not found.");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 7: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Library ID to delete: ");
                    int lid = Integer.parseInt(sc.nextLine());
                    Library lib = session.get(Library.class, lid);
                    if(lib != null) {
                        session.remove(lib); 
                        tx.commit();
                        System.out.println("Library deleted.");
                    } else {
                        System.out.println("Library not found.");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 8: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Library name: ");
                    String lname = sc.nextLine();
                    String hql = "select b from Book b where b.library.libraryName = :lname";
                    Query q = session.createQuery(hql, Book.class);
                    q.setParameter("lname", lname);
                    List<Book> books = q.getResultList();
                    for(Book b : books) {
                        System.out.println("Book: " + b.getTitle() + " | Author: " + b.getAuthor() + " | Price: " + b.getPrice());
                    }
                    session.close();
                    break;
                }

                case 9: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Book title: ");
                    String title = sc.nextLine();
                    String hql = "select b.library from Book b where b.title = :title";
                    Query q = session.createQuery(hql, Library.class);
                    q.setParameter("title", title);
                    List<Library> res = q.getResultList();
                    if(res.isEmpty()) System.out.println("Not found.");
                    else for(Library l : res) System.out.println("Library: " + l.getLibraryName() + " | Location: " + l.getLocation());
                    session.close();
                    break;
                }

                case 10: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter price threshold: ");
                    double x = Double.parseDouble(sc.nextLine());
                    String hql = "from Book b where b.price > :p";
                    Query q = session.createQuery(hql, Book.class);
                    q.setParameter("p", x);
                    List<Book> books = q.getResultList();
                    for(Book b : books) System.out.println(b.getTitle() + " | Price: " + b.getPrice());
                    session.close();
                    break;
                }

                case 11: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter N: ");
                    int N = Integer.parseInt(sc.nextLine());
                    String hql = "select l from Library l where size(l.books) > :n";
                    Query q = session.createQuery(hql, Library.class);
                    q.setParameter("n", N);
                    List<Library> libs = q.getResultList();
                    for(Library l : libs) {
                        System.out.println("Library: " + l.getLibraryName() + " | Books count: " + l.getBooks().size());
                    }
                    session.close();
                    break;
                }

                case 12: {
                    sessionFactory.close();
                    sc.close();
                    System.out.println("Exiting...");
                    System.exit(0);
                }

                default:
                    System.out.println("Invalid choice! Try again.");
            } 
        } 
    } }
