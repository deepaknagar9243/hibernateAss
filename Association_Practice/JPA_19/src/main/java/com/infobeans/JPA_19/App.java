package com.infobeans.JPA_19;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("Myjpa1");

		while (true) {
			System.out.println("======= Student Management System =======");
			System.out.println("1. Insert a new Student");
			System.out.println("2. Display all Students");
			System.out.println("3. Find Student by ID");
			System.out.println("4. Search Students by Course name (partial match)");
			System.out.println("5. Update Student Marks by ID");
			System.out.println("6. Delete Student by ID");
			System.out.println("7. Find all Students with Marks above given value");
			System.out.println("8. Count Students enrolled in a given Course");
			System.out.println("9. Find Student with highest marks");
			System.out.println("10. Display Students enrolled after a given year");
			System.out.println("11. Display Students in descending order of marks");
			System.out.println("12. Find average marks of Students in each Course");
			System.out.println("0. Exit");
			System.out.print("Enter your choice: ");

			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				EntityManager em = factory.createEntityManager();
				em.getTransaction().begin();
				System.out.println("Enter Student ID");
				int id = Integer.parseInt(sc.nextLine());
				System.out.println("Enter Student Name");
				String name = sc.nextLine();
				System.out.println("Enter Student Email");
				String email = sc.nextLine();
				System.out.println("Enter Student Course");
				String course = sc.nextLine();
				System.out.println("Enter Student Marks:");
				double marks = Double.parseDouble(sc.nextLine());
				System.out.println("Enter Student enrollmentYear (yyyy-mm-dd)");
				LocalDate enrollmentYear = LocalDate.parse(sc.nextLine());
				Student s = new Student(id, name, email, course, marks, enrollmentYear);
				em.persist(s);
				em.getTransaction().commit();
				em.close();
				break;
			}

			case 2: {
				EntityManager em = factory.createEntityManager();
				String q = "FROM Student";
				Query query = em.createQuery(q);
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getMarks());
				}
				em.close();
				break;
			}

			case 3: {
				EntityManager em = factory.createEntityManager();
				System.out.print("Enter Student ID: ");
				int id = Integer.parseInt(sc.nextLine());
				Student s = em.find(Student.class, id);
				if (s != null) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getMarks());
				} else {
					System.out.println("Student not found.");
				}
				em.close();
				break;
			}

			case 4: {
				EntityManager em = factory.createEntityManager();
				System.out.print("Enter course name (partial match): ");
				String course = sc.nextLine();
				String q = "FROM Student s WHERE s.course LIKE :c";
				Query query = em.createQuery(q);
				query.setParameter("c", "%" + course + "%");
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getCourse());
				}
				em.close();
				break;
			}

			case 5: {
				EntityManager em = factory.createEntityManager();
				em.getTransaction().begin();
				System.out.print("Enter Student ID to update marks: ");
				int id = Integer.parseInt(sc.nextLine());
				Student s = em.find(Student.class, id);
				if (s != null) {
					System.out.print("Enter new marks: ");
					double marks = Double.parseDouble(sc.nextLine());
					s.setMarks(marks);
					em.getTransaction().commit();
					System.out.println("Marks updated.");
				} else {
					System.out.println("Student not found.");
					em.getTransaction().rollback();
				}
				em.close();
				break;
			}

			case 6: {
				EntityManager em = factory.createEntityManager();
				em.getTransaction().begin();
				System.out.print("Enter Student ID to delete: ");
				int id = Integer.parseInt(sc.nextLine());
				Student s = em.find(Student.class, id);
				if (s != null) {
					em.remove(s);
					em.getTransaction().commit();
					System.out.println("Student deleted.");
				} else {
					System.out.println("Student not found.");
					em.getTransaction().rollback();
				}
				em.close();
				break;
			}

			case 7: {
				EntityManager em = factory.createEntityManager();
				System.out.print("Enter minimum marks: ");
				double marks = Double.parseDouble(sc.nextLine());
				String q = "FROM Student s WHERE s.marks > :m";
				Query query = em.createQuery(q);
				query.setParameter("m", marks);
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getMarks());
				}
				em.close();
				break;
			}

			case 8: {
				EntityManager em = factory.createEntityManager();
				System.out.print("Enter course name: ");
				String course = sc.nextLine();
				String q = "SELECT COUNT(s) FROM Student s WHERE s.course = :c";
				Query query = em.createQuery(q);
				query.setParameter("c", course);
				Long count = (Long) query.getSingleResult();
				System.out.println("Total students in course " + course + ": " + count);
				em.close();
				break;
			}

			case 9: {
				EntityManager em = factory.createEntityManager();
				String q = "FROM Student WHERE marks = (SELECT MAX(marks) FROM Student)";
				Query query = em.createQuery(q);
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getMarks());
				}
				em.close();
				break;
			}

			case 10: {
				EntityManager em = factory.createEntityManager();
				System.out.print("Enter enrollment year (yyyy-mm-dd): ");
				LocalDate year = LocalDate.parse(sc.nextLine());
				String q = "FROM Student s WHERE s.enrollmentYear > :y";
				Query query = em.createQuery(q);
				query.setParameter("y", year);
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEnrollmentYear());
				}
				em.close();
				break;
			}

			case 11: {
				EntityManager em = factory.createEntityManager();
				String q = "FROM Student s ORDER BY s.marks DESC";
				Query query = em.createQuery(q);
				List<Student> list = query.getResultList();
				for (Student s : list) {
					System.out.println(s.getId() + " | " + s.getName() + " | " + s.getMarks());
				}
				em.close();
				break;
			}

			case 12: {
				EntityManager em = factory.createEntityManager();
				String q = "SELECT course, AVG(marks) FROM Student GROUP BY course";
				Query query = em.createQuery(q);
				List<Object[]> list = query.getResultList();
				for (Object[] row : list) {
					System.out.println("Course: " + row[0] + " | Average Marks: " + row[1]);
				}
				em.close();
				break;
			}

			case 13: {
				factory.close();

				System.out.println("Exiting...");
				System.exit(0);
			}
			}
		}
	}
}