package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class Main {
    public static void main(String[] args) {
        Alien a1 = new Alien();
        a1.setAid(102);
        a1.setAname("Tennyson");
        a1.setATech("Data science");

        try (SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
             Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(a1);
            session.getTransaction().commit();
        }
    }
}
