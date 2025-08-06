package com.ReadingDataFroDB;

import org.hibernate.Session;

import com.Details.ManagerDetails;
import com.SessionObject.SessionObjectCreator;

public class ReadingData {
	public static void main (String[]args) {
		
		Session session =SessionObjectCreator.getSession();
		System.out.println("Session Object Created Sucessfull...");
		

		
		session.beginTransaction();
		ManagerDetails mg=session.load(ManagerDetails.class, 1);
		mg.getDetails();
		session.getTransaction().commit();
		System.out.println("The Data Has been Sucessfully Readed...");
		session.close();
	}

}
