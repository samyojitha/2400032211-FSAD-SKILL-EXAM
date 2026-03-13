package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Restaurant r = new Restaurant();
        r.setId(1);
        r.setName("Paradise");
        r.setDate("13-03-2026");
        r.setStatus("Open");
        session.save(r);

  
        Query q = session.createQuery(
            "update Restaurant set name=:name, status=:status where id=:id");
        q.setParameter("name", "Bawarchi");
        q.setParameter("status", "Closed");
        q.setParameter("id", 1);
        q.executeUpdate();

        tx.commit();
        session.close();
        sf.close();
        System.out.println("Record Inserted and Updated Successfully");
    }
}
