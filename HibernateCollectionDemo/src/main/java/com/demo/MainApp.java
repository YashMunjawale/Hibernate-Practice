package com.demo;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

	public static void main(String[] args) {
		
		Session ses = new Configuration().configure("config.xml").buildSessionFactory().openSession();
		Transaction tr = ses.beginTransaction();
		
		List<Employee> emps = new ArrayList<Employee>();
		
		Department dp1 = new Department(101,"Training",emps);
				
				Employee e1 = new Employee(1,"Adesh",96000,dp1);
		        Employee e2 = new Employee(2,"Ranjit",250000,dp1);
		        emps.add(e1);
		        emps.add(e2);
		        
		        ses.persist(dp1);
		        tr.commit();
		        
		        ses.close();
		        

	}

}
