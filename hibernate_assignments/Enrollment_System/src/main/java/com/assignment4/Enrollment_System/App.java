package com.assignment4.Enrollment_System;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;



public class App {
    public static void main(String[] args) {
        System.out.println("Student Enrollment System");

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("/com/assignment4/Enrollment_System/hibernate.cfg.xml") 
                .build();
        SessionFactory factory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println(".... CRUD Operations....");
            System.out.println("1. Insert a new Student");
            System.out.println("2. Fetch Student by Roll Number");
            System.out.println("3. Update Student’s Year of Study");
            System.out.println("4. Delete Student by Roll Number");
            System.out.println("5. Display All The Students:");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: {
                    System.out.print("Enter Student RollNumber: ");
                    String rollNumber = sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Student Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Student Year Of Study: ");
                    int yearOfStudy = Integer.parseInt(sc.nextLine());

                    Student s = new Student(rollNumber, name, course, email, yearOfStudy);

                    Session session = factory.openSession();
                    Transaction tx = session.beginTransaction();

                    
                        session.persist(s);
                        tx.commit();
                        System.out.println(" Student inserted successfully!");
                    
                        tx.rollback();
                       
                   
                        session.close();
                    
                    break;
                }

                case 2: {
                    System.out.print("Enter Student RollNumber: ");
                    String rn = sc.nextLine();

                    Session session1 = factory.openSession();
                    
                    Student student = session1.createQuery(
                    		"from Student where rollNumber = :rollNo", Student.class)
                            .setParameter("rn", rn).getSingleResult();
                           

                    if (student != null) {
                        System.out.println(" Found: " + student);
                    } else {
                        System.out.println(" Student not found.");
                    }
                    session1.close();
                    break;
                }

                case 3: {
                    System.out.print("Enter Student RollNumber: ");
                    String rollNo = sc.nextLine();

                    Session session2 = factory.openSession();
                    Transaction tx2 = session2.beginTransaction();

                    Student student = session2.createQuery(
                                    "SELECT * FROM students WHERE rollNumber = :rn", Student.class)
                            .setParameter("rn", rollNo).getSingleResult();

                    if (student != null) {
                        System.out.print("Enter new Year of Study: ");
                        int newYear = Integer.parseInt(sc.nextLine());

                        student.setYearOfStudy(newYear);
                        session2.merge(student);
                        tx2.commit();
                        System.out.println(" Student updated successfully!");
                    } else {
                        System.out.println(" Student not found.");
                        tx2.rollback();
                    }
                    session2.close();
                    break;
                }

                case 4: {
                    System.out.print("Enter Student RollNumber: ");
                    String rollDel = sc.nextLine();

                    Session session3 = factory.openSession();
                    Transaction tx3 = session3.beginTransaction();

                    Student student = session3.createNativeQuery(
                                    "SELECT * FROM students WHERE rollNumber = :rn", Student.class)
                            .setParameter("rn", rollDel)
                            .uniqueResult();

                    if (student != null) {
                        session3.remove(student);
                        tx3.commit();
                        System.out.println(" Student deleted successfully!");
                    } else {
                        System.out.println(" Student not found.");
                        tx3.rollback();
                    }
                    session3.close();
                    break;
                }

                
                case 5:
                Session session4 = factory.openSession();
                Transaction tx4 = session4.beginTransaction();

                String q = "from Student"; // HQL query (entity name, table nahi)

                List<Student> students = session4.createQuery(q, Student.class).getResultList();

                for (Student s : students) {
                    System.out.println(s);
                }

                tx4.commit();
                session4.close();
                break;
    				
                case 6: {
                    System.out.println("Exiting program...");
                    factory.close();
                    sc.close();
                    return;
                }

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
