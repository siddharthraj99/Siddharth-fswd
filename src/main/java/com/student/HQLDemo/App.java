package com.student.HQLDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Query<Student> q = session.createQuery(
                "FROM Student WHERE department = :dept AND marks > :m",
                Student.class
        );

        q.setParameter("dept", "CSE");
        q.setParameter("m", 80);

        List<Student> list = q.list();

        System.out.println("CSE students with marks above 80:");
        list.forEach(s ->
            System.out.println(s.getName() + " - " + s.getMarks())
        );


        tx.commit();
        session.close();
    }
}
