package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
  public static void main(String[] args) 
  {
    Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
    cfg.addAnnotatedClass(Project.class);

    SessionFactory sf = cfg.buildSessionFactory();
    Session session = sf.openSession();

    // INSERT
    Transaction tx = session.beginTransaction();

    Project p = new Project();
    p.setName("FSAD Project");
    p.setDescription("Hibernate Example");
    p.setDate(new Date());
    p.setStatus("Completed");

    int id = (int) session.save(p);

    tx.commit();

    // FETCH BY ID
    Transaction tx2 = session.beginTransaction();

    Project proj = session.get(Project.class, id);

    if (proj != null) 
    {
      System.out.println("ID: " + proj.getId());
      System.out.println("Name: " + proj.getName());
      System.out.println("Description: " + proj.getDescription());
      System.out.println("Date: " + proj.getDate());
      System.out.println("Status: " + proj.getStatus());
    }

    tx2.commit();

    session.close();
    sf.close();
  }
}