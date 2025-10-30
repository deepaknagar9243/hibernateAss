package com.infobeans.One_to_Many;

import java.util.*;
import org.hibernate.*;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;



public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml")
                .build();

        SessionFactory sessionFactory = new MetadataSources(registry)
                .buildMetadata()
                .buildSessionFactory();

        while (true) {
            System.out.println(" Department & Employee Menu ");
            System.out.println("1. Add Department with Employees");
            System.out.println("2. Add Employee to Department");
            System.out.println("3. View All Departments and Employees");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Update Department Name");
            System.out.println("6. Delete Employee");
            System.out.println("7. Delete Department");
            System.out.println("8. Find Employees by Department (HQL)");
            System.out.println("9. Find Department by Employee Name (HQL)");
            System.out.println("10. List Employees with Salary > given amount (HQL)");
            System.out.println("11. List Departments with more than N employees (HQL)");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Department ID: ");
                    int deptId = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Department Name: ");
                    String deptName = sc.nextLine();
                    System.out.print("Enter Department Location: ");
                    String location = sc.nextLine();

                    Department dept = new Department();
                    dept.setDeptId(deptId);
                    dept.setDeptName(deptName);
                    dept.setLocation(location);

                    System.out.print("How many employees to add? ");
                    int n = Integer.parseInt(sc.nextLine());
                    List<Employee> employees = new ArrayList<>();

                    for (int i = 0; i < n; i++) {
                        System.out.println("Enter details for Employee " + (i + 1));

                        System.out.print("Enter Employee ID: ");
                        int empId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Employee Name: ");
                        String empName = sc.nextLine();
                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        Employee emp = new Employee();
                        emp.setEmpId(empId);
                        emp.setName(empName);
                        emp.setDesignation(designation);
                        emp.setSalary(salary);
                        emp.setDepartment(dept);

                        employees.add(emp);
                    }

                    dept.setEmployees(employees);
                    session.persist(dept); 
                    tx.commit();
                    session.close();
                    System.out.println(" Department with Employees Added.");
                    break;
                }

                case 2: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Department ID: ");
                    int deptId = Integer.parseInt(sc.nextLine());

                    Department dept = session.get(Department.class, deptId);
                    if (dept != null) {
                        System.out.print("Enter Employee ID: ");
                        int empId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Employee Name: ");
                        String empName = sc.nextLine();
                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        Employee emp = new Employee();
                        emp.setEmpId(empId);
                        emp.setName(empName);
                        emp.setDesignation(designation);
                        emp.setSalary(salary);
                        emp.setDepartment(dept);

                        session.persist(emp);
                        tx.commit();
                        System.out.println(" Employee Added to Department.");
                    } else {
                        System.out.println(" Department Not Found.");
                        tx.rollback();
                    }

                    session.close();
                    break;
                }

                case 3: { 
                    Session session = sessionFactory.openSession();

                    List<Department> list = session.createQuery("FROM Department", Department.class).getResultList();

                    for (Department d : list) {
                        System.out.println("\nDepartment: " + d.getDeptName() + " (" + d.getLocation() + ")");
                        if (d.getEmployees() != null) {
                            for (Employee e : d.getEmployees()) {
                                System.out.println("   -> Employee: " + e.getName() + " | " + e.getDesignation()
                                        + " | Salary: " + e.getSalary());
                            }
                        } else {
                            System.out.println("   No employees yet.");
                        }
                    }

                    session.close();
                    break;
                }

                case 4: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID: ");
                    int empId = Integer.parseInt(sc.nextLine());

                    Employee emp = session.get(Employee.class, empId);
                    if (emp != null) {
                        System.out.print("Enter New Salary: ");
                        double newSalary = Double.parseDouble(sc.nextLine());
                        emp.setSalary(newSalary);
                        tx.commit();
                        System.out.println(" Employee Salary Updated.");
                    } else {
                        System.out.println(" Employee Not Found.");
                        tx.rollback();
                    }

                    session.close();
                    break;
                }

                case 5: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Department ID: ");
                    int deptId = Integer.parseInt(sc.nextLine());

                    Department dept = session.get(Department.class, deptId);
                    if (dept != null) {
                        System.out.print("Enter New Department Name: ");
                        dept.setDeptName(sc.nextLine());
                        tx.commit();
                        System.out.println(" Department Name Updated.");
                    } else {
                        System.out.println(" Department Not Found.");
                        tx.rollback();
                    }

                    session.close();
                    break;
                }

                case 6: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID: ");
                    int empId = Integer.parseInt(sc.nextLine());

                    Employee emp = session.get(Employee.class, empId);
                    if (emp != null) {
                        session.remove(emp);
                        tx.commit();
                        System.out.println(" Employee Deleted.");
                    } else {
                        System.out.println(" Employee Not Found.");
                        tx.rollback();
                    }

                    session.close();
                    break;
                }

                case 7: { 
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Department ID: ");
                    int deptId = Integer.parseInt(sc.nextLine());

                    Department dept = session.get(Department.class, deptId);
                    if (dept != null) {
                        session.remove(dept);
                        tx.commit();
                        System.out.println(" Department and Employees Deleted.");
                    } else {
                        System.out.println(" Department Not Found.");
                        tx.rollback();
                    }

                    session.close();
                    break;
                }

                case 8: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Department Name: ");
                    String deptName = sc.nextLine();

                    List<Employee> emps = session.createQuery(
                            "FROM Employee e WHERE e.department.deptName = :name", Employee.class)
                            .setParameter("name", deptName)
                            .getResultList();

                    if (emps.isEmpty()) {
                        System.out.println("❌ No employees found.");
                    } else {
                        for (Employee e : emps) {
                            System.out.println("Employee: " + e.getName() + " | " + e.getDesignation() + " | Salary: " + e.getSalary());
                        }
                    }

                    session.close();
                    break;
                }

                case 9: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Employee Name: ");
                    String empName = sc.nextLine();

                    Department dept = session.createQuery(
                            "SELECT e.department FROM Employee e WHERE e.name = :name", Department.class)
                            .setParameter("name", empName)
                            .uniqueResult();

                    if (dept != null) {
                        System.out.println("Department: " + dept.getDeptName() + " | Location: " + dept.getLocation());
                    } else {
                        System.out.println("❌ No department found for this employee.");
                    }

                    session.close();
                    break;
                }

                case 10: { 
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Salary Threshold: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    List<Employee> emps = session.createQuery(
                            "FROM Employee e WHERE e.salary > :sal", Employee.class)
                            .setParameter("sal", salary)
                            .getResultList();

                    if (emps.isEmpty()) {
                        System.out.println("❌ No employees found.");
                    } else {
                        for (Employee e : emps) {
                            System.out.println("Employee: " + e.getName() + " | " + e.getDesignation() + " | Salary: " + e.getSalary());
                        }
                    }

                    session.close();
                    break;
                }

                case 11: {
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter N: ");
                    long n = Long.parseLong(sc.nextLine());

                    List<Object[]> results = session.createQuery(
                            "SELECT d.deptName, COUNT(e.empId) FROM Department d JOIN d.employees e " +
                                    "GROUP BY d.deptName HAVING COUNT(e.empId) > :n", Object[].class)
                            .setParameter("n", n)
                            .getResultList();

                    if (results.isEmpty()) {
                        System.out.println("❌ No departments found.");
                    } else {
                        for (Object[] row : results) {
                            System.out.println("Department: " + row[0] + " | Employee Count: " + row[1]);
                        }
                    }

                    session.close();
                    break;
                }

                case 0:
                    System.out.println("Exiting...");
                    sessionFactory.close();
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
