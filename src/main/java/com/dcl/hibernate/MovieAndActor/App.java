package com.dcl.hibernate.MovieAndActor;

import org.hibernate.cfg.Configuration;

import com.dcl.hibernate.MovieAndActor.dao.ActorDao;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ActorDao a =new ActorDao();
        
//        a.addActor();
//        a.findActorById(101);
//        
//        a.findActorByFirstName("Tom");
//        a.findActorByLastName("Cruise");
        
//        a.findActorBetweenAge(10, 60);
        
        a.updateActorNationalityByFirstName("Tom", "USA");
        
        
    }
}
