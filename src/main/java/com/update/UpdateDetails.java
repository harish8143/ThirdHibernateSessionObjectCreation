package com.update;

import org.hibernate.Session;

import com.Details.ManagerDetails;
import com.SessionObject.SessionObjectCreator;

public class UpdateDetails {
	public static void main (String[]args) {
		
		Session session =SessionObjectCreator.getSession();
		System.out.println("Session Object Created Sucessull....");
		
		ManagerDetails mg =new ManagerDetails();
		mg=session.load(ManagerDetails.class, 1);
		mg.setName("updated");
		
		session.beginTransaction();
		session.update(mg);
		session.getTransaction().commit();
		System.out.println("The Data updated Sucessfull...");
		session.close();
	}

}
