package com.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration cfg = new Configuration();

		cfg.configure("config.xml");

		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();

		Employee e1 = new Employee( "ketan",3456, new Address("nanded", "nanded2"));

		Transaction tr = session.beginTransaction();

		session.persist(e1);
		System.out.println(e1);

		tr.commit();

		session.close();

	}

}
