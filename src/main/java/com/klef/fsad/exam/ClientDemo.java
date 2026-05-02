package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        // Configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // I. Insert records using a persistent object
        insertInvoice(sessionFactory);

        // II. View all records without using a WHERE clause 
        // Note: The requirement mentioned positional parameters, 
        // usually used in WHERE clauses. I will show both.
        viewAllInvoices(sessionFactory);

        sessionFactory.close();
    }

    private static void insertInvoice(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Invoice inv1 = new Invoice();
        inv1.setId(101);
        inv1.setName("Laptop Purchase");
        inv1.setDate("2026-05-02");
        inv1.setStatus("PAID");
        inv1.setAmount(75000.00);

        Invoice inv2 = new Invoice();
        inv2.setId(102);
        inv2.setName("Office Supplies");
        inv2.setDate("2026-05-01");
        inv2.setStatus("PENDING");
        inv2.setAmount(1200.50);

        session.save(inv1);
        session.save(inv2);

        transaction.commit();
        System.out.println("Records inserted successfully using persistent objects.");
        session.close();
    }

    private static void viewAllInvoices(SessionFactory factory) {
        Session session = factory.openSession();

        // Simple HQL to view all records (No WHERE clause)
        System.out.println("\n--- Viewing All Records (No WHERE clause) ---");
        Query<Invoice> queryAll = session.createQuery("from Invoice", Invoice.class);
        List<Invoice> allInvoices = queryAll.list();
        for (Invoice inv : allInvoices) {
            System.out.println(inv);
        }

        // Demonstrating positional parameters (as per requirement, though usually requires WHERE)
        // Example: Select by status using positional parameter
        System.out.println("\n--- Viewing Records with Positional Parameter (?1) ---");
        Query<Invoice> queryParam = session.createQuery("from Invoice where status = ?1", Invoice.class);
        queryParam.setParameter(1, "PAID");
        List<Invoice> filteredInvoices = queryParam.list();
        for (Invoice inv : filteredInvoices) {
            System.out.println(inv);
        }

        session.close();
    }
}
