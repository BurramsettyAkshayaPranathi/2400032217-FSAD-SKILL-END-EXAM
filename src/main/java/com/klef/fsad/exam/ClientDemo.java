package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Restaurant.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Restaurant r = new Restaurant();
        r.setName(name);
        r.setStatus(status);
        r.setDate(date);

        session.persist(r);

        tx.commit();
        System.out.println("Inserted Successfully. ID: " + r.getId());

        // ===== UPDATE =====
        tx = session.beginTransaction();

        System.out.print("Enter ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter New Name: ");
        String newName = sc.nextLine();

        System.out.print("Enter New Status: ");
        String newStatus = sc.nextLine();

        String hql = "update Restaurant set name = :name, status = :status where id = :id";

        Query<?> query = session.createQuery(hql);
        query.setParameter("name", newName);
        query.setParameter("status", newStatus);
        query.setParameter("id", id);

        int rows = query.executeUpdate();

        tx.commit();

        if (rows > 0) {
            System.out.println("Updated Successfully");
        } else {
            System.out.println("No record found");
        }

        // Close resources (still important)
        session.close();
        factory.close();
        sc.close();
    }
}