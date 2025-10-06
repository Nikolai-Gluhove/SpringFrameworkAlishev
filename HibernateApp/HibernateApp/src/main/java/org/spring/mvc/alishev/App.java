package org.spring.mvc.alishev;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.spring.mvc.alishev.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class App {
    public static void main( String[] args ) {
        //получение конфигурации
        Configuration configuration = new Configuration()
                .addAnnotatedClass(Person.class)
                .addAnnotatedClass(Item.class);

        //получение фаобрики сессий
        SessionFactory sessionFactory = configuration.buildSessionFactory();


        try(sessionFactory) {
            //получение сесии
            Session session = sessionFactory.getCurrentSession();
            session.beginTransaction();

            Person person = session.get(Person.class, 3);
            System.out.println("Получили человека");

            session.getTransaction().commit();
            System.out.println("Сесия закончилась");
            System.out.println("Вне сессии");


            session = sessionFactory.getCurrentSession();
            session.beginTransaction();
            System.out.println("Внутри второй транзакции");

            person = session.merge(person);

            List<Item> items = session.createQuery("select i from Item i where i.owner.id=:personId", Item.class)
                            .setParameter("personId", person.getId())
                            .getResultList();

            System.out.println(items);
            session.getTransaction().commit();

            System.out.println("Вне второй сессии");

        } finally {
            sessionFactory.close();
        }
    }
}
