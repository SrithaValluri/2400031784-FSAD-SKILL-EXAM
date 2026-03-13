package com.klef.fsad.exam.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klef.fsad.exam.entity.Project;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();   
        Project p = new Project("project1","2026-03-13","fsad project","Active");
        s.persist(p);  
        tx.commit();   
        s.close();
        s = sf.openSession();
        Project p1 = s.find(Project.class, 1);
        System.out.println(p1);
        s.close();
        sf.close();
    }
}