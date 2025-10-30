package com.infobeans.One_to_One_Bidirectional;

import java.time.LocalDate;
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
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println("Citizen  Passport Menu");
			System.out.println("1. Add Citizen with Passport");
			System.out.println("2. View All Citizens");
			System.out.println("3. Update Citizen Age");
			System.out.println("4. Update Passport Issue Date");
			System.out.println("5. Delete Citizen (Cascade)");
			System.out.println("6. Delete Passport (Keep Citizen)");
			System.out.println("7. Find Citizen by Passport Number (HQL)");
			System.out.println("8. Find Passport by Citizen Name (HQL)");
			System.out.println("9. List Citizens Older than 25 (HQL)");
			System.out.println("10. List Passports Issued After 2020 (HQL)");
			System.out.println("0. Exit");
			System.out.println("Enter your choice");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Citizen ID: ");
				int cid = Integer.parseInt(sc.nextLine());
				System.out.print("Enter Citizen Name: ");
				String name = sc.nextLine();
				System.out.print("Enter Citizen Age: ");
				int age = Integer.parseInt(sc.nextLine());

				System.out.print("Enter Passport Number: ");
				String passportNumber = sc.nextLine();
				System.out.print("Enter Issue Date (YYYY-MM-DD): ");
				LocalDate issueDate = LocalDate.parse(sc.nextLine());

				Citizen citizen = new Citizen();
				citizen.setCid(cid);
				citizen.setName(name);
				citizen.setAge(age);

				Passport passport = new Passport(passportNumber, issueDate, citizen);
				citizen.setPassport(passport);
				session.persist(passport);
				tx.commit();
				session.close();
				System.out.println(" Citizen with Passport Added.");
				break;
			}

			case 2: {
				Session session = sessionfactory.openSession();

				String q = "FROM Citizen";
				Query<Citizen> query = session.createQuery(q, Citizen.class);
				List<Citizen> list = query.getResultList();

				for (Citizen cit : list) {
					System.out.print("ID: " + cit.getCid() + " | Name: " + cit.getName() + " | Age: " + cit.getAge());

					if (cit.getPassport() != null) {
						System.out.println(" | PassportNumber: " + cit.getPassport().getPassportNumber()
								+ " | IssueDate: " + cit.getPassport().getIssueDate());
					} else {
						System.out.println(" | Passport: NOT FOUND");
					}
				}

				session.close();
				break;
			}
			case 3: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Citizen ID to Update Age: ");
				int cid = Integer.parseInt(sc.nextLine());
				Citizen citizen = session.get(Citizen.class, cid);

				if (citizen != null) {
					System.out.print("Enter New Age: ");
					int newAge = Integer.parseInt(sc.nextLine());
					citizen.setAge(newAge);
					tx.commit();
					System.out.println(" Citizen age updated.");
				} else {
					System.out.println(" Citizen not found!");
					tx.rollback();
				}

				session.close();
				break;
			}
			case 4: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Passport Number to Update Date: ");
				String pno = sc.nextLine();
				Passport passport = session.get(Passport.class, pno);

				if (passport != null) {
					System.out.print("Enter New Issue Date (YYYY-MM-DD): ");
					LocalDate newDate = LocalDate.parse(sc.nextLine());
					passport.setIssueDate(newDate);
					tx.commit();
					System.out.println(" Passport issue date updated.");
				} else {
					System.out.println(" Passport not found!");
					tx.rollback();
				}

				session.close();
				break;
			}
			case 5: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Citizen ID to Delete: ");
				int cid = Integer.parseInt(sc.nextLine());
				Citizen citizen = session.get(Citizen.class, cid);

				if (citizen != null) {
					session.remove(citizen);
					tx.commit();
					System.out.println(" Citizen & linked Passport deleted.");
				} else {
					System.out.println(" Citizen not found!");
					tx.rollback();
				}

				session.close();
				break;
			}
			case 6: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Passport Number to Delete: ");
				String pno = sc.nextLine();
				Passport passport = session.get(Passport.class, pno);

				if (passport != null) {
					Citizen citizen = passport.getCitizen();
					if (citizen != null) {
						citizen.setPassport(null);
					}
					session.remove(passport);
					tx.commit();
					System.out.println(" Passport deleted (Citizen kept).");
				} else {
					System.out.println(" Passport not found!");
					tx.rollback();
				}

				session.close();
				break;
			}
			case 7: {
				Session session = sessionfactory.openSession();
				System.out.print("Enter Passport Number: ");
				String pno = sc.nextLine();

				String hql = "FROM Citizen c WHERE c.passport.passportNumber = :pno";
				Query<Citizen> query = session.createQuery(hql, Citizen.class);
				query.setParameter("pno", pno);

				Citizen citizen = query.uniqueResult();
				if (citizen != null) {
					System.out.println("Citizen: " + citizen.getName() + " | Age: " + citizen.getAge());
				} else {
					System.out.println(" No citizen found for this passport.");
				}
				session.close();
				break;
			}

			case 8: {
				Session session = sessionfactory.openSession();
				System.out.print("Enter Citizen Name: ");
				String nm = sc.nextLine();

				String hql = "FROM Passport p WHERE p.citizen.name = :nm";
				Query<Passport> query = session.createQuery(hql, Passport.class);
				query.setParameter("nm", nm);

				List<Passport> list = query.getResultList();
				if (list.isEmpty()) {
					System.out.println("❌ No passport found for this citizen.");
				} else {
					for (Passport p : list) {
						System.out.println("Passport: " + p.getPassportNumber() + " | IssueDate: " + p.getIssueDate());
					}
				}
				session.close();
				break;
			}

			case 9: {
				Session session = sessionfactory.openSession();
				String hql = "FROM Citizen  WHERE age > 25";
				Query<Citizen> query = session.createQuery(hql, Citizen.class);
				List<Citizen> list = query.getResultList();

				if (list.isEmpty()) {
					System.out.println("No citizens older than 25.");
				} else {
					list.forEach(c -> System.out.println(c.getName() + " | Age: " + c.getAge()));
				}
				session.close();
				break;
			}

			case 10: {
			    Session session = sessionfactory.openSession();

			    System.out.print("Enter date (YYYY-MM-DD): ");
			    String inputDate = sc.nextLine();

			  
			        LocalDate date = LocalDate.parse(inputDate);

			       
			        String hql = "FROM Passport p WHERE p.issueDate > :date";
			        Query<Passport> query = session.createQuery(hql, Passport.class);
			        query.setParameter("date", date);

			        List<Passport> list = query.getResultList();

			        if (list.isEmpty()) {
			            System.out.println("No passports issued after " + date);
			        } else {
			            for (Passport p : list) {
			                System.out.println("Passport No: " + p.getPassportNumber() +
			                        " | Issue Date: " + p.getIssueDate());
			            }
			        }
			     

			    session.close();
			    break;
			}
			case 0:
				sessionfactory.close();
				sc.close();
				System.out.println("Exiting...");
				System.exit(0);
				break;

			default:
				System.out.println("  Invalid Choice. Try again!");

			}

		}
	}
}
