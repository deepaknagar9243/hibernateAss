package com.assignment3.Member;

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
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        System.out.println("Library Member Management System");

        // Setup Hibernate
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml").build();
        SessionFactory factory = new MetadataSources(registry)
                .buildMetadata().buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insert a new Member");
            System.out.println("2. Fetch Member by ID");
            System.out.println("3. Update Member details");
            System.out.println("4. Delete Member by ID");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Member ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Membership Type (Regular/Premium): ");
                    String membershipType = sc.nextLine();

                    LocalDate joinDate = LocalDate.now();

                    Members m = new Members(id, name, email, phone, membershipType, joinDate);

                    Session session = factory.openSession();
                    Transaction tx = session.beginTransaction();
                    session.persist(m);
                    tx.commit();
                    session.close();

                    System.out.println("Member inserted successfully!");
                    break;

                case 2:
                    System.out.print("Enter Member ID to fetch: ");
                    int id2 = Integer.parseInt(sc.nextLine());

                    Session session2 = factory.openSession();
                    Members m2 = session2.get(Members.class, id2);

                    if (m2 != null) {
                        System.out.println("Member Details: " + m2);
                    } else {
                        System.out.println("Member not found!");
                    }
                    session2.close();
                    break;

                case 3:
                    System.out.print("Enter Member ID to update: ");
                    int id3 = Integer.parseInt(sc.nextLine());

                    Session session3 = factory.openSession();
                    Transaction tx3 = session3.beginTransaction();
                    Members m3 = session3.get(Members.class, id3);

                    if (m3 != null) {
                        System.out.println("What do you want to update?");
                        System.out.println("1. Phone Number");
                        System.out.println("2. Membership Type");
                        int updateChoice = Integer.parseInt(sc.nextLine());

                        if (updateChoice == 1) {
                            System.out.print("Enter new Phone Number: ");
                            String newPhone = sc.nextLine();
                            m3.setPhoneNumber(newPhone);
                        } else if (updateChoice == 2) {
                            System.out.print("Enter new Membership Type: ");
                            String newType = sc.nextLine();
                            m3.setMembershipType(newType);
                        }

                        session3.merge(m3);
                        tx3.commit();
                        System.out.println("Member updated successfully!");
                    } else {
                        System.out.println("Member not found!");
                    }
                    session3.close();
                    break;

                case 4:
                    System.out.print("Enter Member ID to delete: ");
                    int id4 = Integer.parseInt(sc.nextLine());

                    Session session4 = factory.openSession();
                    Transaction tx4 = session4.beginTransaction();
                    Members m4 = session4.get(Members.class, id4);

                    if (m4 != null) {
                        session4.remove(m4);
                        tx4.commit();
                        System.out.println("Member deleted successfully!");
                    } else {
                        System.out.println("Member not found!");
                    }
                    session4.close();
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    factory.close();
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
