package com.assignment5.Employee_Payroll;

import java.time.LocalDate;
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

		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Crud operations");
			System.out.println("1. nsert a new Employee:");
			System.out.println("2. Fetch Employee by ID");
			System.out.println("3. Update Employee Salary by ID");
			System.out.println("4. Deactivate Employee by ID");
			System.out.println("5. Delete Employee by ID:");
			System.out.println("6. Exit");
			System.out.println("Enter your choice:");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:

				System.out.println("Enter Employee id:");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Employee Code in number:");
				int EmployeeCode = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Employee Name:");
				String name = sc.nextLine();

				System.out.println("Enter Employee Department:");
				String department = sc.nextLine();

				System.out.println("Enter Employee Salary:");
				double salary = Double.parseDouble(sc.nextLine());

				System.out.println("Enter Employee Status:");
				String status = sc.nextLine();

				System.out.println("Enter Employee joiningDate");
				String dateInput = sc.nextLine();

				LocalDate joiningDate = LocalDate.parse(dateInput);

				Employee e = new Employee(id, EmployeeCode, name, department, salary, status, joiningDate);

				Session session = factory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(e);

				System.out.println("Employee detail inserted");
				tx.commit();
				session.close();
				break;
			case 2:
				System.out.println("Enter Employee Id for view Employee detail :");
				int id1 = Integer.parseInt(sc.nextLine());
				Session session1 = factory.openSession();
				Employee e2 = session1.get(Employee.class, id1);
				if (e2 != null) {
					System.out.println(e2);
				}

				else {
					System.out.println("Not Fount...");
				}
				session1.close();

				break;

			case 3:
				System.out.println("Enter Employee Id for Update Salary :");
				int id2 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Salary:");
				int salary2 = Integer.parseInt(sc.nextLine());

				Session session2 = factory.openSession();
				Transaction tx2 = session2.beginTransaction();
				Employee e3 = session2.get(Employee.class, id2);

				if (e3 != null) {
					e3.setSalary(salary2);
					session2.merge(e3);
				}

				else {
					System.out.println("Not Found this id.. ");
				}

				tx2.commit();
				session2.close();
				break;

			case 4:
				System.out.println("Enter Employee Id for Status Update :");
				int id3 = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Statuts (Active or Deactive):");
				String nstatus = sc.nextLine();

				Session session3 = factory.openSession();
				Transaction tx3 = session3.beginTransaction();
				Employee e4 = session3.get(Employee.class, id3);

				if (e4 != null) {
					e4.setStatus(nstatus);
					session3.merge(e4);
				}

				else {
					System.out.println("Not Found this id.. ");
				}

				tx3.commit();
				session3.close();
				break;

			case 5:
				System.out.println("Enter Employee Id for delete Employee :");
				int id4 = Integer.parseInt(sc.nextLine());

				Session session4 = factory.openSession();
				Transaction tx4 = session4.beginTransaction();
				Employee p4 = session4.get(Employee.class, id4);
				if (p4 != null) {
					session4.remove(p4);
					System.out.println("Deleted..");
				}

				else {
					System.out.println("Not Found..");
				}
				tx4.commit();
				session4.close();
				break;

			case 6:
				System.out.println("Exiting program...");

				factory.close();
				return;

			default:
				System.out.println("Invalid choice! Please try again.");

			}
		}
	}
}
