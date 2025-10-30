package com.assignment1.Product;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.mysql.cj.Query;

/**
 * Hello world!
 * 
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory factory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Crud operations");
			System.out.println("1. Insert a new Product:");
			System.out.println("2. Fetch Product by ID");
			System.out.println("3. Update Product Quantity");
			System.out.println("4. Delete Product by ID");
			
			System.out.println("5. Exit");
			System.out.println("Enter your choice:");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:

				System.out.println("Enter product id:");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Product Name:");
				String name = sc.nextLine();

				System.out.println("Enter Product Category:");
				String category = sc.nextLine();

				System.out.println("Enter Product Price:");
				double price = Double.parseDouble(sc.nextLine());

				System.out.println("Enter Product Quantity:");
				int quantity = Integer.parseInt(sc.nextLine());

				Product1 p1 = new Product1(id, name, category, price, quantity);

				Session session = factory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(p1);

				System.out.println("product detail inserted");
				tx.commit();
				session.close();
				break;

			case 2:
				System.out.println("Enter product Id for view product detail :");
				int id1 = Integer.parseInt(sc.nextLine());
				Session session1 = factory.openSession();
				Product1 p2 = session1.get(Product1.class, id1);
				if (p2 != null) {
					System.out.println(p2);
				}

				else {
					System.out.println("Not Fount...");
				}
				session1.close();

				break;
			case 3:
				System.out.println("Enter product Id for Update Product Detail :");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Quantity:");
				int quantity2 = Integer.parseInt(sc.nextLine());

				Session session2 = factory.openSession();
				Transaction tx2 = session2.beginTransaction();
				Product1 p3 = session2.get(Product1.class, id2);

				if (p3 != null) {
					p3.setQuantity(quantity2);
					session2.merge(p3);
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
				Product1 p4 = session3.get(Product1.class, id3);
				if (p4 != null) {
					session3.remove(p4);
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
