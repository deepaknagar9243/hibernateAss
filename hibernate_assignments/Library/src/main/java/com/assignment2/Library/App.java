package com.assignment2.Library;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;



/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory factory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
		Scanner sc = new Scanner(System.in);
		while (true) {

			System.out.println("Crud operations");
			System.out.println("1. Insert a new Boook:");
			System.out.println("2. Fetch Book by ID");
			System.out.println("3. Update Quantity or price of a book");
			System.out.println("4. Delete Book by ID");
			System.out.println("5. Exit");
			System.out.println("Enter your choice:");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:

				System.out.println("Enter Book id:");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Book Name:");
				String title = sc.nextLine();

				System.out.println("Enter Book Author:");
				String author = sc.nextLine();

				System.out.println("Enter Book genre:");
				String genre = sc.nextLine();

				System.out.println("Enter Book Price:");
				double price = Double.parseDouble(sc.nextLine());

				System.out.println("Enter Book Published Year:");
				int publishedYear = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Book Quantity:");
				int quantity = Integer.parseInt(sc.nextLine());


				Book b = new Book (id, title, author, genre, price, publishedYear, quantity);

				Session session = factory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(b);

				System.out.println("Book detail inserted");
				tx.commit();
				session.close();
				break;

			case 2:
				System.out.println("Enter Book Id for view product detail :");
				int id1 = Integer.parseInt(sc.nextLine());
				Session session1 = factory.openSession();
				Book b1 = session1.get(Book.class, id1);
				if (b1 != null) {
					System.out.println(b1);
				}

				else {
					System.out.println("Not Found...");
				}
				session1.close();

				break;

			case 3:
				System.out.println("Enter Book Id for Update Book Detail :");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Quantity:");
				int quantity2 = Integer.parseInt(sc.nextLine());
				System.out.println("Enter Product Price:");
				double price2 = Double.parseDouble(sc.nextLine());

				Session session2 = factory.openSession();
				Transaction tx2 = session2.beginTransaction();
				Book b3 = session2.get(Book.class, id2);

				if (b3 != null) {
				    b3.setQuantity(quantity2);
				    b3.setPrice(price2);
				    session2.merge(b3);
				}


				else {
					System.out.println("Not Found this id.. ");
				}

				tx2.commit();
				session2.close();
				break;

			case 4:
				System.out.println("Enter product Id for delete product :");
				int id3 = Integer.parseInt(sc.nextLine());

				Session session3 = factory.openSession();
				Transaction tx3 = session3.beginTransaction();
				Book b4 = session3.get(Book.class, id3);
				if (b4 != null) {
					session3.remove(b4);
					System.out.println("Deleted..");
				}

				else {
					System.out.println("Not Found..");
				}
				tx3.commit();
				session3.close();
				break;
			case 5:
				System.out.println("Exiting program...");

				factory.close();
				return;

			default:
				System.out.println("Invalid choice! Please try again.");

			}
		}
	}
}