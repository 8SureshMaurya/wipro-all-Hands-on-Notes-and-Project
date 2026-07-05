package com.hibernateSql;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class MainFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cf=new Configuration().configure("sql.cfg.xml");
		SessionFactory sf=cf.buildSessionFactory();
		Session se=sf.openSession();
		Transaction t=se.beginTransaction();
		Book b1 = new Book(1,"java","James",1997,200);
		Book b2 = new Book(2,"C programming","James",2001,2000);
		Book b3 = new Book(3,"Networking","J.k",1998,200);
		se.save(b1);
		se.save(b2);
		se.save(b3);
		Query q=se.createQuery("from book");
		List <Book> booklist=q.list();
		q.setFirstResult(0);
		q.setFetchSize(1);
		for(Book b: booklist) {
		System.out.println(b.getBookId()+" "+ b.getBookname()+" " +b.getAuthorname()+" " 
		+b.getPbyaar()+" "+b.getPrice());

	}
  }
}
