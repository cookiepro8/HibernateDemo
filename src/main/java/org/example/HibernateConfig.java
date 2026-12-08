package org.example;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateConfig {
    private HibernateConfig() {
    }

    public static SessionFactory getSessionFactory() {
        return new Configuration()
                .configure()
                .addAnnotatedClass(Alien.class)
                .buildSessionFactory();
    }
}