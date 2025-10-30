package com.infobeans.ManyTOMany;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import jakarta.persistence.Query;

public class App {
    public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();        
        while (true) {
            System.out.println(" University Management ");
            System.out.println("1. Add University with Students");
            System.out.println("2. Add Student to Existing University");
            System.out.println("3. View All Universities with Students");
            System.out.println("4. Update Student GPA");
            System.out.println("5. Update University Name");
            System.out.println("6. Delete Student");
            System.out.println("7. Delete University");
            System.out.println("8. Find Students by University Name (HQL)");
            System.out.println("9. Find University by Student Name (HQL)");
            System.out.println("10. List Students with GPA > X (HQL)");
            System.out.println("11. List Universities with more than N students (HQL)");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("University ID: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    System.out.print("University Name: ");
                    String uname = sc.nextLine();
                    System.out.print("Location: ");
                    String loc = sc.nextLine();

                    University u = new University();
                    u.setUnivId(uid);
                    u.setUnivName(uname);
                    u.setLocation(loc);

                    System.out.print("How many students to add? ");
                    int n = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.print("Student ID: "); int sid = Integer.parseInt(sc.nextLine());
                        System.out.print("Student Name: "); String sname = sc.nextLine();
                        System.out.print("Course: "); String course = sc.nextLine();
                        System.out.print("GPA: "); Double gpa = Double.parseDouble(sc.nextLine());

                        Student s = new Student();
                        s.setStudentId(sid);
                        s.setName(sname);
                        s.setCourse(course);
                        s.setGpa(gpa);
                        s.setUniversity(u); 

                        u.getStudents().add(s); 
                    }

                    session.persist(u); 
                    tx.commit();
                    session.close();
                    System.out.println("University added with students!");
                    break;
                }

            
                case 2: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter University ID: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    University u = session.get(University.class, uid);

                    if (u != null) {
                        System.out.print("Student ID: "); int sid = Integer.parseInt(sc.nextLine());
                        System.out.print("Student Name: "); String sname = sc.nextLine();
                        System.out.print("Course: "); String course = sc.nextLine();
                        System.out.print("GPA: "); Double gpa = Double.parseDouble(sc.nextLine());

                        Student s = new Student();
                        s.setStudentId(sid);
                        s.setName(sname);
                        s.setCourse(course);
                        s.setGpa(gpa);
                        s.setUniversity(u);

                        u.getStudents().add(s);
                        session.merge(u); 
                        System.out.println("Student added to university!");
                    } else {
                        System.out.println("University not found!");
                    }

                    tx.commit();
                    session.close();
                    break;
                }

                case 3: {
                    Session session = sessionFactory.openSession();
                    String hql = "from University";
                    Query q = session.createQuery(hql, University.class);
                    List<University> list = q.getResultList();
                    for (University u : list) {
                        System.out.println("University: " + u.getUnivName() + "| Location: " + u.getLocation());
                        List<Student> studs = u.getStudents();
                        if (studs != null && !studs.isEmpty()) {
                            for (Student s : studs) {
                                System.out.println("  Student: " + s.getName() + "| Course: " + s.getCourse() + " | GPA: " + s.getGpa());
                            }
                        } else {
                            System.out.println(" No students");
                        }
                    }
                    session.close();
                    break;
                }

                case 4: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Student ID: ");
                    int sid = Integer.parseInt(sc.nextLine());
                    Student s = session.get(Student.class, sid);
                    if (s != null) {
                        System.out.println("Current GPA: " + s.getGpa());
                        System.out.print("New GPA: ");
                        double g = Double.parseDouble(sc.nextLine());
                        s.setGpa(g);
                        session.update(s);
                        tx.commit();
                        System.out.println("GPA updated!");
                    } else {
                        System.out.println("Student not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 5: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter University ID: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    University u = session.get(University.class, uid);
                    if (u != null) {
                        System.out.print("New Name: ");
                        u.setUnivName(sc.nextLine());
                        session.update(u);
                        tx.commit();
                        System.out.println("University name updated!");
                    } else {
                        System.out.println("University not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 6: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter Student ID: ");
                    int sid = Integer.parseInt(sc.nextLine());
                    Student s = session.get(Student.class, sid);
                    if (s != null) {
                        University u = s.getUniversity();
                        if (u != null) u.getStudents().remove(s);
                        session.remove(s);
                        tx.commit();
                        System.out.println("Student deleted!");
                    } else {
                        System.out.println("Student not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 7: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();
                    System.out.print("Enter University ID: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    University u = session.get(University.class, uid);
                    if (u != null) {
                        session.remove(u); // cascade -> deletes students
                        tx.commit();
                        System.out.println("University deleted!");
                    } else {
                        System.out.println("University not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 8: {
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter University Name: ");
                    String uname = sc.nextLine();
                    String hql = "select s from Student s where s.university.univName = :uname";
                    Query q = session.createQuery(hql, Student.class);
                    q.setParameter("uname", uname);
                    List<Student> studs = q.getResultList();
                    for (Student s : studs) {
                        System.out.println("Student: " + s.getName() + " | GPA: " + s.getGpa());
                    }
                    session.close();
                    break;
                }

                case 9: {
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    String hql = "select s.university from Student s where s.name = :sname";
                    Query q = session.createQuery(hql, University.class);
                    q.setParameter("sname", sname);
                    List<University> res = q.getResultList();
                    if (res.isEmpty()) System.out.println("Not found.");
                    else for (University u : res)
                        System.out.println("University: " + u.getUnivName() + " | Location: " + u.getLocation());
                    session.close();
                    break;
                }

                case 10: {
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter GPA threshold: ");
                    double x = Double.parseDouble(sc.nextLine());
                    String hql = "from Student s where s.gpa > :g";
                    Query q = session.createQuery(hql, Student.class);
                    q.setParameter("g", x);
                    List<Student> studs = q.getResultList();
                    for (Student s : studs)
                        System.out.println("Student: " + s.getName() + " | GPA: " + s.getGpa());
                    session.close();
                    break;
                }
}
        }}
}