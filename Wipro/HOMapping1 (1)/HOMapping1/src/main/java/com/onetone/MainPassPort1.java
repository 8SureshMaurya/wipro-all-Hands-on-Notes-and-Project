package com.onetone;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainPassPort1 {

	public static void main(String[] args) {
		Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sf=cfg.buildSessionFactory();
		Session s=sf.openSession();
		Transaction tx=s.beginTransaction();
		
		Address a=new Address();
		a.setState("Maharastra");
a.setCity("Pune");
a.setStreet("Fc Road");
a.setId(1);
Employee e=new Employee();
e.setEid(101);
e.setEname("Gaurav");
e.setAddress(a);
s.save(e);
		tx.commit();
		s.close();
		System.out.println("Success");
		

	}

}
