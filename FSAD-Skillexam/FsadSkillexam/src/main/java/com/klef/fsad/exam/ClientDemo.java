package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
	public static void main(String[] args)
	{
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session s=sf.openSession();
		Transaction t=s.beginTransaction();

		Restaurant r=new Restaurant();
		r.setName("Food Palace");
		r.setDate(new Date());
		r.setStatus("Open");

		s.persist(r);

		t.commit();
		System.out.println("Inserted Successfully");

		Transaction t2=s.beginTransaction();

		String q="update Restaurant set name=:n,status=:s where id=:i";

		Query qr=s.createQuery(q);

		qr.setParameter("n","New Food Palace");
		qr.setParameter("s","Closed");
		qr.setParameter("i",1);

		int x=qr.executeUpdate();

		t2.commit();

		System.out.println("Updated Rows = "+x);

		s.close();
		sf.close();
	}
}