package com.SessionObject;


import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import com.Details.ManagerDetails;



public class SessionObjectCreator {
	static Session session=null;
	public static Session getSession() {
		if(session == null) {
			Configuration config =new Configuration();
			config.configure();
			config.addAnnotatedClass(ManagerDetails.class);
			 session=config.buildSessionFactory().openSession();
		}
		 return session;	
	}

}
