package com.infobeans.Project1;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Hibernate Student Course Registration System");

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

        while (true) {
            System.out.println("\n1. Insert Student");
            System.out.println("2. Fetch all students and display them");
            System.out.println("3. Fetch students enrolled in \"Java\" course");
            System.out.println("4. Fetch students whose feesPaid > 10000");
            System.out.println("5. Update course of a student by ID");
            System.out.println("6. Update status of students whose feesPaid < 5000 to \"DROPPED\"");
            System.out.println("7. Sort students by feesPaid in descending order");
            System.out.println("8. Count total students");
            System.out.println("9. Delete a student by ID");
            System.out.println("10. Bulk delete students with status = \"DROPPED\"");
            System.out.println("11. Fetch students whose names start with 'A'");
            System.out.println("12. Fetch students whose age is between 20 and 30");
            System.out.println("13. Fetch students enrolled in \"Java\" or \"Python\"");
            System.out.println("14. Find the student with highest feesPaid");
            System.out.println("15. Calculate average feesPaid per course");
            System.out.println("16. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: {
                    Session session = sessionfactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Student Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Student Status: ");
                    String status = sc.nextLine();

                    System.out.print("Enter Student Fees Paid: ");
                    double feesPaid = Double.parseDouble(sc.nextLine());

                    Student student = new Student(name, email, age, course, status, feesPaid);
                    session.persist(student);

                    tx.commit();
                    session.close();
                    break;
                }

                case 2: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student";
                    Query<Student> query = session.createQuery(hql, Student.class);
                    List<Student> list = query.getResultList();

                    if (!list.isEmpty()) {
                        list.forEach(System.out::println);
                    } else {
                        System.out.println("No students found.");
                    }

                    session.close();
                    break;
                }

                case 3: {
                    Session session = sessionfactory.openSession();

                    System.out.print("Enter Course (e.g., Java): ");
                    String course = sc.nextLine();

                    String hql = "from Student where course = :course";
                    Query<Student> query = session.createQuery(hql, Student.class);
                    query.setParameter("course", course);

                    List<Student> list = query.getResultList();
                    if (!list.isEmpty()) {
                        list.forEach(System.out::println);
                    } else {
                        System.out.println("No students found in the " + course + " course.");
                    }

                    session.close();
                    break;
                }

                case 4: {
                    Session session = sessionfactory.openSession();

                    System.out.print("Enter minimum feesPaid: ");
                    double feesPaid = Double.parseDouble(sc.nextLine());

                    String hql = "from Student where feesPaid > :feesPaid";
                    Query<Student> query = session.createQuery(hql, Student.class);
                    query.setParameter("feesPaid", feesPaid);

                    List<Student> list = query.getResultList();
                    if (!list.isEmpty()) {
                        list.forEach(System.out::println);
                    } else {
                        System.out.println("No students found with feesPaid > " + feesPaid);
                    }

                    session.close();
                    break;
                }

                case 5: {
                    Session session = sessionfactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Student ID to update course: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter new course: ");
                    String newCourse = sc.nextLine();

                    Student student = session.get(Student.class, (long) id);
                    if (student != null) {
                        student.setCourse(newCourse);
                        tx.commit();
                        System.out.println("Student course updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }

                    session.close();
                    break;
                }

                case 6: {
                    Session session = sessionfactory.openSession();
                    Transaction tx = session.beginTransaction();

                    String hql = "update Student set status = 'DROPPED' where feesPaid < 5000";
                    Query query = (Query) session.createMutationQuery(hql);

                    int updated = query.executeUpdate();
                    System.out.println(updated + " students updated to DROPPED.");

                    tx.commit();
                    session.close();
                    break;
                }

                case 7: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student order by feesPaid desc";
                    Query<Student> query = session.createQuery(hql, Student.class);

                    List<Student> list = query.getResultList();
                    list.forEach(System.out::println);

                    session.close();
                    break;
                }

                case 8: {
                    Session session = sessionfactory.openSession();

                    String hql = "select count(*) from Student";
                    Query<Long> query = session.createQuery(hql, Long.class);

                    Long count = query.uniqueResult();
                    System.out.println("Total number of students: " + count);

                    session.close();
                    break;
                }

                case 9: {
                    Session session = sessionfactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Student ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine());

                    Student student = session.get(Student.class, (long) id);
                    if (student != null) {
                        session.remove(student);
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }

                    tx.commit();
                    session.close();
                    break;
                }

                case 10: {
                    Session session = sessionfactory.openSession();
                    Transaction tx = session.beginTransaction();

                    String hql = "delete from Student where status = 'DROPPED'";
                    Query query = (Query)session.createMutationQuery(hql);

                    int deleted = query.executeUpdate();
                    System.out.println(deleted + " students deleted with status DROPPED.");

                    tx.commit();
                    session.close();
                    break;
                }

                case 11: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student where name like :prefix";
                    Query<Student> query = session.createQuery(hql, Student.class);
                    query.setParameter("prefix", "A%");

                    List<Student> list = query.getResultList();
                    if (!list.isEmpty()) {
                        list.forEach(System.out::println);
                    } 
                    else {
                        System.out.println("No students found whose name starts with 'A'.");
                    }

                    session.close();
                    break;
                }

                case 12: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student where age between :minAge and :maxAge";
                    Query<Student> query = session.createQuery(hql, Student.class);
                    query.setParameter("minAge", 20);
                    query.setParameter("maxAge", 30);

                    List<Student> list = query.getResultList();
                    list.forEach(System.out::println);

                    session.close();
                    break;
                }

                case 13: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student where course in ('Java', 'Python')";
                    Query<Student> query = session.createQuery(hql, Student.class);

                    List<Student> list = query.getResultList();
                    list.forEach(System.out::println);

                    session.close();
                    break;
                }

                case 14: {
                    Session session = sessionfactory.openSession();

                    String hql = "from Student where feesPaid = (select max(feesPaid) from Student)";
                    Query <Student> query = session.createQuery(hql, Student.class);

                    List<Student> list = query.getResultList();
                    list.forEach(s -> System.out.println("Student with highest feesPaid: " + s));

                    session.close();
                    break;
                }

                case 15: {
                    Session session = sessionfactory.openSession();

                    String hql = "select course, avg(feesPaid) from Student group by course";
                    Query<Object[]> query = session.createQuery(hql, Object[].class);

                    List<Object[]> list = query.getResultList();
                    for (Object[] record : list) {
                        System.out.println("Course: " + record[0] + ", Average Fees Paid: " + record[1]);
                    }

                    session.close();
                    break;
                }

                case 16: {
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