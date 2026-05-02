package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Invoice inv1 = new Invoice("Pradeep", "2026-05-02", "PAID");
        session.save(inv1);

        tx.commit();

        session.beginTransaction();

        Query<Invoice> query = session.createQuery("FROM Invoice", Invoice.class);
        List<Invoice> list = query.list();

        for (Invoice i : list) {
            System.out.println(i.getId() + " " + i.getName() + " " + i.getStatus());
        }

        session.getTransaction().commit();
        session.close();
    }
}
