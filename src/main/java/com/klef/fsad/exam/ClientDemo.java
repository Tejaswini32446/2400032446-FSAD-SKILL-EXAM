package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Project.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Project p = new Project();
        p.setName("Library System");
        p.setDescription("Library Management Project");
        p.setDate("10-03-2026");
        p.setStatus("Completed");

        session.save(p);

        tx.commit();

        System.out.println("Project Inserted Successfully");

        Project p1 = session.get(Project.class, 1);
        System.out.println("Project Name : " + p1.getName());
        System.out.println("Description : " + p1.getDescription());

        session.close();
        sf.close();
    }
}