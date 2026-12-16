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
		
		//student std = new student(1,"yash",88.0);
		
		Transaction tr = session.beginTransaction();
		student ref = session.get(student.class, 5);
		
		System.out.println(ref);
		session.remove(ref);
		//ref.setName("pooja");
		//session.update(ref);
		
		//session.persist(std);
		
		tr.commit();
		
		session.close();

	}

}
