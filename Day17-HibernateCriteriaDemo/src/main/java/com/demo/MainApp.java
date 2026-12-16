package com.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Configuration cfg = new Configuration();
		
		cfg.configure("config.xml");
		
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		
		Transaction tr = session.beginTransaction();
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		
		
		// for holding the query
		CriteriaQuery<World> jpaQuery = builder.createQuery(World.class);
		
		
		
		Root<World> base = jpaQuery.from(World.class);
		
		
		//select * from city
		jpaQuery.select(base);// this is not the execution of the query
		
		// Section 2: Hibernate code
		
		Query<World> ormQuery = session.createQuery(jpaQuery);
		
		List<World> w = ormQuery.getResultList();
		
		for(World ref : w)
		{
			
			System.out.println(ref.city +" " + ref.pincode);
		}
		
		System.out.println("total cities :" + w.size());
		
		tr.commit();
		session.close();
		factory.close();
		
		
		
		


	}

}
