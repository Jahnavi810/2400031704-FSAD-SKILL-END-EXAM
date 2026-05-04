package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // I. Insert Record
        Delivery d = new Delivery();
        d.setId(1);
        d.setName("Order1");
        d.setStatus("Delivered");
        d.setDate(new Date());

        session.save(d);

        // II. Delete using HQL (Positional Parameter)
        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1, 1);
        q.executeUpdate();

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Done...");
    }
}