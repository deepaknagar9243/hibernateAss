package com.infobeans.Many_to_Many_Association;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import jakarta.persistence.Query;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		System.out.println("Hello World!");

		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
		while (true) {
			System.out.println("Student Course Management ");

			System.out.println("1. Add New Student with Courses");
			System.out.println("2. Add New Course with Students");

			System.out.println("3. Enroll Existing Student into a Course");
			System.out.println("4. View All Students with Their Courses");
			System.out.println("5. View All Courses with Their Students");
			System.out.println("6. Update Course Name by Course ID");
			System.out.println("7. Update Student Details by Student ID");
			System.out.println("8. Exit");
			System.out.print("Enter your choice: ");

			int ch = Integer.parseInt(sc.nextLine());
			switch (ch) {

			case 1: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.println("Enter Student ID");
				int sid = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Student Name");

				String sname = sc.nextLine();

				System.out.println("Enter Studnet Age :");
				int sage = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Studentt Marks: ");
				double smarks = Double.parseDouble(sc.nextLine());

				// Coursesssss

				Set<Course> courses = new HashSet<Course>();

				System.out.println("Enter Number OF Courses for Assign this Student");
				int n = Integer.parseInt(sc.nextLine());

				for (int i = 1; i <= n; i++) {
					System.out.println("Enter  Course ID:");
					int cid = Integer.parseInt(sc.nextLine());

					System.out.println("Enter Course Name :");
					String cname = sc.nextLine();

					Course c = new Course();
					c.setCid(cid);
					c.setCname(cname);

					courses.add(c);

				}

				Student obj = new Student(sid, sname, sage, smarks, courses);
				session.persist(obj);
				System.out.println("Student Addes With Courses");

				tx.commit();
				session.close();

				break;
			}

			case 2: {

				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.println("Enter  Course ID:");
				int cid = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Course Name :");
				String cname = sc.nextLine();

				// Courses

				Set<Student> set = new HashSet<Student>();
				System.out.println("Enter Number OF Student for for " + cname);
				int n = Integer.parseInt(sc.nextLine());

				for (int i = 1; i <= n; i++) {
					System.out.println("Enter Student ID");
					int sid = Integer.parseInt(sc.nextLine());

					System.out.println("Enter Student Name");

					String sname = sc.nextLine();

					System.out.println("Enter Studnet Age :");
					int sage = Integer.parseInt(sc.nextLine());

					System.out.println("Enter Studentt Marks: ");
					double smarks = Double.parseDouble(sc.nextLine());

					Student s = new Student();
					s.setSid(sid);
					s.setSname(sname);
					s.setSage(sage);
					s.setSmarks(smarks);
					set.add(s);

				}

				Course obj = new Course(cid, cname, set);
				session.persist(obj);
				System.out.println("Course  Addes With Students .....");

				tx.commit();
				session.close();

				break;
			}

			case 3: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();
				System.out.println("Enter Student Id: for enroll in new corse:");
				int sid = Integer.parseInt(sc.nextLine());
				System.out.println("Enter Course Name  jisme Student ko add krvana hai:");
				int cid = Integer.parseInt(sc.nextLine());

				Student st = session.get(Student.class, sid);
				Course cr = session.get(Course.class, cid);

				if (cr != null) {

					cr.getStudents().add(st);
					session.merge(cr);
					System.out.println("successfully enrolled");

				} else {
					System.out.println("s Course not found!");
				}

				tx.commit();
				session.close();

				break;
			}

			case 4: {

				Session session = sessionFactory.openSession();
				String q = "from Student";
				Query query = session.createQuery(q, Student.class);

				List<Student> list = query.getResultList();

				for (Student s : list) {
					System.out.println("Student ID :" + s.getSid() + " | Student Name :" + s.getSname() + "| age -"
							+ s.getSage() + "| marks  :" + s.getSmarks());

					Set<Course> list2 = s.getCourses();
					for (Course c : list2) {
						System.out.println("Course Id :" + c.getCid() + "| Course Name :" + c.getCname());
					}

				}
				session.close();
				break;
			}

			case 5: {
				Session session2 = sessionFactory.openSession();
				String q = "from Course";
				Query query2 = session2.createQuery(q, Course.class);

				List<Course> list2 = query2.getResultList();
				for (Course c : list2) {
					System.out.println("Course ID: " + c.getCid() + " | Course Name: " + c.getCname());

					Set<Student> students = c.getStudents();
					if (students != null && !students.isEmpty()) {
						System.out.println("   Enrolled Students:");
						for (Student s : students) {
							System.out.println("   Student ID: " + s.getSid() + "| Name:" + s.getSname() + "| Age: "
									+ s.getSage() + " | Marks: " + s.getSmarks());
						}
					} else {
						System.out.println("   No Students Enrolled.");
					}

				}
				session2.close();
				break;
			}

			case 6: {

				Session session3 = sessionFactory.openSession();
				Transaction tx3 = session3.beginTransaction();

				System.out.print("Enter Course ID to Update: ");
				int courseId = Integer.parseInt(sc.nextLine());

				Course courseToUpdate = session3.get(Course.class, courseId);
				if (courseToUpdate != null) {
					System.out.print("Enter New Course Name: ");
					String newCourseName = sc.nextLine();

					courseToUpdate.setCname(newCourseName);
					session3.merge(courseToUpdate);

					tx3.commit();
					System.out.println(" Course name updated successfully!");
				} else {
					System.out.println(" Course with ID " + courseId + " not found.");
					tx3.rollback();
				}

				session3.close();
				break;
			}

			case 7: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Student ID to Update: ");
				int sid = Integer.parseInt(sc.nextLine());

				Student st = session.get(Student.class, sid);

				if (st != null) {
					System.out.println("Current Details: ");
					System.out.println(
							"Name: " + st.getSname() + " | Age: " + st.getSage() + " | Marks: " + st.getSmarks());

					System.out.print("Enter New Name: ");
					String name = sc.nextLine();

					
					System.out.print("Enter New Age: ");
					int age = Integer.parseInt(sc.nextLine());

					System.out.print("Enter New Marks: ");
					double marks = Double.parseDouble(sc.nextLine());

					st.setSname(name);
					st.setSage(age);
					st.setSmarks(marks);

					session.merge(st);
					tx.commit();

					System.out.println("Student details updated successfully!");
				} else {
					System.out.println("Student with ID " + sid + " not found!");
				}

				session.close();
				break;
			}

			case 8: {
				System.out.println("Exiting...........");
				sessionFactory.close();

				System.exit(0);
			}

			default:
				System.out.println("Invalid choice! Try again.");
			}
		}
	}
}