package com.infobeans.JPA_Ass2;

/**
 * Hello world!
 *
 */

import java.util.List;

import jakarta.persistence.Query;

import java.util.Scanner;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
        	public static void main( String[] args )
            {
                System.out.println( "Hello World!" );
                
      
                Scanner sc = new Scanner(System.in);
                EntityManagerFactory factory = Persistence.createEntityManagerFactory("Myjpa2");

                while(true) {
                    System.out.println("======= Employee Management System =======");
                    System.out.println("1. Insert a new Employee");
                    System.out.println("2. Display all Employees");
                    System.out.println("3. Find Employee by ID");
                    System.out.println("4. Search Employees by Department name (partial match)");
                    System.out.println("5. Update Employee Salary by ID");
                    System.out.println("6. Delete Employee by ID");
                    System.out.println("7. Find all Employees with Salary greater than a given amount");
                    System.out.println("8. Count Employees in a Department");
                    System.out.println("9. Find Employee with highest salary");
                    System.out.println("10. Find Employee with lowest salary");
                    System.out.println("11. Display Employees who joined after a given year");
                    System.out.println("12. Display Employees ordered by Salary (descending)");
                    System.out.println("13. Find average salary of Employees in each Department");
                    System.out.println("14. Find total salary expense of the company");
                    System.out.println("15. Increase salary by 10% for all Employees in a Department");
                    System.out.println("16. Delete all Employees with salary less than a given value");
                    System.out.println("17. Find Employees whose names start with a particular letter");
                    System.out.println("18. Find distinct Departments");
                    System.out.println("19. Display Employees grouped by Department with count");
                    System.out.println("20. Find Employees who joined in earliest year");
                    System.out.println("0. Exit");
                    System.out.print("Enter your choice: ");

                    int choice = Integer.parseInt(sc.nextLine());
                    EntityManager em = factory.createEntityManager();

                    switch(choice) {
                        case 1: {
                            em.getTransaction().begin();
                            System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
                            System.out.print("Name: "); String name = sc.nextLine();
                            System.out.print("Department: "); String dept = sc.nextLine();
                            System.out.print("Designation: "); String desig = sc.nextLine();
                            System.out.print("Salary: "); double sal = Double.parseDouble(sc.nextLine());
                            System.out.print("Joining Year: "); int year = Integer.parseInt(sc.nextLine());
                            Employee e = new Employee(id, name, dept, desig, sal, year);
                            em.persist(e);
                            em.getTransaction().commit();
                            em.close();
                            break;
                        }
                        case 2: {
                            String q = "FROM Employee";
                            Query query = em.createQuery(q);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getDepartment()+" | "+e.getSalary());
                            em.close();
                            break;
                        }
                        case 3: {
                            System.out.print("Enter Employee ID: "); int id = Integer.parseInt(sc.nextLine());
                            Employee e = em.find(Employee.class, id);
                            if(e!=null) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getDepartment()+" | "+e.getSalary());
                            else System.out.println("Employee not found");
                            em.close();
                            break;
                        }
                        case 4: {
                            System.out.print("Enter Department name (partial match): "); String dept = sc.nextLine();
                            String q = "FROM Employee e WHERE e.department LIKE :d";
                            Query query = em.createQuery(q);
                            query.setParameter("d", "%"+dept+"%");
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getDepartment());
                            em.close();
                            break;
                        }
                        case 5: {
                            em.getTransaction().begin();
                            System.out.print("Enter Employee ID to update salary: "); int id = Integer.parseInt(sc.nextLine());
                            Employee e = em.find(Employee.class, id);
                            if(e!=null) {
                                System.out.print("Enter new salary: "); double sal = Double.parseDouble(sc.nextLine());
                                e.setSalary(sal);
                                em.getTransaction().commit();
                                System.out.println("Salary updated");
                            } else {
                                System.out.println("Employee not found"); em.getTransaction().rollback();
                            }
                            em.close();
                            break;
                        }
                        case 6: {
                            em.getTransaction().begin();
                            System.out.print("Enter Employee ID to delete: "); int id = Integer.parseInt(sc.nextLine());
                            Employee e = em.find(Employee.class, id);
                            if(e!=null) { em.remove(e); em.getTransaction().commit(); System.out.println("Employee deleted"); }
                            else { System.out.println("Employee not found"); em.getTransaction().rollback(); }
                            em.close();
                            break;
                        }
                        case 7: {
                            System.out.print("Enter minimum salary: "); double minSal = Double.parseDouble(sc.nextLine());
                            String q = "FROM Employee e WHERE e.salary > :s";
                            Query query = em.createQuery(q); query.setParameter("s", minSal);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getSalary());
                            em.close();
                            break;
                        }
                        case 8: {
                            System.out.print("Enter Department name: "); String dept = sc.nextLine();
                            String q = "SELECT COUNT(e) FROM Employee e WHERE e.department = :d";
                            Query query = em.createQuery(q); query.setParameter("d", dept);
                            Long count = (Long) query.getSingleResult();
                            System.out.println("Total Employees in "+dept+": "+count);
                            em.close();
                            break;
                        }
                        case 9: {
                            String q = "FROM Employee e WHERE e.salary = (SELECT MAX(e2.salary) FROM Employee e2)";
                            Query query = em.createQuery(q);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getSalary());
                            em.close();
                            break;
                        }
                        case 10: {
                            String q = "FROM Employee e WHERE e.salary = (SELECT MIN(e2.salary) FROM Employee e2)";
                            Query query = em.createQuery(q);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getSalary());
                            em.close();
                            break;
                        }
                        case 11: {
                            System.out.print("Enter joining year: "); int year = Integer.parseInt(sc.nextLine());
                            String q = "FROM Employee e WHERE e.joiningYear > :y";
                            Query query = em.createQuery(q); query.setParameter("y", year);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getJoiningYear());
                            em.close();
                            break;
                        }
                        case 12: {
                            String q = "FROM Employee e ORDER BY e.salary DESC";
                            Query query = em.createQuery(q);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getSalary());
                            em.close();
                            break;
                        }
                        case 13: {
                            String q = "SELECT e.department, AVG(e.salary) FROM Employee e GROUP BY e.department";
                            Query query = em.createQuery(q);
                            List<Object[]> list = query.getResultList();
                            for(Object[] row : list) System.out.println("Department: "+row[0]+" | Avg Salary: "+row[1]);
                            em.close();
                            break;
                        }
                        case 14: {
                            String q = "SELECT SUM(e.salary) FROM Employee e";
                            Query query = em.createQuery(q);
                            Double total = (Double) query.getSingleResult();
                            System.out.println("Total salary expense: "+total);
                            em.close();
                            break;
                        }
                        case 15: {
                            em.getTransaction().begin();
                            System.out.print("Enter Department name: "); String dept = sc.nextLine();
                            String q = "FROM Employee e WHERE e.department = :d";
                            Query query = em.createQuery(q); query.setParameter("d", dept);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) e.setSalary(e.getSalary()*1.1);
                            em.getTransaction().commit();
                            em.close();
                            break;
                        }
                        case 16: {
                            em.getTransaction().begin();
                            System.out.print("Enter salary threshold: "); double val = Double.parseDouble(sc.nextLine());
                            String q = "FROM Employee e WHERE e.salary < :s";
                            Query query = em.createQuery(q); query.setParameter("s", val);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) em.remove(e);
                            em.getTransaction().commit();
                            em.close();
                            break;
                        }
                        case 17: {
                            System.out.print("Enter starting letter: "); String ch = sc.nextLine();
                            String q = "FROM Employee e WHERE e.name LIKE :c";
                            Query query = em.createQuery(q); query.setParameter("c", ch+"%");
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName());
                            em.close();
                            break;
                        }
                        case 18: {
                            String q = "SELECT DISTINCT e.department FROM Employee e";
                            Query query = em.createQuery(q);
                            List<String> list = query.getResultList();
                            for(String d : list) System.out.println(d);
                            em.close();
                            break;
                        }
                        case 19: {
                            String q = "SELECT e.department, COUNT(e) FROM Employee e GROUP BY e.department";
                            Query query = em.createQuery(q);
                            List<Object[]> list = query.getResultList();
                            for(Object[] row : list) System.out.println("Department: "+row[0]+" | Count: "+row[1]);
                            em.close();
                            break;
                        }
                        case 20: {
                            String q = "FROM Employee e WHERE e.joiningYear = (SELECT MIN(e2.joiningYear) FROM Employee e2)";
                            Query query = em.createQuery(q);
                            List<Employee> list = query.getResultList();
                            for(Employee e : list) System.out.println(e.getId()+" | "+e.getName()+" | "+e.getJoiningYear());
                            em.close();
                            break;
                        }
                        case 0: {
                            factory.close(); sc.close();
                            System.out.println("Exiting..."); System.exit(0);
                        }
                    }
                }
            }
        }
