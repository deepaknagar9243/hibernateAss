package com.infobeans.EployeeandParkingSpot;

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

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
				.configure("com/infobeans/EployeeandParkingSpot/hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println("1. Insert Employee With Parking Spot..");
			System.out.println("2. Retrieve Employee With Parking Spot.");
			System.out.println("3.Update employee information or parking spot details (e.g., spot number).\r\n" + " ");
			System.out.println("4. Delete an employee with Parking_Spot  ");
			System.out.println("5. Exit ");

			System.out.print("\nEnter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter EmployeeId:");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Employee Name");
				String name = sc.nextLine();

				System.out.println("Enter Department Email:");
				String department = sc.nextLine();

				System.out.println("Enter Parking Spot Id:");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Parking Spot Number:");
				int spotNumber = Integer.parseInt(sc.nextLine());
				System.out.println("Enter Parking Spot Location:");

				String location = sc.nextLine();
				Parking_spot parking_spot = new Parking_spot(id, spotNumber, location);

				Employee obj = new Employee(id2, name, department, parking_spot);
				session.persist(obj);
				System.out.println("Employee Added with Parking_spot");
				tx.commit();
				session.close();
				break;

			}

			case 2: {
				Session session = sessionfactory.openSession();
				System.out.println("Enter EmployeeId for display Employee  Name and Parking Spot:");
				int id2 = Integer.parseInt(sc.nextLine());
				Employee obj = session.get(Employee.class, id2);
				System.out.println("Name" + " :" + obj.getName() + "|" + "Parking Spot" + " :" + obj.getParking_spot());
				session.close();
				break;
			}
			case 3:

			{

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for Update Authore Information and Spot Number:");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Employee New Name");
				String name = sc.nextLine();

				System.out.println("Enter Department New  Email:");
				String department = sc.nextLine();

				System.out.println("Enter Parking  new Spot_Number:");
				int spotNumber = Integer.parseInt(sc.nextLine());
				System.out.println("Enter Parking Spot new  Location:");

				String location = sc.nextLine();

				// Parking_spot parking = session.get(Parking_spot.class, id2);
				Employee obj = session.get(Employee.class, id2);

				if (obj != null) {
					obj.setName(name);
					obj.setDepartment(department);
					obj.getParking_spot().setLocation(location);
					obj.getParking_spot().setSpotNumber(spotNumber);

					session.merge(obj);
					// session.merge(parking);
					System.out.println("Update Successfully...");
				}

				else {
					System.out.println("Not Found..");
				}

				tx.commit();
				session.close();
				break;

			}

			case 4: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter AuthorId for Delete Authore:");
				int id2 = Integer.parseInt(sc.nextLine());

				Employee obj = session.get(Employee.class, id2);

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

			case 5: {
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
