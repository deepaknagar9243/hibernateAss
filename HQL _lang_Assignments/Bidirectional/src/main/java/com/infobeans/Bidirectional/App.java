package com.infobeans.Bidirectional;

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
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        Scanner sc = new Scanner(System.in);
		

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
				.configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println("1. Add Employee with Address.");
			System.out.println("2. View All Employees");
			System.out.println("3. Update Employee Department");
			System.out.println("4. Delete Employee  ");
			System.out.println("5. Find Employee by City (HQL)");
			System.out.println("6. Find Address by Employee Name (HQL)");
			System.out.println("7. Exit");

			System.out.print("\nEnter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter EmployeeId:");
				int empId = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Employee Name");
				String name = sc.nextLine();

				System.out.println("Enter Employee Department :");
				String dep = sc.nextLine();

				System.out.println("Enter  Address Id:");
				
				int id = Integer.parseInt(sc.nextLine());

				
				System.out.println("Enter Employee Address :");
				String eaddress = sc.nextLine();
				
				Address address  = new Address();
				address.setId(id);
				address.seteaddress(eaddress);

			Employee obj = new Employee (empId, name, dep, address);
				session.persist(obj);
				System.out.println("Employee Added with Address");
				tx.commit();
				session.close();
				break;

			}
			case 2: {
			    Session session = sessionfactory.openSession();

			   
			    String q = "FROM Employee";

			   
			    Query <Employee> query = session.createQuery(q, Employee.class);

			 
			    List<Employee> list = query.getResultList();

			  
			    for (Employee emp : list) {
			        System.out.println("ID: " + emp.getEmpId() + "|" 
			                          + ", Name: " + emp.getName() + "|" +
			                           ", department: " + emp.getDep() + "|"
			                           +emp.getAddress().geteaddress());
			    }

			    session.close();
			    break;
			}

			
			case 3:{
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter EmployeeId for Update Employee Department");
				int empId = Integer.parseInt(sc.nextLine());

				System.out.println("Enter New Department");
				
				String dep = sc.nextLine();
				
				Employee obj = session.get(Employee.class, empId);

				if (obj != null) {
					obj.setDep(dep);
				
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

                System.out.print("Enter Address ID to delete Employee: ");
                int id = Integer.parseInt(sc.nextLine());

               Address add = session.get(Address.class,  id);
                if (add != null) {
                    session.remove(add);
                    System.out.println("Employee deleted successfully.");
                } else {
                    System.out.println("Employee not found.");
                }

                tx.commit();
                session.close();
                break;
            }

			case 5:{
			Session session = sessionfactory.openSession();

			System.out.println("Enter Employee Address :");
			String ead = sc.nextLine(); 
			
		    String q = "FROM Address where eaddress = :ead";

		   
		    Query <Address> query = session.createQuery(q, Address.class);

		    query.setParameter("ead", ead);
		    
		    List<Address> list = query.getResultList();
if(list.isEmpty()) {
	
	System.out.println("NOT FOUND..");
}
else {
		    for (Address obj : list) {
		        System.out.println("ID: " + obj.getEmployee().getEmpId() + "|" 
		                          + ", Name: " +  obj.getEmployee().getName()+ "|" +
		                           ", department: " + obj.getEmployee().getDep()+ "|"
		                           +obj.geteaddress());
		    }
}


		    session.close();
		    break;
		}

		
			
			case 6:{
				Session session = sessionfactory.openSession();
				System.out.println("Enter Employee Name");
				String nm = sc.nextLine();
				   
				String q = "FROM Employee  WHERE name = :nm";
			   
			    Query <Employee> query = session.createQuery(q, Employee.class);

			    query.setParameter("nm", nm);
			    List<Employee> list = query.getResultList();
			    
			  if(list.isEmpty()) {
			  System.out.println("NOT FOUND");
			  }
			  else{
				  for (Employee emp : list) {
			  
			        System.out.println("ID: " + emp.getEmpId() + "|" 
			                          + ", Name: " + emp.getName() + "|" +
			                           ", department: " + emp.getDep() + "|"
			                           +emp.getAddress().geteaddress());
			    }
			  }
			    session.close();
			    break;
			}

			 case 7: {
                 System.out.println("Exiting...");
                 sessionfactory.close();
                 sc.close();
                 System.exit(0);
             }

             default:
                 System.out.println("Invalid choice! Try again.");
			
			
			}
			
			
			
			
}
}
}