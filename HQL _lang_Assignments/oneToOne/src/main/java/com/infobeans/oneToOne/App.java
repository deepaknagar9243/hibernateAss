package com.infobeans.oneToOne;

import java.util.List;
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

		Scanner sc = new Scanner(System.in);
		System.out.println("Hibernate Student Course Registration System");

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println("1. Insert Author With Biography..");
			System.out.println("2. Retrieve author details along with the associated biography");
			System.out.println("3. Ability to list all authors and their biographies. ");
			System.out.println("4. update Athour Email and Name ");
			System.out.println("5. Update  bioText of biography:  ");

			System.out.println("6. Update  Award of biography: ");

			System.out.println("7. Delete an author from the system.");

			System.out.println("8. Exit ");

			System.out.print("\nEnter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId:");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Author Name");
				String name = sc.nextLine();
				System.out.println("Enter Author Email:");
				String email = sc.nextLine();

				System.out.println("Enter BiogrphyId:");
				int id = Integer.parseInt(sc.nextLine());
				System.out.println("Enter  of  Bio Text Biogrphy:");
				String bioText = sc.nextLine();

				System.out.println("Enter Award  ");
				String awards = sc.nextLine();

				Biography biography = new Biography(id, bioText, awards);

				Author obj = new Author(id2, name, email, biography);

				session.persist(obj);

				tx.commit();
				session.close();
				break;
			}

			case 2: {
				Session session = sessionfactory.openSession();
				System.out.println("Enter AuthorId for display Author Details:");
				int id2 = Integer.parseInt(sc.nextLine());
				Author obj = session.get(Author.class, id2);
				System.out.println(
						"Name" + " :" + obj.getName() + "|" + "Biography" + " :" + obj.getBiography().getBioText());
				session.close();
				break;
			}
			
			
		
			case 3: {
			    Session session = sessionfactory.openSession();
			    System.out.println("Listing All Authors & Their Biographies:");

			   
			    String hql = "FROM Author";
			    List<Author> authors = session.createQuery(hql, Author.class).getResultList();

			    if (authors.isEmpty()) {
			        System.out.println("No authors found!");
			    } else {
			        for (Author a : authors) {
			            System.out.println("----------------------------------");
			            System.out.println("Author ID   : " + a.getId());
			            System.out.println("Author Name : " + a.getName());
			            System.out.println("Author Email: " + a.getEmail());
			            System.out.println("Biography   : " + a.getBiography().getBioText());
			            System.out.println("Awards      : " + a.getBiography().getAwards());
			        }
			    }

			    session.close();
			    break;
			}
			

			case 4: {

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for Update Authore Name and Email:");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Author Name");
				String name = sc.nextLine();

				System.out.println("Enter New Author Email:");
				String email = sc.nextLine();

				Author obj = session.get(Author.class, id2);

				if (obj != null) {
					obj.setName(name);
					obj.setEmail(email);

					session.merge(obj);
					System.out.println("Update Successfully...");
				}

				else {
					System.out.println("Not Found..");
				}

				tx.commit();
				session.close();
				break;

			}

			case 5: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for update BioText :");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New BioText:");
				String name = sc.nextLine();

				Biography obj = session.get(Biography.class, id);

				if (obj != null) {
					obj.setBioText(name);
					session.merge(obj);
					System.out.println("Update Successfully...");
				} else {
					System.out.println("Not Found..");
				}

				tx.commit();
				session.close();
				break;

			}

			case 6: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for update BioText :");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New BioText:");
				String name = sc.nextLine();

				Biography obj = session.get(Biography.class, id);

				if (obj != null) {
					obj.setAwards(name);
					session.merge(obj);
					System.out.println("Update Successfully...");
				} else {
					System.out.println("Not Found..");
				}

				tx.commit();
				session.close();
				break;

			}
			
			case 7:
			{
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for Delete Authore:");
				int id2 = Integer.parseInt(sc.nextLine());
				
						Author obj = session.get(Author.class, id2);

				if (obj != null) {
					
					session.remove(obj);
					System.out.println("Delete Successfully...");
				}

				else {
					System.out.println("Not Found..");
				}

					
						
				tx.commit();
				session.close();
				break;
	
			}
			
			case 8:
			{
				System.out.println("Exiting .....");
				  System.exit(0);
			}

			default: {

				sessionfactory.close();
				System.out.println("Invalid....");
			}
			}

		}
	}
}
