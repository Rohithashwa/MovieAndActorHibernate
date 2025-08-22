package com.dcl.hibernate.MovieAndActor.dao;


import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import com.dcl.hibernate.MovieAndActor.entity.Actor;
import com.dcl.hibernate.MovieAndActor.entity.Movie;


public class ActorDao {
	
	public Session getSession()
	{
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(Actor.class);
		cfg.addAnnotatedClass(Movie.class); 
		
		
		SessionFactory sf = cfg.buildSessionFactory();
		
		return sf.openSession();
				
	}

	public void addActor()
	{
		Actor a =new Actor();
		a.setActorId(102);
		a.setAge(45);
		a.setFirstName("Tom");
		a.setLastName("Hiddleston");
		a.setNationality("London");
		a.setIndustry("hollywood");
		
		Session session = getSession();
		Transaction trans = session.beginTransaction();
		
		session.persist(a);
		
		trans.commit();
		session.close();
		
	}
	
	public void findActorById(int id)
	{
		Session session = getSession();
		
		Actor a = session.get(Actor.class, id);
		
		System.out.println(a);
		
	}
	
	public void findActorByFirstName(String fname)
	{
		Session session = getSession();
		
		Query query = session.createQuery("from Actor where firstName = :name",Actor.class);
		query.setParameter("name", fname);
		List list = query.list();
		
		System.out.println(list);
		
	}
	
	public void findActorByLastName(String lname)
	{
		Session session = getSession();
		
		Query<Actor> query = session.createNativeQuery("Select * from Actor where lastName = '"+lname+"'",Actor.class);
		
		System.out.println(query.getResultList());
		
	}
	
	
	public void findActorBetweenAge(int val1,int val2)
	{
		Session session = getSession();
		
		Query query = session.createQuery("from Actor where age between :first and :last");
		query.setParameter("first",val1 );
		query.setParameter("last", val2);
		
		System.out.println(query.getResultList());
		
		
	}
	
	public void updateActorNationalityByFirstName(String fname,String nation)
	{
		Session session = getSession();
		
		Query q = session.createQuery("update Actor nationality = :nation where firstName = :fname");
		q.setParameter("fname", fname);
		q.setParameter("nation", nation);
		q.executeUpdate();
		
		System.out.println(q.getResultList());
	}
	
	

}
